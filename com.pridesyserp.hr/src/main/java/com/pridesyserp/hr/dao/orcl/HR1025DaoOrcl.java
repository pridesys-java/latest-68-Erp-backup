/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1025Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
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
public class HR1025DaoOrcl implements HR1025Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1025DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

  @Override
    public Map procPreQuery(HrAttendance master) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", master.EMP_NO);
        param.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
        param.put("P_BU_NO", master.BU_NO);
        param.put("P_LINE_NO", master.LINE_NO);
        param.put("P_FLOOR_NO", master.FLOOR_NO);
        param.put("P_JOBLOCATION_NO", master.JOBLOCATION_NO);
        param.put("P_HR_TYPE_NO", master.HR_TYPE_NO);
        param.put("P_JOB_TYPE_NO", master.JOBTYPE_NO);
        param.put("P_EMP_TYPE", master.EMP_TYPE);
        param.put("P_EMP_NAME", master.EMP_NAME);
        param.put("P_SHIFT_NO", master.SHIFT_NO);
        param.put("P_COMPANY_NO", master.COMPANY_NO);

        param.put("P_SUBORDINATE", master.SUBORDINATE);
        param.put("P_START_DATE", master.START_DT);
        param.put("P_END_DATE", master.END_DATE);

        param.put("P_ACTIVE_STAT", master.ACTIVE_STAT);
        param.put("P_DAY_FILTER_TYPE", master.DAY_FILTER_TYPE);
        param.put("P_GRANTSEARCHPRIV", master.GRANTSEARCHPRIV );
 
        

      Map result =  spRepo.callProcedure(null, "PG_HR1025_PRE_QUERY_EMP_ATTN", param);

        return result;
    }
}

    
