/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1099Dao;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1099DaoOrcl implements HR1099Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1099DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
   
    
  
   @Override

    public Map processIncrementInsert(HrIncrement data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
        param.put("P_JOBTITLE_LIST_NO", data.JOBTITLE_LIST_NO);
        param.put("P_JOIN_DATE", data.JOIN_DATE);
        param.put("P_SCALE_NO", data.SCALE_NO);
        param.put("P_CTRL_SCALE_NO", data.CTRL_SCALE_NO);
        param.put("P_STEP_NO ", data.STEP_NO );
        param.put("P_INCREMENT_TYPE", data.INCREMENT_TYPE);

        param.put("P_BASIC", data.BASIC );
        param.put("P_SPECIAL_BASIC", data.SPECIAL_BASIC);
        param.put("P_INCREMENT_ELEMENT1", data.INCREMENT_ELEMENT1);
        param.put("P_PER", data.PER);
        param.put("P_PER_ON", data.PER_ON);
        param.put("P_INC_RATE", data.INC_RATE );
        
         param.put("P_ACTUAL_INCR_AMT", data.ACTUAL_INCR_AMT );
        param.put("P_MAX_AMT", data.MAX_AMT);
        param.put("P_INC_AMT", data.INC_AMT);
        param.put("P_NEXT_INCR_DATE", data.NEXT_INCR_DATE);
        param.put("P_JOBTITLE_DATE", data.JOBTITLE_DATE);
       

        Map result = spRepo.callProcedure(null, "PS_HR1099_MASTER_INSERT", param);
         

        return result;

    }
    
    
     @Override

    public Map processPostInsert(HrIncrement data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
        param.put("P_NEW_BASIC", data.NEW_BASIC);
        param.put("P_NEW_GROSS", data.NEW_GROSS);
        param.put("P_EMPPAYROLL_NO", data.EMPPAYROLL_NO);
        param.put("P_ELEMENT_NO", data.ELEMENT_NO);
        param.put("P_INCREMENT_NO", data.INCREMENT_NO );
        param.put("P_STEP_NO", data.STEP_NO);
        param.put("P_SCALE_NO", data.SCALE_NO );
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_PAYROLLDTL", data.PAYROLLDTL);       
        param.put("P_INC_BASIC", data.INC_BASIC);
        param.put("P_INCREMENT_ELEMENT1", data.INCREMENT_ELEMENT1);      
       

        Map result = spRepo.callProcedure(null, "PS_HR1099_POST_INSERT", param);
         

        return result;

    }

 
    
     @Override
    public Map processPreDelete(HrIncrement data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_NEW_BASIC", data.NEW_BASIC);
        param.put("P_OLD_GROSS", data.OLD_GROSS);
        param.put("P_INCREMENT_NO", data.INCREMENT_NO);       

        Map result = spRepo.callProcedure(null, "PS_HR1099_PRE_DELETE", param);
         

        return result;

    }
    
     @Override
    public Map processPostDelete(HrIncrement data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
          

        Map result = spRepo.callProcedure(null, "PS_HR1099_POST_DELETE", param);
         

        return result;

    }
    
    
    
     @Override
    @Transactional
     public Map processApplyDdefIncrement(HrIncrement data) {

        Map<String, Object> param = new HashMap();
         param.put("P_SCALE_NO", data.SCALE_NO);
         param.put("P_INC_PER", data.INC_PER);
         param.put("P_INC_RATE", data.INC_RATE);
         param.put("P_AMT", data.AMT);
         param.put("P_INC_AMT", data.INC_AMT);  
         param.put("P_CURRENT_BASIC", data.CURRENT_BASIC);
         param.put("P_NEW_BASIC", data.NEW_BASIC);
         param.put("P_STEP_NO", data.STEP_NO);        
         param.put("P_TYPE", data.TYPE);
         param.put("P_OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);
         param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
         param.put("P_NEXT_INCR_DATE", data.NEXT_INCR_DATE);
         param.put("P_EMP_NO", data.EMP_NO);
         param.put("P_PER_ON", data.PER_ON); 
         param.put("P_MAX_AMT", data.MAX_AMT);
         param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);      
         param.put("P_JOIN_DATE", data.JOIN_DATE);    
         param.put("P_APPROVE_BY", data.APPROVE_BY);  
         param.put("P_PAYROLLDTL", data.PAYROLLDTL);     
          Map result = spRepo.callProcedure(null, "PS_HR1099_APPLY_DEF_INCREMENT", param);        

        return result;

    }
     
    @Override
    @Transactional
    public Map processMassDelete(HrIncrement data) {

        Map<String, Object> param = new HashMap();

        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_CHK_SELECT", data.CHK_SELECT);

        Map result = spRepo.callProcedure(null, "PS_HR1099_MASS_DELETE", param);

        return result;

    }
  
}
