/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1007Dao;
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
public class  IN1007DaoOrcl implements IN1007Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1007DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procApproved(InReq master) {

        Map<String, Object> param = new HashMap();   
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);       

        Map result = spRepo.callProcedure(null, "PS_IN1007_APPROVE", param);
        return result;

    }

    @Override
    public Map procrCreateForwardedReq(InReq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_REQ_TO", master.REQ_TO);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_REQ_BY", master.REQ_BY);      
       
        Map result = spRepo.callProcedure(null, "PS_IN1007_CREATE_FORWARDREQ", param);
        return result;

    }
  
    @Override
    public Map procSubmitReqDao(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", Long.parseLong(data.get("PREQ_NO").toString()));
        param.put("P_APRV_SUBMIT", Long.parseLong(data.get("APRV_SUBMIT").toString()));    
       
        Map result = spRepo.callProcedure(null, "PS_IN1007_SUBMIT", param);
        return result;

    }
    
    @Override
    public Map procPostInsert(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        param.put("P_BU_NO", Long.parseLong(data.get("REQ_FROM").toString()));
        
        Map result = spRepo.callProcedure(null, "PS_IN1007_POST_INSERT", param);
        return result;

    }
    
        
    @Override
    public boolean checkIfChildExist(Map<String, Object> data){
        
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT APPROVAL_NO FROM IN_REQAPPROVAL WHERE REQ_NO = :REQ_NO");
        
        try{
            Map res = db.queryForMap(sql.toString(), data);
            
            if (!res.isEmpty()){
                return true;
            }else return false;
            
        }catch(Exception e){
            return false;
        }
        
    }

    }
