/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1125Dao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.ac.dao.AC1125Dao;
import com.pridesyserp.ac.jpa.entity.AcInTrn;
import com.pridesyserp.ac.jpa.entity.AcInTrndtl;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Shahad 
 */
@Repository
public class AC1125DaoOrcl implements AC1125Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public AC1125DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procDataDelete(AcInTrndtl dtlTrn) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", dtlTrn.TRN_NO);
        param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param01.put("P_CURR_BU", dtlTrn.CURR_BU);
        param01.put("P_QTY", dtlTrn.QTY);
        param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param01.put("P_FLAG", dtlTrn.FLAG);//1
        param01.put("P_IR_FLAG", "R");

        Map result = spRepo.callProcedure(null, "PG_IN1028_DATA_DELETE", param01);

        return result;

    }

    @Override
    public Map procItemSrlRangeStock(AcInTrndtl data) {

        Map<String, Object> param = new HashMap();

        param.put("P_START_NO", data.START_NO);
        param.put("P_END_NO", data.END_NO);
        param.put("P_ITEMSRL_NO", data.ITEMSRL_NO);
        param.put("P_SL_NO", data.SL_NO);
        param.put("P_ISU_ITEMSRL_NO", data.ISU_ITEMSRL_NO);
        param.put("P_DML_TYPE", data.DML_TYPE);

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_ITEMSRL_RANGE_STOCK", param);

        return result;

    }

    @Override
    public Map procgetTrnNoValidation(AcInTrn master) {

        Map<String, Object> param = new HashMap();
        param.put("P_OLD_TRN_NO", master.OLD_TRN_NO);
        param.put("P_NEW_TRN_NO", master.NEW_TRN_NO);
        
        Map result = spRepo.callProcedure(null, "PG_IN1028_TRN_NO_VALIDATION", param);
        return result;

    }

    @Override
    public AcInTrndtl procGetStockQty(AcInTrndtl master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_PP_FLAG", master.PP_FLAG);
        param01.put("P_SRL_FLAG", master.SRL_FLAG);
        param01.put("P_ITEM_NO", master.ITEM_NO);
        param01.put("P_CURR_BU", master.CURR_BU);
        param01.put("P_COST_NO", master.COST_NO);
        param01.put("P_BATCH", master.BATCH);
      
        param01.put("P_TRN_DATE", master.TRN_DATE);
        param01.put("P_TRN_NO", master.TRN_NO);
        param01.put("P_SOURCE_NO", master.SOURCE_NO);
        param01.put("P_SOURCE_REQUIRED", master.SOURCE_REQUIRED);

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param01);
        
        master.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
        master.STOCK_LIMIT_COLOR  = ParserUtils.getString(result, "P_COLOR");
        master.SOURCE_STOCK_QTY  = ParserUtils.getDouble(result, "P_SOURCE_STOCK_QTY");
        master.GROUP_STOCK_QTY  = ParserUtils.getDouble(result, "P_GROUP_STOCK_QTY");

        return master;
    }
    
    
    
    @Override
    public Map procGetBatchInfo(AcInTrn master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);        
        param.put("P_SRL_RANGE_FLAG", master.SRL_RANGE_FLAG);
        param.put("P_SRL_FLAG", master.SRL_FLAG);
        param.put("P_COST_PP_FLAG", master.COST_PP_FLAG);  
        param.put("P_SOURCE_NO", master.SOURCE_NO);    
        
        Map result = spRepo.callProcedure(null, "PG_IN1028_LOV_BATCH_INFO", param);
        return result;

    }

    @Override
    public Map procUpdateGatePassFlag(Map<String, Object> data) {
        Map<String, Object> param = new HashMap();

        param.put("P_TRN_NO", Long.parseLong(data.get("TRN_NO").toString()));
        param.put("P_GATE_PASS_FLAG", Long.parseLong(data.get("GATE_PASS_FLAG").toString())); 

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_GATE_PASS_FLAG", param);
        return result;
    }

    @Override
    public void procReqSettlement(Map<String, Object> data) {
        
        Map<String, Object> param = new HashMap();

        param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        param.put("P_SETTLEMENT_FLAG", Long.parseLong(data.get("SETTLEMENT_FLAG").toString())); 

        spRepo.callProcedure(null, "PS_IN1028_REQ_SETTLEMENT", param);
    }

    @Override
    public Map procDfaultLocQtySave(Long TRN_NO) {
        Map<String, Object> param = new HashMap();
        
        param.put("P_TRN_NO", TRN_NO);
        
        Map result = spRepo.callProcedure(null, "PS_IN1028_DEFAULT_LOC_QTY_SAVE", param);
        return result;
    }

}

