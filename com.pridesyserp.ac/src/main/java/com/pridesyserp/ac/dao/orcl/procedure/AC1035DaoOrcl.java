/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1035Dao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;
import java.sql.Types;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public class AC1035DaoOrcl implements AC1035Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1035DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }
   
    @Override
    public List getData(String token) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_AC1035_GET_DATA");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_TOKEN_NO", token, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
//        FG_AC1035_GET_DATA (P_TOKEN_NO      VARCHAR2,
//                                                   G_COMPANY_NO    NUMBER,
//                                                   G_USER_NO       NUMBER)
    }

    @Override
    public void searchView(String token, String postFlag, Date stDate, Date endDate, Long baNo, Long costNo, Long accNo, Long companyNo) {

        if (postFlag.equals("AC_UPLEDGER_V")) {

            SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call.execute(in);
            
            SimpleJdbcCall call1 = new SimpleJdbcCall(dbTemplate).withCatalogName("k_accounts").withProcedureName("P_UPACC_LEDGER_IM");
          SqlParameterSource in1 = new MapSqlParameterSource()
                    .addValue("p_st_date", stDate, Types.DATE)
                    .addValue("p_end_date", endDate, Types.DATE)
                    .addValue("p_ba_no", baNo, Types.BIGINT)
                    .addValue("p_cost_no", costNo, Types.BIGINT)
                    .addValue("p_acc_no", accNo, Types.BIGINT)
                   .addValue("p_token_no", token, Types.VARCHAR)
                  ;
            call1.execute(in1);

            SimpleJdbcCall call2 = new SimpleJdbcCall(dbTemplate).withProcedureName("P_LEDGER_IM");
              SqlParameterSource in2 = new MapSqlParameterSource()
                    .addValue("p_st_date", stDate, Types.DATE)
                    .addValue("p_end_date", endDate, Types.DATE)
                    .addValue("p_cost_no", costNo, Types.BIGINT)
                    .addValue("p_ba_no", baNo, Types.BIGINT)                   
                    .addValue("p_token_no", token, Types.VARCHAR)
                      ;

            call2.execute(in2);

        } else {

             SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call.execute(in);
            
            
          SimpleJdbcCall callAcc = new SimpleJdbcCall(dbTemplate).withCatalogName("k_accounts").withProcedureName("P_ACC_LEDGER_IM");
          //SimpleJdbcCall callAcc = new SimpleJdbcCall(dbTemplate).withCatalogName("k_accounts").withProcedureName("P_UPACC_LEDGER_IM");
            SqlParameterSource inAcc = new MapSqlParameterSource()
                    .addValue("p_st_date", stDate, Types.DATE)
                    .addValue("p_end_date", endDate, Types.DATE)                    
                    .addValue("p_cost_no", costNo, Types.BIGINT)
                    .addValue("p_acc_no", accNo, Types.BIGINT)
                    .addValue("p_ba_no", baNo, Types.BIGINT)
                    .addValue("p_temp_flg", null, Types.BIGINT)
                    .addValue("p_token_no", token, Types.VARCHAR)
                    ;
            callAcc.execute(inAcc);

            SimpleJdbcCall callLedger = new SimpleJdbcCall(dbTemplate).withProcedureName("P_LEDGER_IM");
            SqlParameterSource inLedger = new MapSqlParameterSource()
                    .addValue("p_st_date", stDate, Types.DATE)
                    .addValue("p_end_date", endDate, Types.DATE)
                    .addValue("p_cost_no", costNo, Types.BIGINT)
                    .addValue("p_ba_no", baNo, Types.BIGINT)
                    .addValue("p_token_no", token, Types.VARCHAR)
                    ;

            callLedger.execute(inLedger);

        }

    }

    @Override
    public List getCoa() {
        SimpleJdbcCall call_1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in_1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", 1, Types.BIGINT);
        call_1.execute(in_1); 
        
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_AC1035_GET_COA");
        SqlParameterSource in = new MapSqlParameterSource();
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
        //FG_AC_COMM_CHART_OF_ACCOUNTS (
//   P_QUERYOPTIONS =33   NUMBER,
//   P_ACC_NO          NUMBER,
//   P_BU_NO           NUMBER,
//   P_BA_NO           VARCHAR2,
//   P_PERIOD_NO       VARCHAR2,
    }
}
