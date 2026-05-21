/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1077Dao;
import com.pridesyserp.sl.dto.SL1014Dto;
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
public class SL1077DaoOrcl implements SL1077Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1077DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
     @Override
    public Map prcChkBoxChanged(SL1014Dto master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_CHECK_FLAG", master.CHECK_FLAG);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1077_CHECK", param);
        return result;

    }
}
