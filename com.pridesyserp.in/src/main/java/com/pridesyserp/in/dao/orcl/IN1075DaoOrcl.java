/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1075Dao;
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
public class IN1075DaoOrcl implements IN1075Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1075DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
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
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param);

        return result;

    }

    @Override
    public InTrndtl procGetStockQty1(InTrndtl data) {

        Map<String, Object> pram_02 = new HashMap();
        pram_02.put("P_ITEM_NO", data.ITEM_NO);
        pram_02.put("P_REF_TRN_NO", data.REF_TRN_NO);
        pram_02.put("P_CURR_BU", data.CURR_BU);
        pram_02.put("G_USER_NO", auth.getUserNo());

        Map result02 = spRepo.callFunctionMap("FG_IN1089_PENDING_PI_LIST", pram_02);
        data.ITEM_ID = ParserUtils.getString(result02, "ITEM_ID");
        data.ITEM_NAME = ParserUtils.getString(result02, "ITEM_NAME");
        data.RCV_QTY = ParserUtils.getDouble(result02, "RCV_QTY");
        data.PENDING_QTY = ParserUtils.getDouble(result02, "PENDING_QTY");
        data.ITEM_DESC = ParserUtils.getString(result02, "ITEM_DESC");
        data.BRAND = ParserUtils.getString(result02, "BRAND");

        data.MODEL_INFO = ParserUtils.getString(result02, "MODEL_INFO");
        data.ORIGIN = ParserUtils.getString(result02, "ORIGIN");
        data.MANUFACTURER_NAME = ParserUtils.getString(result02, "MANUFACTURER_NAME");
        data.UOM = ParserUtils.getString(result02, "UOM");
        data.UOM_NO = ParserUtils.getLong(result02, "UOM_NO");
        data.SRL_FLAG = ParserUtils.getLong(result02, "SRL_FLAG");
        data.UOC = ParserUtils.getString(result02, "UOC");
        data.BASE_RELATION = ParserUtils.getDouble(result02, "BASE_RELATION");
        data.PACKING_SHORT = ParserUtils.getString(result02, "PACKING_SHORT");
        data.PER_PACK_UOC_QNTY = ParserUtils.getDouble(result02, "PER_PACK_UOC_QNTY");
         data.TRND_NO = ParserUtils.getLong(result02, "TRND_NO");
           data.I_QTY = ParserUtils.getDouble(result02, "I_QTY");
           
        data.UNIT_PRICE = ParserUtils.getDouble(result02, "UNIT_PRICE");
        data.ACT_UNIT_PRICE = ParserUtils.getDouble(result02, "ACT_UNIT_PRICE");
        data.PER_PACK_UNIT = ParserUtils.getDouble(result02, "PER_PACK_UNIT");
        data.SOURCE_REQUIRED = ParserUtils.getDouble(result02, "SOURCE_REQUIRED");
        data.SOURCE_NO = ParserUtils.getLong(result02, "SOURCE_NO");
        data.SOURCE_TYPE = ParserUtils.getString(result02, "SOURCE_TYPE");
         data.BILL_DTL_NO = ParserUtils.getLong(result02, "BILL_DTL_NO");
           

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
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_IN1089_GET_STOCK_QTY", param);
        data.STOCK_QTY = ParserUtils.getDouble(result, "P_STOCK_QTY");
        data.COLOR = ParserUtils.getString(result, "P_COLOR");
        
        
        return data;

    }

    @Override
    public Map procItemSrlRangeStock(InTrndtl data) {

        Map<String, Object> param = new HashMap();

        param.put("P_START_NO", data.START_NO);
        param.put("P_END_NO", data.END_NO);
        param.put("P_ITEMSRL_NO", data.ITEMSRL_NO);
        param.put("P_SL_NO", data.SL_NO);
        param.put("P_ISU_ITEMSRL_NO", data.ISU_ITEMSRL_NO);
        param.put("P_DML_TYPE", "I");
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN_COMM_ITEMSRL_RANGE_STOCK", param);

        return result;

    }

    @Override
    public Map procDataDelete(InTrndtl dtlTrn) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", dtlTrn.TRN_NO);
        param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param01.put("P_CURR_BU", dtlTrn.CURR_BU);
        param01.put("P_QTY", dtlTrn.QTY);
        param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param01.put("P_FLAG", dtlTrn.FLAG);//2
        param01.put("P_IR_FLAG", "I");
        
        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param01);

        return result;

    }
    
     @Override
    public Map procPostInsert(InTrndtl master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_SRL_FLAG", master.SRL_FLAG);
        param.put("P_BATCH_ISSUE_TYPE", master.BATCH_ISSUE_TYPE);
        param.put("P_ISU_QTY", master.ISU_QTY);
        param.put("P_TRND_NO", master.TRND_NO);
        
         param.put("G_COMPANY_NO", auth.getCompanyNo());
         param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1075_TRNDTL_POST_INSERT", param);
        return result;

    }
}
