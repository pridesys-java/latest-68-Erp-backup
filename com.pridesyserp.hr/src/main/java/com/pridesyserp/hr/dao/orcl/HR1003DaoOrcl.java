/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1003Dao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1003 Rules Setup 
 */
@Repository
public class HR1003DaoOrcl implements HR1003Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1003DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map processRuleSetup(String tableName, String jobTitleListNo, Long jobTitleNo) {

        Map<String, Object> param = new HashMap();
        param.put("P_TABLE_NAME", tableName);
        param.put("P_JOBTITLE_LIST_NO", jobTitleListNo);
        param.put("P_JOBTITLE_NO", jobTitleNo);
        //     param.put("P_OUT_REF", null);
        param.put("P_OUT_STATUS", null);
        param.put("P_OUT_MSG", null);

        Map result = spRepo.callProcedure(null, "PS_HR1003_APPLY_RULES", param);

        return result;
    }

   
}
