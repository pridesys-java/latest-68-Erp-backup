/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1052Dao;
import com.pridesyserp.in.jpa.entity.InTrndtl;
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
public class IN1052DaoOrcl implements IN1052Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1052DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map procDataDelete(InTrndtl dtlTrn) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", dtlTrn.TRN_NO);
        param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param.put("P_CURR_BU", dtlTrn.CURR_BU);
        param.put("P_QTY", dtlTrn.QTY);
        param.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param.put("P_FLAG", dtlTrn.FLAG);//1
        param.put("P_IR_FLAG", "I");
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param);

        return result;

    }

    
    @Override
    public void postInsert(InTrndtl dtlTrn) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param.put("P_TRN_NO", dtlTrn.TRN_NO);
        param.put("P_CURR_BU", dtlTrn.CURR_BU);
        param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param.put("P_SRL_FLAG", dtlTrn.SRL_FLAG);
        param.put("P_BATCH_ISSUE_TYPE",dtlTrn.BATCH_ISSUE_TYPE);
        param.put("P_ISU_QTY", dtlTrn.ISU_QTY);
        param.put("P_TRND_NO", dtlTrn.TRND_NO);  
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
 
       spRepo.callProcedure(null, "PS_IN1052_TRNDTL_POST_INSERT", param);
    
      

    }
    
     
    @Override
    public Map procGetStockQty(InTrndtl data) {

        Map<String, Object> param = new HashMap();

        param.put("P_PP_FLAG", data.PP_FLAG);
        param.put("P_SRL_FLAG", data.SRL_FLAG);
        param.put("P_ITEM_NO", data.ITEM_NO);
        param.put("P_CURR_BU", data.CURR_BU);

        param.put("P_COST_NO", data.COST_NO);
        param.put("P_BATCH", data.BATCH);
        param.put("P_TRN_DATE", data.TRN_DATE);
        param.put("P_TRN_NO", data.TRN_NO);

        param.put("P_SOURCE_NO", data.SOURCE_NO);
        param.put("P_SOURCE_REQUIRED", data.SOURCE_REQUIRED);

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_GET_STOCK_QTY", param);

        return result;

    }

}