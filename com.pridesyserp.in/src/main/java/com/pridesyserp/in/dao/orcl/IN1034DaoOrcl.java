/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1034Dao;
import com.pridesyserp.in.dto.IN1034Dto;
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
public class IN1034DaoOrcl implements IN1034Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1034DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procItemTrack(IN1034Dto data) {

        Map<String, Object> param = new HashMap();

        param.put("P_BU_NO", data.BU_NO);
        param.put("P_COST_NO", data.COST_NO);
        param.put("P_SUBITEM_OF", data.SUBITEM_OF);
        param.put("P_ITEM_NO", data.ITEM_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        param.put("P_BATCH_NO", data.BATCH_NO);
        param.put("P_SERIAL_NO", data.SERIAL_NO);
        param.put("P_ROLE", data.ROLE);
        param.put("P_BATCH_QTY", data.BATCH_QTY);
        param.put("P_SOURCE_NO", data.SOURCE_NO);
        param.put("P_POST_FLAG", data.POST_FLAG);
        param.put("P_TRN_ID", data.TRN_ID);      
        param.put("P_TOKEN_NO", data.TOKEN_NO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1034_ITEM_TRACK", param);

        return result;

    }

    @Override
    public Map procBankDataDelete() {

        Map<String, Object> param = new HashMap();

        Map result = spRepo.callProcedure(null, "PS_IN1034_BLANK_DATA_DELETE", param);

        return result;

    }

    @Override
    public Map procBstockAdjustment() {

        Map<String, Object> param = new HashMap();

        Map result = spRepo.callProcedure(null, "PS_IN1034_STOCK_ADJUSTMENT", param);

        return result;

    }
    
    @Override
    public Map procBatch(IN1034Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_TOKEN_NO", data.TOKEN_NO);
        param.put("P_SL_NO", data.SL_NO);
        param.put("P_TRN_DATE", data.TRN_DATE);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1034_BATCH", param);

        return result;

    }
}
