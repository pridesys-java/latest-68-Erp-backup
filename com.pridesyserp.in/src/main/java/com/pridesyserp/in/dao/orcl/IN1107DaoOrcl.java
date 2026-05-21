/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1107Dao;
import com.pridesyserp.in.jpa.entity.InLoanreq;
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
public class IN1107DaoOrcl implements IN1107Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1107DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
       
       @Override
    public Map saveApprove(InLoanreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
      
        Map result = spRepo.callProcedure(null, "PS_IN1107_APPROVE", param);
        return result;

    }

}