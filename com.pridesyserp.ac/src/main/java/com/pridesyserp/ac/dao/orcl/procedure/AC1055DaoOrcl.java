/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1055Dao;
import java.sql.Types;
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
 * @author pridesys
 */
@Repository
public class AC1055DaoOrcl implements AC1055Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1055DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    @Transactional
    public void updateBudget(Long periodNo, Long budgetNo, Long buNo, Long trnBu, Long accNo, Double amt,
            Long empNo, Long budgetTransNo, Long userNo, Long companyNo) {

        SimpleJdbcCall call1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call1.execute(in1);

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PRC_BUDGET_UPDATE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_period_no", periodNo, Types.BIGINT)
                .addValue("p_budget_no", budgetNo, Types.BIGINT)
                .addValue("p_bu_no", buNo, Types.BIGINT)
                .addValue("p_trn_bu", trnBu, Types.BIGINT)
                .addValue("p_acc_no", accNo, Types.BIGINT)
                .addValue("p_amt", amt, Types.DOUBLE)
                .addValue("p_emp_no", empNo, Types.BIGINT)
                .addValue("p_budgettrans_no", budgetTransNo, Types.BIGINT)
                .addValue("g_user_no", userNo, Types.BIGINT);

        call.execute(in);
    }

//    CREATE OR REPLACE procedure BMS.p_budget_accept (
//    p_budgettrans_no    number ,
//    p_accept_comments   varchar2,
//    p_emp_no            number,
//    p_flag              number )
    @Override
    @Transactional
    public void updateBudgetTransfer(Long periodNo, Long budgetNo, Long buNo, Long trnBu, Long accNo, Double amt,
            Long empNo, Long budgetTransNo, Long flag, Long companyNo) {

        SimpleJdbcCall call1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call1.execute(in1);

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("p_budget_trn");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_period_no", periodNo, Types.BIGINT)
                .addValue("p_budget_no", budgetNo, Types.BIGINT)
                .addValue("p_bu_no", buNo, Types.BIGINT)
                .addValue("p_trn_bu", trnBu, Types.BIGINT)
                .addValue("p_acc_no", accNo, Types.BIGINT)
                .addValue("p_amt", amt, Types.DOUBLE)
                .addValue("p_emp_no", empNo, Types.BIGINT)
                .addValue("p_budgettrans_no", budgetTransNo, Types.BIGINT)
                .addValue("p_flag", flag, Types.BIGINT);

        call.execute(in);
    }
}
//p_budget_trn (:p_period_no,
//                                                       :p_budget_no,
//                                                       :p_bu_no,
//                                                       :p_trn_bu,
//                                                      :p_acc_no,
//                                                      :p_amt,
//                                                     :p_emp_no,
//                                                     :p_budgettrans_no,
//                                                     :p_flag
//                                                     )
//
//                            
//                           
//                PARAMETER
//                ====================================================
//                P_PERIOD_NO(NUMBER)=QUERY1.PERIOD_NO
//                P_BUDGET_NO(NUMBER)=QUERY1.TO_BUDGET_NO
//                P_BU_NO(NUMBER)=QUERY1.TO_BU_NO 
//                P_TRN_BU(NUMBER)=QUERY1.FROM_BU_NO
//                P_ACC_NO(NUMBER)=QUERY1.TO_ACC_NO
//                P_AMT(NUMBER)=QUERY1.TRANS_AMT
//                P_EMP_NO(NUMBER)=G_EMP_NO
//                p_budgettrans_no= QUERY1.BUDGETTRANS_NO
//                p_flag= 0
//

