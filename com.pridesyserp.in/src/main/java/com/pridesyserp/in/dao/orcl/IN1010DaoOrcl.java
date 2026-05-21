/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1010Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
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
public class IN1010DaoOrcl implements IN1010Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1010DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map processTrnDtlPostInsert(InTrndtl dtlTrn) {

         Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", dtlTrn.TRN_NO);
        param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param01.put("P_CURR_BU", dtlTrn.CURR_BU);
        param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param01.put("P_SRL_FLAG", dtlTrn.SRL_FLAG);
        param01.put("P_ISU_QTY", dtlTrn.ISU_QTY);
        param01.put("P_BATCH_ISSUE_TYPE", dtlTrn.BATCH_ISSUE_TYPE);
        param01.put("P_TRND_NO", dtlTrn.TRND_NO);

        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1010_TRNDTL_POST_INSERT", param01);
        dtlTrn.OUT_MESSEGE = ParserUtils.getString(result, "P_OUT_MSG");
        return result;

    }
    
     @Override
    public Map processItemSrlStock(InTrn master) {

        Map<String, Object> param = new HashMap();
        param.put("P_START_NO", master.START_NO);
        param.put("P_END_NO", master.END_NO);
        param.put("P_ITEMSRL_NO", master.ITEMSRL_NO);
        param.put("P_SL_NO", master.SL_NO);
        param.put("P_ISU_ITEMSRL_NO", master.ISU_ITEMSRL_NO);
        param.put("P_DML_TYPE", master.DML_TYPE);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1010_ITEMSRL_RANGE_STOCK", param);
        return result;

    }
    
    //QUERY6
      @Override
    public Map processFabsrlDataDelete(InItemsrl master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_PATTERN", master.PATTERN);
        param.put("P_WIDTH", master.WIDTH);
        param.put("P_BATCH_NO", master.BATCH_NO);
        param.put("P_ROLE", master.ROLE);
        param.put("P_SHADE", master.SHADE);
        param.put("P_SHRINKAGE", master.SHRINKAGE);
        param.put("P_FALL_POINT", master.FALL_POINT);
        param.put("P_QTY", master.QTY);
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_FLAG", 2);
        param.put("P_IR_FLAG", 'I');
        Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", param);
        master.P_NO = ParserUtils.getLong(result, "P_NO");
        return result;

    }
    
    //QUERY7
      @Override
    public Map processFabsrlData2Delete(InItemsrl master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_PATTERN", master.PATTERN);
        param.put("P_WIDTH", master.WIDTH);
        param.put("P_BATCH_NO", master.BATCH_NO);
        param.put("P_ROLE", master.ROLE);
        param.put("P_SHADE", master.SHADE);
        param.put("P_SHRINKAGE", master.SHRINKAGE);
        param.put("P_FALL_POINT", master.FALL_POINT);
        param.put("P_QTY", master.QTY);
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_FLAG", 2);
        param.put("P_IR_FLAG", 'I');

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", param);
        master.P_NO = ParserUtils.getLong(result, "P_NO");
        return result;

    }
    
    //QUERY8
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
        param.put("P_FLAG", 2);
        param.put("P_IR_FLAG", 'I');

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_LOCSRL0_DATA_DELETE", param);
        master.P_NO = ParserUtils.getLong(result, "P_NO");
        return result;

    }
    
    //QUERY9
    @Override
       public Map srlRcvChk(InItemsrl master) {

       Map<String, Object> param = new HashMap();
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_SO_DTL_NO", master.SO_DTL_NO);
        param.put("P_SRL_CURR_BU", master.SRL_CURR_BU);
        param.put("P_SRL_ITEM_NO", master.SRL_ITEM_NO);
        param.put("P_SRL_BATCH_NO", master.SRL_BATCH_NO);
        param.put("P_SRL_ROLE", master.SRL_ROLE);
      
        Map result = spRepo.callFunctionMap(null, "FG_IN1010_RCV_CHK", param);
        master.BATCH_QTY = ParserUtils.getDouble(result, "BATCH_QTY");
        return result;


    }
   

}