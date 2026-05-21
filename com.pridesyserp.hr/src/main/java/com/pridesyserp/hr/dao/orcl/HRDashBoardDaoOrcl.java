/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HRDashBoardDao;
import com.pridesyserp.hr.dto.HRDashBoard;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class HRDashBoardDaoOrcl implements HRDashBoardDao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public HRDashBoardDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List funcGetTotalEmp(HRDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_COMPANY_NO", data.COMPANY_NO);
        pram01.put("P_ST_DATE", data.ST_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        return spRepo.callFunctionForList("K_HR_DASHBOARD", "FG_ATTN_STATUS", pram01);
    }

    @Override
    public List funcGetAbsent(HRDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_COMPANY_NO", data.COMPANY_NO);
        pram01.put("P_ST_DATE", data.ST_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        return spRepo.callFunctionForList("K_HR_DASHBOARD", "FG_ABSENTEEISM", pram01);
    }

    @Override
    public List funcGetProfessionalIncrement(HRDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_COMPANY_NO", data.COMPANY_NO);
        pram01.put("P_ST_DATE", data.ST_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        return spRepo.callFunctionForList("K_HR_DASHBOARD", "FG_INCREMENT_STAT", pram01);
    }

    @Override
    public List funcGetWeeklyOTHour(HRDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_COMPANY_NO", data.COMPANY_NO);
        pram01.put("P_ST_DATE", data.ST_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        return spRepo.callFunctionForList("K_HR_DASHBOARD", "FG_OT_STAT", pram01);
    }

    @Override
    public List funcGetManPowerStrength(HRDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_COMPANY_NO", data.COMPANY_NO);
        pram01.put("P_ST_DATE", data.ST_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        return spRepo.callFunctionForList("K_HR_DASHBOARD", "FG_MANPOWER_STRENGHT", pram01);
    }
}
