/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1162Dao;
import com.pridesyserp.hr.jpa.entity.HrSpealldedGroup;
import com.pridesyserp.hr.jpa.entity.HrSpealldeddtl;
import com.pridesyserp.hr.jpa.entity.HrSpealldeddtlGroup;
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
public class HR1162DaoOrcl implements HR1162Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1162DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map processGetCopy(HrSpealldeddtlGroup data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_LIST_NO", data.EMP_LIST_NO);
        param.put("P_APPROVED_BY", data.APPROVED_BY);
        param.put("P_APPROVED_BY_NAME", data.APPROVED_BY_NAME);
        param.put("P_SPALLDED_PER", data.SPALLDED_PER);
        param.put("P_PERON", data.PERON);
        param.put("P_MAX_AMT", data.MAX_AMT);
        param.put("P_AMT", data.AMT);
        param.put("P_GROUP_FLAG", data.GROUP_FLAG);
        param.put("P_EFFECTIVE_DATE", data.EFFECTIVE_DATE);
        param.put("P_DAY", data.DAY);
        param.put("P_HOUR", data.HOUR);
        param.put("P_DAYON", data.DAYON);
        param.put("P_ELEMENT_LIST", data.ELEMENT_LIST);
        param.put("P_EARNING_TYPE", data.EARNING_TYPE);  
        param.put("P_ALLDED_DATE", data.ALLDED_DATE);
        param.put("P_JOBRULE_APPLY", data.JOBRULE_APPLY);
        param.put("P_REMARKS", data.REMARKS);
        param.put("P_ROUND_DIV", data.ROUND_DIV);
        param.put("P_ROUND_D", data.ROUND_D);
        param.put("P_ROUND_U", data.ROUND_U);

        Map result = spRepo.callProcedure(null, "PG_HR1162_COPY_ONE", param);
        return result;

    }

    
    
    
    
     @Override
    public Map processDelete(Long spalledGroupNo) {
        Map<String, Object> param = new HashMap();
        param.put("P_SPALLDED_GROUP_NO", spalledGroupNo);
        Map result = spRepo.callProcedure(null, "PS_HR1162_ALL_DELETE", param);
        return result;

    }
}
