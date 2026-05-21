/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1302Dao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author ASIF AHMED (08-Mar-2022)
 */
@Repository
public class IN1302DaoOrcl implements IN1302Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public IN1302DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
     
    @Override
    public Map procPurStatusUpdate(Map<String, Object> data) {
        
        Map<String, Object> params = new HashMap();
        params.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        params.put("P_STATUS_NO", Long.parseLong(data.get("STATUS_NO").toString()));
        params.put("P_REMARKS", data.get("REMARKS"));
        params.put("P_COMPANY_NO", Long.parseLong(data.get("COMPANY_NO").toString()));

        Map result = spRepo.callProcedure(null, "PS_IN1302_PUR_STATUS_UPDATE", params);

        return result;
    }
}


