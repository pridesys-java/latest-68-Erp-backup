/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1151Dao;
import com.pridesyserp.in.jpa.entity.InItem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1151DaoOrcl implements IN1151Dao {

    private final NamedParameterJdbcTemplate db;    
    
    @Autowired
    SpRepo spRepo;
        @Autowired
    AuthService auth;

    @Autowired
    public IN1151DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
      @Override
    public Map procGroupFlagUpdate(InItem data) {

        Map<String, Object> param = new HashMap();

        param.put("P_ITEM_NO", data.ITEM_NO);
         param.put("P_GROUP_FLAG", data.GROUP_FLAG);
        Map result = spRepo.callProcedure(null, "PS_IN1151_GROUP_FLAG_UPDATE", param);

        return result;

    }
    
    
      @Override
    public Map procAssignGroupModule(InItem data) {

        Map<String, Object> param = new HashMap();

        param.put("P_ITEM_NO", data.ITEM_NO);
        param.put("P_SL", data.SL);
        param.put("P_PR", data. PR);
        param.put("P_INV", data.INV);
        param.put("P_FA", data.FA);
        param.put("P_OO", data.OO);
        param.put("P_PD", data. PD);
        Map result = spRepo.callProcedure(null, "PS_IN1151_ASSIGN_GROUP_MODULE", param);

        return result;

    }
    
    @Override   
    public Map procStoreItem(InItem data) {

        Map<String, Object> param = new HashMap();

        param.put("P_ITEM_NO", data.ITEM_NO);
        Map result = spRepo.callProcedure(null, "PS_IN1163_INSERT_STOREITEM", param);

        return result;

    }
    
     @Override
    public InItem getOtStatus(InItem hrattendance) {

        //Start QUERY1
        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_ST_DATE", hrattendance.APPROVED_DATE);

        List result01 = spRepo.callFunctionForList("FG_HR1059_ATTN_REGISTER", pram_01);

        String[] item = new String[result01.size()];
        result01.toArray(item);

        for (int i = 0; i < item.length; i++) {
            
            

        }

        
    
        return hrattendance;
    }

    
     @Override
    public InItem syncHoliday1(InItem data) {
       
           
            Map<String, Object> pram_01 = new HashMap();
          //  pram_01.put("P_DATE", data.SCHEDULE_DATE);
            pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
            pram_01.put("G_USER_NO", auth.getUserNo());

            Map result01 = spRepo.callFunctionMap("FG_HR1005_CALENDAR_HOLIDAY", pram_01);
        

        
        return data;
    }
}