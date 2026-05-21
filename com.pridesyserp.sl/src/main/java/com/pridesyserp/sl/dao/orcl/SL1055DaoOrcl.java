/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1055Dao;
import com.pridesyserp.sl.jpa.entity.SlOrder;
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
public class SL1055DaoOrcl implements SL1055Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1055DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map getCutHistory(SlOrder master) {

        Map<String, Object> param = new HashMap();
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_FROM_DATE", master.FROM_DATE);
        param.put("P_TO_DATE", master.TO_DATE);
        param.put("P_CANCEL_PI", master.CANCEL_PI);
        param.put("P_APPROVE", master.APPROVE);
        param.put("P_CHK_BAL", master.CHK_BAL);
        param.put("P_CHK_ADV", master.CHK_ADV);
        param.put("P_PI_NO", master.PI_NO);
        
         param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_SL1055_CUST_HISTORY", param);
        return result;

    }

    @Override
    public Map procGetPrice(SlOrder master) {

        Map<String, Object> param = new HashMap();
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_ITEM_NO", master.ITEM_NO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1001_GETPRICE", param);
        return result;

    }
}
