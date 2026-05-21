/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1034Dao;
import com.pridesyserp.ac.model.Chart;

import com.pridesyserp.core.utils.ParserUtils;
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
 * @author pridesys
 */
@Repository
public class AC1034DaoOrcl implements AC1034Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1034DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Transactional
    @Override
    public List<Chart> saveChartOfAccount(List<Chart> chartList) {
        for (Chart chart : chartList) {

            StringBuilder sql = new StringBuilder();
            Map<String, Object> params = new HashMap<>();
            {
                sql.append(" UPDATE AC_CHART");
                sql.append(" SET BU_NO=:BU_NO,");
                sql.append(" ACTIVE = :ACTIVE");
                sql.append(" WHERE ACC_NO=:ACC_NO");

            }
            params.put("ACC_NO", chart.ACC_NO);
            params.put("BU_NO", chart.BU_NO);
            params.put("ACTIVE", chart.ACTIVE);
            db.update(sql.toString(), params);

        }
        return chartList;
    }

   
}



