/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1003Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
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
public class IN1003DaoOrcl implements IN1003Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1003DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
     @Override
    public Map saveDirectApproval(InPurreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_APPROVE_EMP_NO", master. APPROVE_EMP_NO);
        param.put("P_APPROVE_DATE", master.APPROVE_DATE);
        param.put("P_PREQ_STAT", master.PREQ_STAT);
        param.put("P_DA_CHECK", master.DA_CHECK);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1003_DIRECT_APPROVAL", param);
        return result;

    }
    
     @Override
    public Map saveStatusUpdate(InPurreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_REMARKS", master.REMARKS);
        param.put("P_USER_NO", auth.getUserNo());
        param.put("P_COMPANY_NO", auth.getCompanyNo());
        param.put("P_BU_NO", master.BU_NO);
        param.put("P_SUBMENU_ID", master.SUBMENU_ID);
        param.put("APP_PROCESSTYPE_NO", "5032000001");
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_PUR_STATUS_UPDATE", param);
        return result;

    }
    
     @Override
     public Map procGetPurStatus(InPurreq master) {
         
         Map<String, Object> param01 = new HashMap();
         param01.put("P_PREQ_NO", master.PREQ_NO);
         param01.put("P_STATUS_NO", master.STATUS_NO);
         param01.put("P_REMARKS", master.REMARKS);
         param01.put("P_COMPANY_NO", master.COMPANY_NO);

         Map result = spRepo.callProcedure(null, "PS_IN1003_PUR_STATUS_UPDATE", param01);

         return result;
     }

}