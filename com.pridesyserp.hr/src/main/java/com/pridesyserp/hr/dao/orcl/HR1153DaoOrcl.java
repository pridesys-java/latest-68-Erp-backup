/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1153Dao;
import com.pridesyserp.hr.jpa.entity.HrAttnReq;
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
public class HR1153DaoOrcl implements HR1153Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1153DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map processPopulateAttnReq(HrAttnReq data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_ATTN_START_DATE", data.ATTN_START_DATE);
        param.put("P_ATTN_END_DATE", data.ATTN_END_DATE);
        param.put("P_HW_DAY", data.HW_DAY);
        Map result = spRepo.callProcedure(null, "PG_HR1153_POPULATE_ATTN_REQ", param);
        return result;

    }
}
