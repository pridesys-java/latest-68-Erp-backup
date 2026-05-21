/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1176Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1176DaoOrcl implements IN1176Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1176DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
       
       @Override
    public Map procCreated(InReq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_REQ_TO", master.REQ_TO);

        param.put("P_COST_NO", master.COST_NO);
        param.put("P_REQ_BY", master.REQ_BY);

        Map result = spRepo.callProcedure(null, "PS_IN1176_CREATE_FORWARDREQ", param);
        return result;

    }

}