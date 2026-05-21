/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1052Dao;
import java.sql.Types;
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
public class AC1052DaoOrcl implements AC1052Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1052DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    @Transactional
    public Map updateBudgetHead(Long periodno, Long budgetNo, Long buNo,
            Long trnBu, Long accNo, Long trnAccno, Double amt, Long empNo, Long companyNo) {

        SimpleJdbcCall call1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call1.execute(in1);

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("prc_budget_head_update");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_period", periodno, Types.BIGINT)
                .addValue("P_BUDGET_NO", budgetNo, Types.BIGINT)
                .addValue("P_bu_no", buNo, Types.BIGINT)
                .addValue("p_trn_bu", trnBu, Types.BIGINT)
                .addValue("P_acc_no", accNo, Types.BIGINT)
                .addValue("p_trn_acc_no", trnAccno, Types.BIGINT)
                .addValue("p_amt", amt, Types.DOUBLE)
                .addValue("P_EMP_NO", empNo, Types.BIGINT);
        Map<String, Object> result = call.execute(in);
        return result;
    }
}
