/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1113Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
import java.sql.Date;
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
public class IN1113DaoOrcl implements IN1113Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1113DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
   
     @Override
    public Map procApproval(InPurreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", master.PREQ_NO);        
        param.put("P_PREQ_STAT", master.PREQ_STAT);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);      
        Map result = spRepo.callProcedure(null, "PS_IN1113_APPROVE", param);
        return result;

    }
    
     @Override 
    public String getPkId(String  prefix,Date date) {    
        Map<String, Object> param = new HashMap();
        param.put("P_JOIN_DATE", null);
        param.put("P_EMP_TYPE", null);
        param.put("P_COMPANY_NO", null);
        param.put("P_SUBMENU_ID", null);
        param.put("P_TAB_NAME", "IN_PURREQ");
        param.put("P_COL_NAME", "PREQ_ID");
        param.put("P_PK_NO", null);
        param.put("P_PREFIX_CHAR", prefix);
        param.put("P_SYSDATE", date);
        param.put("P_KEY_VAL", null);
      
        String pkId = spRepo.callFunctionString("FG_COM_PKID", param).toString();
        return pkId;
    }
   

}