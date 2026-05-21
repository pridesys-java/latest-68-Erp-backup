/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1138Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1138DaoOrcl implements HR1138Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    AuthService auth;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public HR1138DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

   

    @Override
    public Map processAttn(HrAttendance master) {

        Map<String, Object> pram = new LinkedHashMap();
        pram.put("P_EMP_NO", master.EMP_NO);
        pram.put("P_ST_DATE", master.START_DATE);
        pram.put("P_END_DATE", master.END_DATE);
        pram.put("P_BU_NO", master.BU_NO);
        pram.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
        pram.put("P_LINE_NO", master.LINE_NO);
        pram.put("P_HR_TYPE", master.HR_TYPE);
        pram.put("P_JOB_TYPE_NO", master.JOB_TYPE_NO);
        pram.put("P_JOBLOC_NO", master.JOBLOC_NO);
        pram.put("P_REMOVE_MISSING", master.REMOVE_MISSING);
        Map result = spRepo.callProcedure(null, "PS_HR1138_ATTN_PROCESS", pram);
        return result;
    }
    
    
     @Override
    public Map processGenOutTime(HrAttendance master) {

        Map<String, Object> pram = new LinkedHashMap();
        pram.put("P_EMP_NO", master.EMP_NO);
        pram.put("P_ST_DATE", master.START_DATE);
        pram.put("P_END_DATE", master.END_DATE);
        pram.put("P_BU_NO", master.BU_NO);
        pram.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
        pram.put("P_LINE_NO", master.LINE_NO);
        pram.put("P_HR_TYPE", master.HR_TYPE);

        Map result = spRepo.callProcedure(null, "PS_HR1138_ATTN_PROCESS_GEN_OUT", pram);
        return result;
    }
}
