/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1047Dao;

import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Types;
import java.util.List;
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
public class AC1047DaoOrcl implements AC1047Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1047DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

  

    @Override
    @Transactional
    public void updateBudget(Long p_period, Long p_budget_no, Long P_bu_no, Long p_trn_bu, Long P_acc_no, Double p_amt, Long empNo, Long userNo) {

        SimpleJdbcCall call_1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in_1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", 1, Types.BIGINT);
        call_1.execute(in_1);

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("prc_budget_update");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_period", p_period, Types.BIGINT)
                .addValue("p_budget_no", p_budget_no, Types.BIGINT)
                .addValue("P_bu_no", P_bu_no, Types.BIGINT)
                .addValue("p_trn_bu", p_trn_bu, Types.BIGINT)
                .addValue("p_acc_no", P_acc_no, Types.BIGINT)
                .addValue("p_amt", p_amt, Types.DOUBLE)
                .addValue("p_budgettrans_no", null, Types.BIGINT)
                .addValue("p_emp_no", empNo, Types.BIGINT)
                .addValue("g_user_no", userNo, Types.BIGINT);

        call.execute(in);

    }

}
