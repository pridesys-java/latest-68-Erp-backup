/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1054Dao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 *HR_1054 Requisition
 */
@Repository
public class HR1054DaoOrcl implements HR1054Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1054DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map proceDelete(Long reqNo) {       

        Map<String, Object> param01 = new HashMap();
        param01.put("P_REQ_NO", reqNo);
        param01.put("P_OUT_REF", null);
        param01.put("P_OUT_STATUS", null);
        param01.put("P_OUT_MSG", null);

        Map result01 = spRepo.callProcedure(null, "PS_HR1054_DELETE_REQ", param01);
       
        return result01;
    }

}
