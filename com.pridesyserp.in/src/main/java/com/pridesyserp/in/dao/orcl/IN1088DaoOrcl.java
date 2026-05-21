/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1088Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1088DaoOrcl implements IN1088Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1088DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

//QUERY3
//QUERY4
    @Override
    public Map procDataDelete(InTrndtl dtlTrn) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", dtlTrn.TRN_NO);
        param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param01.put("P_CURR_BU", dtlTrn.CURR_BU);
        param01.put("P_QTY", dtlTrn.QTY);
        param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param01.put("P_FLAG", dtlTrn.FLAG);//1
        param01.put("P_IR_FLAG", "R");

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param01);

        return result;

    }

    //QUERY5
    @Override
    public InTrndtl getUnitPrice(InTrndtl data) {

        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_TRN_BU", data.TRN_BU);
        pram_01.put("P_ITEM_NO", data.ITEM_NO);
        pram_01.put("P_REF_TRN_NO", data.REF_TRN_NO);

        pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
        pram_01.put("G_USER_NO", auth.getUserNo());

        data.UNIT_PRICE = spRepo.callFunctionNumber("FG_IN_COMM_GET_UNIT_PRICE", pram_01).doubleValue();

        return data;
    }

    //QUERY6
    //  QUERY7
    @Override
    public Map processLocSrlDat0Delete(InLocation master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_LOC_NO", master.LOC_NO);
        param.put("P_SOURCE_NO", master.SOURCE_NO);
        param.put("P_QTY", master.QTY);
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_FLAG", master.FLAG); //0 for QUERY6// 1 for QUERY7
        param.put("P_IR_FLAG", 'R');

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_LOCSRL0_DATA_DELETE", param);
        master.P_NO = ParserUtils.getLong(result, "P_NO");
        return result;

    }

    //QUERY8
    @Override
    public void procfabSrl3DataDelete(InItemsrl master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", master.TRN_NO);
        param01.put("P_CURR_BU", master.CURR_BU);
        param01.put("P_ITEM_NO", master.ITEM_NO);
        param01.put("P_PATTERN", master.PATTERN);
        param01.put("P_WIDTH", master.WIDTH);
        param01.put("P_BATCH_NO", master.BATCH_NO);
        param01.put("P_ROLE", master.ROLE);
        param01.put("P_SHADE", master.BATCH_NO);
        param01.put("P_SHRINKAGE", master.SHRINKAGE);
        param01.put("P_FALL_POINT", master.FALL_POINT);
        param01.put("P_QTY", master.QTY);
        param01.put("P_TRN_DATE", master.TRN_DATE);
        param01.put("P_FLAG", 1);
        param01.put("P_IR_FLAG", "I");

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", param01);
        master.P_NO = ParserUtils.getLong(result, "P_NO");

    }

    //QUERY9  
    @Override
    public void procfabSrl2DataDelete(InItemsrl master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", master.TRN_NO);
        param01.put("P_CURR_BU", master.CURR_BU);
        param01.put("P_ITEM_NO", master.ITEM_NO);
        param01.put("P_PATTERN", master.PATTERN);
        param01.put("P_WIDTH", master.WIDTH);
        param01.put("P_BATCH_NO", master.BATCH_NO);
        param01.put("P_ROLE", master.ROLE);
        param01.put("P_SHADE", master.BATCH_NO);
        param01.put("P_SHRINKAGE", master.SHRINKAGE);
        param01.put("P_FALL_POINT", master.FALL_POINT);
        param01.put("P_SOURCE_NO", master.SOURCE_NO);
        param01.put("P_QTY", master.QTY);
        param01.put("P_TRN_DATE", master.TRN_DATE);
        param01.put("P_FLAG", 1);
        param01.put("P_IR_FLAG", "I");

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", param01);
        master.P_NO = ParserUtils.getLong(result, "P_NO");

    }

    //QUERY10
    @Override
    public void procFabSrl3DataDelete(InItemsrl master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", master.TRN_NO);
        param01.put("P_CURR_BU", master.CURR_BU);
        param01.put("P_ITEM_NO", master.ITEM_NO);
        param01.put("P_PATTERN", master.PATTERN);
        param01.put("P_WIDTH", master.WIDTH);
        param01.put("P_BATCH_NO", master.BATCH_NO);
        param01.put("P_ROLE", master.ROLE);
        param01.put("P_SHADE", master.BATCH_NO);
        param01.put("P_SHRINKAGE", master.SHRINKAGE);
        param01.put("P_FALL_POINT", master.FALL_POINT);
        param01.put("P_QTY", master.QTY);
        param01.put("P_TRN_DATE", master.TRN_DATE);
        param01.put("P_FLAG", 0);
        param01.put("P_IR_FLAG", "R");

        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", param01);
        master.P_NO = ParserUtils.getLong(result, "P_NO");

    }

    //QUERY11 
    @Override
    public void procfabSrl2DataDelete_11(InItemsrl master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", master.TRN_NO);
        param01.put("P_CURR_BU", master.CURR_BU);
        param01.put("P_ITEM_NO", master.ITEM_NO);
        param01.put("P_PATTERN", master.PATTERN);
        param01.put("P_WIDTH", master.WIDTH);
        param01.put("P_BATCH_NO", master.BATCH_NO);
        param01.put("P_ROLE", master.ROLE);
        param01.put("P_SHADE", master.BATCH_NO);
        param01.put("P_SHRINKAGE", master.SHRINKAGE);
        param01.put("P_FALL_POINT", master.FALL_POINT);
        param01.put("P_SOURCE_NO", master.SOURCE_NO);
        param01.put("P_QTY", master.QTY);
        param01.put("P_TRN_DATE", master.TRN_DATE);
        param01.put("P_FLAG", 0);
        param01.put("P_IR_FLAG", "R");

        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", param01);
        master.P_NO = ParserUtils.getLong(result, "P_NO");

    }

    @Override
    public Map procItemSrlRangeStock(InTrndtl data) {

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
    @Transactional
    public InTrndtl procGetStockQty(InTrndtl master) {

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

        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param01);
        master.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
        master.STOCK_LIMIT_COLOR = ParserUtils.getString(result, "P_COLOR");

        return master;
    }
    
    //QUERY12

    @Override
    public Map procPostUpdateTrnDtl(InTrndtl master) {
        DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
        String todayStr = dateFormat.format(Calendar.getInstance().getTime());
        Map<String, Object> param = new HashMap();
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_REF_TRND_NO", master.REF_TRND_NO);
        param.put("P_RCV_QTY", master.RCV_QTY);
        param.put("P_UOM_NO", master.UOM_NO);
        param.put("P_SS_MODIFIER", auth.getUserNo());
        param.put("P_SS_MODIFIED_ON", todayStr);      
        param.put("P_SS_OG_NO", auth.getCompanyNo());       
     

        Map result = spRepo.callProcedure(null, "PS_IN1088_POST_UPDATE_TRNDTL", param);
        master.NEW_TRN_NO = ParserUtils.getLong(result, "P_NEW_TRN_NO");
        return result;

    }
    
    
    //QUERY13

    @Override
    public Map procPostInsertTrnDtl(InTrndtl master) {
        Map<String, Object> param = new HashMap();
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
        param.put("P_TRN_BU", master.TRN_BU);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_ITEM_NAME", master.ITEM_NAME);
        param.put("P_RCV_QTY", master.RCV_QTY);
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_TEMP_REF_NO", master.TEMP_REF_NO);
        param.put("P_SOURCE_NO", master.SOURCE_NO);
        param.put("P_TRND_NO", master.TRND_NO);
        param.put("P_PROGRAM_NO", master.PROGRAM_NO);

        Map result = spRepo.callProcedure(null, "PS_IN1088_POST_INSERT_TRNDTL", param);
        master.NEW_TRN_NO = ParserUtils.getLong(result, "P_NEW_TRN_NO");
        return result;

    }
    
     //QUERY14

    @Override
    public Map procPostInsertItemSrl(InItemsrl master) {
        Map<String, Object> param = new HashMap();
        
        param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
        param.put("P_TEMP_REF_NO", master.TEMP_REF_NO);
        param.put("P_TRN_BU", master.TRN_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);       
        param.put("P_TRND_NO", master.TRND_NO);
        param.put("P_BATCH_QTY", master.BATCH_QTY);
        param.put("P_BATCH_NO", master.BATCH_NO);      
        param.put("P_SERIAL_NO", master.SERIAL_NO);        
        param.put("P_LOCATION_DESCRIPTION", master.LOCATION_DESCRIPTION);
         param.put("P_ROLE", master.ROLE);       
        param.put("P_FALL_POINT", master.FALL_POINT);       
        

        Map result = spRepo.callProcedure(null, "PS_IN1088_POST_INSERT_ITEMSRL", param);
     
        return result;

    }
    
    
    //QUERY15

    @Override
    public Map procPostUpdateItemSrl(InItemsrl master) {
         DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
        String todayStr = dateFormat.format(Calendar.getInstance().getTime());
        Map<String, Object> param = new HashMap();
        param.put("P_TRN_BU", master.TRN_BU);
        param.put("P_REF_TRND_NO", master.REF_TRND_NO);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_BATCH_NO", master.BATCH_NO); 
        param.put("P_SERIAL_NO", master.SERIAL_NO);        
        param.put("P_SS_MODIFIER", auth.getUserNo());
        param.put("P_SS_MODIFIED_ON", todayStr);
        param.put("P_COL1", master.COL1);
        param.put("P_COL2", master.COL2);      
        param.put("P_COL3", master.COL3);  
        param.put("P_COL4", master.COL4);    
        
        param.put("P_COL5", master.COL5);
        param.put("P_COL6", master.COL6);      
        param.put("P_COL7", master.COL7);  
        param.put("P_COL8", master.COL8); 
        param.put("P_COL9", master.COL9); 
        param.put("P_COL10", master.COL10); 
        param.put("P_PHONE_NO", master.PHONE_NO);
        param.put("P_CATEGORY", master.CATEGORY);
        param.put("P_SERIES_NO", master.SERIES_NO);
        param.put("P_BATCH_QTY", master.BATCH_QTY);   
        Map result = spRepo.callProcedure(null, "PS_IN1088_POST_UPDATE_ITEMSRL", param);     
        return result;

    }
     //QUERY16
    @Override
    public Map procgetTrnNoValidation(InTrn master) {

        Map<String, Object> param = new HashMap();
        param.put("P_OLD_TRN_NO", master.OLD_TRN_NO);
        Map result = spRepo.callProcedure(null, "PG_IN_COMM_TRN_NO_VALIDATION", param);
        master.NEW_TRN_NO = ParserUtils.getLong(result, "P_NEW_TRN_NO");
        master.ERROR = ParserUtils.getString(result, "P_ERROR");
        return result;

    }
    
    @Override
    public boolean delete(Long id){
        StringBuilder sql = new StringBuilder();
        
        sql.append("DELETE FROM IN_LOCATION  WHERE TRND_NO=:TRND_NO");
        
        Map<String, Object> param = new HashMap();
        param.put("TRND_NO", id);
        
        return db.update(sql.toString(), param) == 1;
    }
    
    @Override
    public boolean deleteSrl(Long id){
        StringBuilder sql = new StringBuilder();
        
        sql.append("DELETE FROM IN_ITEMSRL  WHERE TRND_NO=:TRND_NO");
        
        Map<String, Object> param = new HashMap();
        param.put("TRND_NO", id);
        
        return db.update(sql.toString(), param) == 1;
    }

}
