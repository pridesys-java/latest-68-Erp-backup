/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1160Dao;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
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
public class IN1160DaoOrcl implements IN1160Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1160DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procPostInsertWoDtl(InWorkorderdtl master) {

        Map<String, Object> param = new HashMap();
        param.put("P_WO_NO", master.WO_NO);
        param.put("P_WODTL_NO", master.WODTL_NO);
        param.put("P_ORDER_QTY", master.ORDER_QTY);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_PREQDTL_NO", master.PREQDTL_NO);
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_DESCRIPTION", master.DESCRIPTION);
        param.put("P_WO_REFERENCE", master.WO_REFERENCE);

        Map result = spRepo.callProcedure(null, "PS_IN1160_POST_INSERT_WODTL", param);
        return result;

    }
    
     @Override
    public Map procPostUpdateWoDtl(InWorkorderdtl master) {

        Map<String, Object> param = new HashMap();
        param.put("P_WO_NO", master.WO_NO);
        param.put("P_WODTL_NO", master.WODTL_NO);
        param.put("P_ORDER_QTY", master.ORDER_QTY);
        param.put("P_CTRL_ORDER_QTY", master.CTRL_ORDER_QTY);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_PREQDTL_NO", master.PREQDTL_NO); 
        param.put("P_WO_REFERENCE", master.WO_REFERENCE);

        Map result = spRepo.callProcedure(null, "PS_IN1160_POST_UPDATE_WODTL", param);
        return result;

    }

}
