/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1115Dao;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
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
public class AC1115DaoOrcl implements AC1115Dao {

    private NamedParameterJdbcTemplate db;

    @Autowired
    AC1115DaoOrcl(NamedParameterJdbcTemplate db) {
        this.db = db;

    }
    @Autowired
    AuthService auth;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Override
    @Transactional
    public Map<String, Object> createVoucher(Map<String, Object> params, Long companyNo, Long empNo) {
        Long customerNo = ParserUtils.getLong(params, "CUSTOMER_NO");
        Long currBu = ParserUtils.getLong(params, "CURR_BU");
        String delType = ParserUtils.getString(params, "DEL_TYPE");
        Long trnNo = ParserUtils.getLong(params, "TRN_NO");
        String trnId = ParserUtils.getString(params, "TRN_ID");
        Date trnDate = ParserUtils.getDate(params, "TRN_DATE");
        Long soNo = ParserUtils.getLong(params, "SO_NO");
        Double exchangeRate = ParserUtils.getDouble(params, "EXCHANGE_RATE");
        Long currencyNo = ParserUtils.getLong(params, "CURRENCY_NO");
        String naration = ParserUtils.getString(params, "NARATION");
        String orderForm = ParserUtils.getString(params, "ORDER_FORM");
        String orderType = ParserUtils.getString(params, "ORDER_TYPE");
        Long trntypeNo = ParserUtils.getLong(params, "TRNTYPE_NO");
        Long chkAit = ParserUtils.getLong(params, "CHK_AIT");
        Long chkInc = ParserUtils.getLong(params, "CHK_INC");
        Long chkSc = ParserUtils.getLong(params, "CHK_SC");
        Double ait = ParserUtils.getDouble(params, "AIT");
        Double incentive = ParserUtils.getDouble(params, "INCENTIVE");
        Double commissionValue = ParserUtils.getDouble(params, "COMMISSION_VALUE");
        Long refNo = ParserUtils.getLong(params, "REF_NO");
        Long accNo = ParserUtils.getLong(params, "ACC_NO");
        Long VNo = ParserUtils.getLong(params, "V_NO");
        String postFlag = ParserUtils.getString(params, "GL_POST_FLAG");

        String accName = ParserUtils.getString(params, "ACC_NAME");
        Double grandTotal = ParserUtils.getDouble(params, "GRAND_TOTAL");
        SimpleJdbcCall call_vpd = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in_vpd = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call_vpd.execute(in_vpd);
        Map<String, Object> result = new HashMap<>();
        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1115_CREATE_CHALLAN_POST");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_TRN_NO", trnNo, Types.BIGINT)
                .addValue("P_TRN_ID", trnId, Types.VARCHAR)
                .addValue("P_TRN_DATE", trnDate, Types.DATE)
                .addValue("P_CUSTOMER_NO", customerNo, Types.BIGINT)
                .addValue("P_DEL_TYPE", delType, Types.VARCHAR)
                .addValue("P_SO_NO", soNo, Types.BIGINT)
                .addValue("P_CURR_BU", currBu, Types.BIGINT)
                .addValue("P_CURRENCY_NO", currencyNo, Types.BIGINT)
                .addValue("P_EXCHANGE_RATE", exchangeRate, Types.DOUBLE)
                .addValue("P_NARATION", naration, Types.VARCHAR)
                .addValue("P_ORDER_FORM", orderForm, Types.VARCHAR)
                .addValue("P_ORDER_TYPE", orderType, Types.VARCHAR)
                .addValue("P_TRNTYPE_NO", trntypeNo, Types.BIGINT)
                .addValue("P_CHK_AIT", chkAit, Types.BIGINT)
                .addValue("P_CHK_INC", chkInc, Types.BIGINT)
                .addValue("P_CHK_SC", chkSc, Types.BIGINT)
                .addValue("P_AIT", ait, Types.DOUBLE)
                .addValue("P_INCENTIVE", incentive, Types.DOUBLE)
                .addValue("P_COMMISSION_VALUE", commissionValue, Types.DOUBLE)
                .addValue("P_GRAND_TOTAL", grandTotal, Types.DOUBLE)
                .addValue("P_REF_NO", refNo, Types.BIGINT)
                .addValue("P_ACC_NO", accNo, Types.BIGINT)
                .addValue("P_ACC_NAME", accName, Types.VARCHAR)
                .addValue("P_POST_FLAG", postFlag, Types.BIGINT)
                .addValue("P_V_NO", VNo, Types.BIGINT)
                .addValue("P_V_ID", null, Types.VARCHAR)
                .addValue("P_GL_POSTDATE", null, Types.DATE)
                .addValue("P_OUT_REF", null, Types.VARCHAR)
                .addValue("P_OUT_STATUS", null, Types.BIGINT)
                .addValue("P_OUT_MSG", "", Types.VARCHAR)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT);
        result = call.execute(in);

        return result;
    }
}
