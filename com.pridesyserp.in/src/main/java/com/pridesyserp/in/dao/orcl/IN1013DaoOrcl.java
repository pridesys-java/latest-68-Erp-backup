/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1013Dao;
import com.pridesyserp.in.jpa.entity.InSupplier;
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
public class IN1013DaoOrcl implements IN1013Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1013DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map procPostineSupplier(InSupplier data) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_SUPPLIER_NO", data.SUPPLIER_NO);
        param01.put("P_SUPPLIER", data.SUPPLIER);
        param01.put("P_ADDR1", data.ADDR1);
        param01.put("P_ADDR2", data.ADDR2);
        param01.put("P_PHONE1", data.PHONE1);
        param01.put("P_V_ALT", data.V_ALT);
        param01.put("P_S_TYPE_NO", data.SUPPLIER_NO);
        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1013_POSTINS_SUPPLIER", param01);

        return result;

    }
    
    //after update
     @Override
    public Map procPostupd(InSupplier data) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_SUPPLIER", data.SUPPLIER);
        param01.put("P_ACC_NO", data.ACC_NO);
        param01.put("G_COMPANY_NO", auth.getCompanyNo());
        param01.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1013_POSTUPD_SUPPLIER", param01);

        return result;

    }
    
    @Override
    public Map procPosDelete(Long accNo) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_ACC_NO", accNo);
        Map result = spRepo.callProcedure(null, "PS_IN1013_POSTDEL_SUPPLIER", param01);

        return result;

    }

}