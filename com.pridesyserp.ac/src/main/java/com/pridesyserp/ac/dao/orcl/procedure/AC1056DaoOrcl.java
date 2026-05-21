/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1056Dao;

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
 * @author AZIZ
 */
@Repository
public class AC1056DaoOrcl implements AC1056Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1056DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

   
    @Override
    @Transactional
    public void updateBudgetAccept(Long budgetTransNo, String p_accept_comments, Long empNo, Long flag, Long companyNo) {

        SimpleJdbcCall call1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call1.execute(in1);

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("p_budget_accept");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_budgettrans_no", budgetTransNo, Types.BIGINT)
                .addValue("p_accept_comments", p_accept_comments, Types.VARCHAR)
                .addValue("p_emp_no", empNo, Types.BIGINT)
                .addValue("p_flag", flag, Types.BIGINT);

        call.execute(in);
    }
//CREATE OR REPLACE procedure BMS.p_budget_accept (
//    p_budgettrans_no    number ,
//    p_accept_comments   varchar2,
//    p_emp_no            number,
//    p_flag              number )

}
