/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1121Dao;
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
public class AC1121DaoOrcl implements AC1121Dao {

    private NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;
 @Autowired
    AuthService auth;

    @Autowired
    AC1121DaoOrcl(NamedParameterJdbcTemplate db) {
        this.db = db;

    }

   
    @Override
    @Transactional
    public Map createVoucher(Map<String, Object> data) {
        Long customerNo = ParserUtils.getLong(data, "CUSTOMER_NO");
        Long currBu = ParserUtils.getLong(data, "CURR_BU");
        String delType = ParserUtils.getString(data, "DEL_TYPE");
        Long trnNo = ParserUtils.getLong(data, "TRN_NO");
        String trnId = ParserUtils.getString(data, "TRN_ID");
        Date trnDate = ParserUtils.getDate(data, "TRN_DATE");
        Long soNo = ParserUtils.getLong(data, "SO_NO");
        Double exchangeRate = ParserUtils.getDouble(data, "EXCHANGE_RATE");
        Long currencyNo = ParserUtils.getLong(data, "CURRENCY_NO");
        String naration = ParserUtils.getString(data, "NARATION");
        String orderForm = ParserUtils.getString(data, "ORDER_FORM");
        String orderType = ParserUtils.getString(data, "ORDER_TYPE");
        Long trntypeNo = ParserUtils.getLong(data, "TRNTYPE_NO");
       String accName = ParserUtils.getString(data, "ACC_NAME");
        Double grandTotal = ParserUtils.getDouble(data, "GRAND_TOTAL");
        Long recompanyNo = ParserUtils.getLong(data, "REF_COMPANY_NO");
        Long accNo = ParserUtils.getLong(data, "ACC_NO");
        Long VNo = ParserUtils.getLong(data, "V_NO");
        String postFlag = ParserUtils.getString(data, "GL_POST_FLAG");
        SimpleJdbcCall call_vpd = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in_vpd = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT);
        call_vpd.execute(in_vpd);
        Map<String, Object> result = new HashMap<>();
      
            SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1121_INTERCOM_SALE_POST");
             SqlParameterSource in = new MapSqlParameterSource()
                    .addValue("P_TRN_NO", trnNo, Types.BIGINT)
                    .addValue("P_TRN_ID", trnId, Types.VARCHAR)
                    .addValue("P_TRN_DATE", trnDate, Types.DATE)
                    .addValue("P_CUSTOMER_NO", customerNo, Types.BIGINT)
                       .addValue("P_CURR_BU", currBu, Types.BIGINT)
                     
                    .addValue("P_DEL_TYPE", delType, Types.VARCHAR)
                    .addValue("P_SO_NO", soNo, Types.BIGINT)
                    .addValue("P_EXCHANGE_RATE", exchangeRate, Types.DOUBLE)
                    .addValue("P_CURRENCY_NO", currencyNo, Types.BIGINT)
                  
                 //   .addValue("P_NARATION", naration, Types.VARCHAR)
                    .addValue("P_ORDER_FORM", orderForm, Types.VARCHAR)
                    .addValue("P_ORDER_TYPE", orderType, Types.VARCHAR)
                    .addValue("P_TRNTYPE_NO", trntypeNo, Types.BIGINT)
                     
                    .addValue("P_GRAND_TOTAL", grandTotal, Types.DOUBLE)
                      .addValue("P_ACC_NO", accNo, Types.BIGINT)
                     
                    .addValue("P_ACC_NAME", accName, Types.VARCHAR)
                     .addValue("P_REF_COMPANY_NO", recompanyNo, Types.BIGINT)
                   
                    .addValue("P_POST_FLAG", postFlag, Types.BIGINT)
                    .addValue("P_V_NO", VNo, Types.BIGINT)
                    .addValue("P_V_ID", null, Types.VARCHAR)
                    .addValue("P_GL_POSTDATE", null, Types.DATE)
                    .addValue("P_OUT_REF", "", Types.VARCHAR)
                    .addValue("P_OUT_MSG", "", Types.VARCHAR)
                    .addValue("P_OUT_STATUS", "", Types.BIGINT)                   
                    .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                    .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                    ;
            result = call.execute(in);
            return result;
       
      
    }
}
