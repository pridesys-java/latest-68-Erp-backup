/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1208Dao;
import com.pridesyserp.hr.jpa.entity.HrEmp1208;
import com.pridesyserp.hr.jpa.entity.HrSpAward;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class HR1208DaoOrcl implements HR1208Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1208DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> generatedSpecialAward(List<HrEmp1208> dataList) {

        List<Map<String, Object>> list = new ArrayList<>();

        for (HrEmp1208 data : dataList) {
            Map<String, Object> map = new HashMap<>();

            map.put("P_PERIOD_NO", data.PERIOD_NO);
            map.put("P_EMP_NO", data.EMP_NO);
            map.put("P_SP_AWARD_SETUP_NO", data.SP_AWARD_SETUP_NO);
            map.put("P_REMARKS", data.REMARKS);
            map.put("P_COMPANY_NO", data.COMPANY_NO);

            Map<String, Object> result = spRepo.callProcedure(null, "PS_HR1208_GENERATE", map);
            list.add(result);
        }

        return list;
    }

    @Override
    public List<Map<String, Object>> deleteSpecialAward(List<HrSpAward> dataList) {

        List<Map<String, Object>> list = new ArrayList<>();

        for (HrSpAward data : dataList) {
            Map<String, Object> map = new HashMap<>();

            map.put("P_PERIOD_NO", data.PERIOD_NO);
            map.put("P_EMP_NO", data.EMP_NO);
            map.put("P_SP_AWARD_SETUP_NO", data.SP_AWARD_SETUP_NO);
            map.put("P_COMPANY_NO", data.COMPANY_NO);

            Map<String, Object> result = spRepo.callProcedure(null, "PS_HR1208_DELETE", map);
            list.add(result);
        }

        return list;
    }

    @Override
    public List<Map<String, Object>> updateSpecialAward(List<HrSpAward> dataList) {

        List<Map<String, Object>> list = new ArrayList<>();

        for (HrSpAward data : dataList) {
            Map<String, Object> map = new HashMap<>();

            map.put("P_SP_AWARD_NO", data.SP_AWARD_NO);
            map.put("P_AWARD_AMT_CHANGE", data.AWARD_AMT_CHANGE);
            map.put("P_AWARD_AMT", data.AWARD_AMT);

            Map<String, Object> master = spRepo.callProcedure(null, "PS_HR1208_SP_AWARD_AMT_UPDATE", map);
            list.add(master);
        }

        return list;
    }

}
