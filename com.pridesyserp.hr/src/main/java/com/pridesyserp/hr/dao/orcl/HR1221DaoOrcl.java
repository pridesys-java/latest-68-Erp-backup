/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1221Dao;
import com.pridesyserp.hr.jpa.entity.HrPromtransreq;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on January 3rd, 2023
 */
@Repository
public class HR1221DaoOrcl implements HR1221Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    private JdbcTemplate jdb;

    @Autowired
    public HR1221DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public String getPromTransFileId() {

        String id = null;
        Map<String, Object> params = new HashMap();

        try {
            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1221_FILE_ID");
            id = call.executeFunction(String.class, params);
        } catch (Exception e) {
            System.out.println(e);
        }

        return id;
    }

}
