/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1045Dao;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlCusttype;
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
public class SL1045DaoOrcl implements SL1045Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1045DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public void procPostCustType(SlCusttype master) {

        Map<String, Object> param = new HashMap();

        param.put("P_ACC_NAME", master.ACC_NAME);
        param.put("P_CUSTTYPE_NO", master.CUSTTYPE_NO);
        param.put("P_TYPE_NAME", master.TYPE_NAME);

        spRepo.callProcedure(null, "PS_SL1045_POST_CUSTTYPE", param);

    }
    
    
    
    @Override
    public void procPostUpdtType(SlCusttype master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_TYPE_NAME", master.TYPE_NAME);

        spRepo.callProcedure(null, "PS_SL1045_POST_UPD_CUSTTYPE", param);

    }
    @Override
    public void procPostInsert(SlCustomer master) {

        Map<String, Object> param = new HashMap();
        param.put("P_CUSTOMER_NAME", master.CUSTOMER_NAME);
        param.put("P_CUSTTYPE_NO", master.CUSTTYPE_NO);
        param.put("P_CREDIT_FLAG", master.CREDIT_FLAG);
        param.put("P_ADDR1", master.ADDR1);
        param.put("P_ADDR2", master.ADDR2);
        param.put("P_PHONE1", master.PHONE1);
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_ALERT", master.ALERT);
        
         param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure(null, "PS_SL1045_POST_INSERT", param);

    }

    @Override
    public void procPostupdate(SlCustomer master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_CUSTOMER_NAME", master.CUSTOMER_NAME);
        param.put("P_CUSTTYPE_NO", master.CUSTTYPE_NO);
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_CREDIT_FLAG", master.CREDIT_FLAG);
        param.put("P_ADDR1", master.ADDR1);
        param.put("P_ADDR2", master.ADDR2);
        param.put("P_PHONE1", master.PHONE1);
        param.put("P_ALERT", master.ALERT);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure(null, "PS_SL1045_CUST_UPDATE", param);

    }
}
