/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1069Dao;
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
public class SL1069DaoOrcl implements SL1069Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1069DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public void procPostCustype(SlCusttype master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ACC_NAME", master.ACC_NAME);
        param.put("P_CUSTTYPE_NO", master.CUSTTYPE_NO);
        param.put("P_TYPE_NAME", master.TYPE_NAME);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure(null, "PS_SL1069_POST_CUSTTYPE", param);

    }

    @Override

    public void procPostUpdCustype(SlCusttype master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_TYPE_NAME", master.TYPE_NAME);
        
          param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure(null, "PS_SL1069_POST_UPD_CUSTTYPE", param);

    }
}
