/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1225Dao;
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
public class IN1225DaoOrcl implements IN1225Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1225DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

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

        Map result = spRepo.callProcedure(null, "PG_INCOMM_DATA_DELETE", param01);

        return result;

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

    public InTrndtl procGetStockQty(InTrndtl master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_PP_FLAG", master.PP_FLAG);
        param01.put("P_SRL_FLAG", master.SRL_FLAG);
        param01.put("P_ITEM_NO", master.ITEM_NO);
        param01.put("P_CURR_BU", master.CURR_BU);
        param01.put("P_COST_NO", master.COST_NO);
        param01.put("P_BATCH", master.BATCH);
        param01.put("P_BATCH", master.BATCH);
        param01.put("P_TRN_DATE", master.TRN_DATE);
        param01.put("P_TRN_NO", master.TRN_NO);
        param01.put("P_SOURCE_NO", master.SOURCE_NO);
        param01.put("P_SOURCE_REQUIRED", master.SOURCE_REQUIRED);

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param01);
        master.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
        master.STOCK_LIMIT_COLOR  = ParserUtils.getString(result, "P_COLOR");

        return master;
    }
    
    
     @Override
    public Map procTranser(InTrndtl data) {

        Map<String, Object> param = new HashMap();

        param.put("P_TRN_NO", data.TRN_NO);
        param.put("P_CURR_BU", data.CURR_BU);       

        Map result = spRepo.callProcedure(null, "PS_IN1225_TRANSFER", param);

        return result;

    }

}
