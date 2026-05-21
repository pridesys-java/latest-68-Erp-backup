/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1301Dao;
import com.pridesyserp.in.dao.IN1302Dao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author ASIF AHMED (08-Mar-2022)
 */
@Repository
public class IN1301DaoOrcl implements IN1301Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    AuthService auth;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public IN1301DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    

    @Override
    public Map returnSlipTransaction(Map<String, Object> data) {
        
        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", Long.parseLong(data.get("TRN_NO").toString()));
//        param.put("P_ITEM_NO", Long.parseLong(data.get("ITEM_NO").toString()));
        param.put("P_BU_NO", Long.parseLong(data.get("BU_NO").toString()));
        param.put("P_TO_BU_NO", Long.parseLong(data.get("TO_BU_NO").toString()));
        param.put("P_COMPANY_NO", Long.parseLong(data.get("COMPANY_NO").toString()));
        param.put("P_CREATOR", Long.parseLong(data.get("CREATOR").toString()));
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1301_RETURN_SLIP_TRN", param);
        return result;

    }
}


