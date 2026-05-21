/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1054Dao;
import java.sql.Types;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;

/**
 *
 * @author pridesys
 */
public class AC1054DaoOrcl implements AC1054Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1054DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

  
    @Override
    public void updateBudget(Long periodNo, Long budgetNo, Long buNo, Long trnBu, Long accNo, Long amt,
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
                .addValue("p_amt", amt, Types.BIGINT)
                .addValue("p_emp_no", empNo, Types.BIGINT)
                .addValue("p_budgettrans_no", budgetTransNo, Types.BIGINT)
                .addValue("g_user_no", userNo, Types.BIGINT);

        call.execute(in);
    }

}
//prc_budget_update (p_period_no      number,
//                                                   p_budget_no   number,
//                                                   p_bu_no       number,
//                                                   p_trn_bu      number,
//                                                   p_acc_no      number,
//                                                   p_amt         number,
//                                                   p_emp_no      number,
//                                                   p_budgettrans_no number,
//                                                   g_user_no number)
