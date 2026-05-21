/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1038Dao;
import com.pridesyserp.in.jpa.entity.InPurdocacceptance;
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
public class IN1038DaoOrcl implements IN1038Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1038DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public void procPreUpdate(InPurdocacceptance master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ACCEPTANCE_NO", master.ACCEPTANCE_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);
        param.put("P_WO_NO", master.WO_NO);
        param.put("P_CUR_NO", master.CUR_NO);
        param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
        param.put("P_ACCEPT_AMOUNT", master.ACCEPT_AMOUNT);
        param.put("P_ACCEPTANCE_DATE", master.ACCEPTANCE_DATE);
        param.put("P_COST_NO", master.COST_NO);       
        param.put("P_DESCR", master.DESCR);
         param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);      


        spRepo.callProcedure(null, "PS_IN1038_PRE_UPDATE", param);

    }

    @Override
    public void procPostUpdate(InPurdocacceptance master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BILL_NO", master.BILL_NO);
        param.put("P_ACCEPT_AMOUNT", master.ACCEPT_AMOUNT);
        param.put("P_ACCEPTANCE_DATE", master.ACCEPTANCE_DATE);

        spRepo.callProcedure(null, "PS_IN1038_POST_UPDATE", param);

    }
    
     @Override
    public Map savePostVoucher(InPurdocacceptance master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ACCEPTANCE_NO", master.ACCEPTANCE_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_POST", master.GL_POST);
        param.put("P_ACC_NAME", master.ACC_NAME);
        param.put("P_ACCEPTANCE_DATE", master.ACCEPTANCE_DATE);
        param.put("P_ACCEPT_AMOUNT", master.ACCEPT_AMOUNT);
        param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);

        Map result = spRepo.callProcedure(null, "PS_IN1038_POST_VOUCHER", param);
        return result;

    }
  

}
