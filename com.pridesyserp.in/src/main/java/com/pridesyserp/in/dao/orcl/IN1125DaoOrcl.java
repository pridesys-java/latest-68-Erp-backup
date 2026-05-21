/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1125Dao;
import com.pridesyserp.in.jpa.entity.InPurapproval;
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
public class IN1125DaoOrcl implements IN1125Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1125DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
     @Override
    public Map procDirectApproval(InPurreq master) {
        Map<String, Object> param = new HashMap();
        
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_PREQ_FROM", master.PREQ_FROM);
        param.put("P_ITEM_TYPE", master.ITEM_TYPE);
        param.put("P_APPSET_NO", master.APPSET_NO);
        param.put("P_DESCR", master.DESCR);
        param.put("P_PREQ_DATE", master.PREQ_DATE);  
        param.put("P_COMPANY_NO", master.COMPANY_NO);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1125_DIRECT_APPROVAL", param);
        return result;

    }
    
    
    
     @Override
    public Map procBudgetLeadger(InPurreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BU_NO", master.BU_NO);
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_DATE", master.DATE);      
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_BUDGET_LEADGER", param);
        return result;

    }
    
    
    
    
//     @Override
//    public Map saveStatusUpdate(InPurreq master) {
//
//        Map<String, Object> param = new HashMap();
//        param.put("P_PREQ_NO", master.PREQ_NO);
//        param.put("P_STATUS_NO", master.STATUS_NO);
//        param.put("P_REMARKS", master.REMARKS);
//        param.put("P_USER_NO", auth.getUserNo());
//        param.put("P_COMPANY_NO", auth.getCompanyNo());
//        param.put("P_BU_NO", master.BU_NO);
//        param.put("P_SUBMENU_ID", master.SUBMENU_ID);
//        param.put("APP_PROCESSTYPE_NO", "5032000001");
//        
//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
//
//        Map result = spRepo.callProcedure(null, "PS_PUR_STATUS_UPDATE", param);
//        return result;
//
//    }
    
    
     @Override
    public Map procApproval(InPurreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_APPROVAL_NO", master.APPROVAL_NO);
        param.put("P_APPROVE_DATE", master.APPROVE_DATE);
        param.put("P_APPROVE_EMP_NO", master.APPROVE_EMP_NO);      
        param.put("P_LEVEL_SEQ", master.LEVEL_SEQ);
        param.put("P_MAXLEVEL", master.MAXLEVEL);
        param.put("P_DESCR", master.DESCR);
        param.put("P_APP_NO", master.APP_NO);
        param.put("P_STATUS", master.STATUS);
       

        Map result = spRepo.callProcedure(null, "PS_IN1125_APPROVAL", param);
        return result;

    }
    
     @Override
    public Map purDirectApproval(InPurapproval master) {

        Map<String, Object> param = new HashMap();
        
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_PAYMENT_MODE", master.PAYMENT_MODE);
        param.put("P_REMARKS", master.REMARKS);      
        param.put("P_BU_NO", master.BU_NO);
        param.put("P_SUBMENU_ID", master.SUBMENU_ID);
        param.put("P_APP_PROCESSTYPE_NO", master.APP_PROCESSTYPE_NO);
        param.put("P_APPSET_NO", master.APPSET_NO);
        param.put("P_EFFECT_DATE", master.EFFECT_DATE);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1125_PUR_STATUS_UPDATE", param);
        return result;

    }
    
     
//     @Override
//    public Map procStatusUpdate(InPurreq master) {
//
//        Map<String, Object> param = new HashMap();
//        param.put("P_PREQ_NO", master.PREQ_NO);
//        param.put("P_STATUS_NO", master.ACC_NO);
//        param.put("P_PAYMENT_MODE", master.PAYMENT_MODE);      
//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
//
//        Map result = spRepo.callProcedure(null, "PS_IN1125_PUR_STATUS_UPDATE", param);
//        return result;
//
//    }
    
    
   

}