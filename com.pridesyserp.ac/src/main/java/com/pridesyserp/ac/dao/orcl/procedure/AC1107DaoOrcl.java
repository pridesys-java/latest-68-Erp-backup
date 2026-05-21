/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1107Dao;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1107DaoOrcl implements AC1107Dao {

    private NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;
    @Autowired
    AuthService auth;
    @Autowired
    AC1107DaoOrcl(NamedParameterJdbcTemplate db) {
        this.db = db;

    }

  

    @Override
    @Transactional
    public Map createVoucher(Long billNo, Long supplierNo, Double invoiceValue, Long postFlag, Long vNo, Date glpostEntryDate, Date glpostDate,Long companyNo, Long empNo) {

        SimpleJdbcCall call_vpd = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in_vpd = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call_vpd.execute(in_vpd);
        Map<String, Object> result = new HashMap<>();

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1107_CREATE_PAYMENT_POST");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_BILL_NO", billNo, Types.BIGINT)
                .addValue("P_SUPPLIER_NO", supplierNo, Types.BIGINT)
                .addValue("P_INVOICE_VALUE", invoiceValue, Types.DOUBLE)
                .addValue("P_POST_FLAG", postFlag, Types.BIGINT)
                .addValue("P_V_NO", vNo, Types.BIGINT)
                .addValue("P_GL_POST_ENTRY_DATE", glpostEntryDate, Types.DATE)
                .addValue("P_V_ID", null, Types.VARCHAR)
                .addValue("P_GL_POSTDATE", glpostDate, Types.DATE)
                .addValue("P_OUT_GL_POSTDATE", "", Types.DATE)
                .addValue("P_OUT_STATUS", null, Types.BIGINT)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_MSG ", "", Types.VARCHAR);
        result = call.execute(in);
        return result;

    }
}
