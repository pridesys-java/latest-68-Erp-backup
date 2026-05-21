/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1139Dao;
import com.pridesyserp.hr.dto.HR1139Dto;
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
public class HR1139DaoOrcl implements HR1139Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
     @Autowired
    AuthService auth;

    @Autowired
    public HR1139DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public String incrementDelete(Long incrementNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM  HR_INCREMENT  WHERE INCREMENT_NO=:INCREMENT_NO");
        parms.put("INCREMENT_NO", incrementNo);
        db.update(sql.toString(), parms);

        return null;
        //return true;
    }

    @Override
    public Map processPreDelete(HR1139Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_NEW_BASIC", data.NEW_BASIC);
        param.put("P_OLD_GROSS", data.OLD_GROSS);
        param.put("P_INCREMENT_NO", data.INCREMENT_NO);
        param.put("P_MSG", data.MSG);

        Map result = spRepo.callProcedure(null, "PS_HR1139_PRE_DELETE", param);
        return result;

    }

    @Override
    public Map processPostDelete(HR1139Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        Map result = spRepo.callProcedure(null, "PS_HR1139_POST_DELETE", param);
        return result;

    }

      @Override
     public HR1139Dto processApplyDeffIncrement(HR1139Dto data) {      

            Map<String, Object> param = new HashMap();
            param.put("P_SCALE_NO", data.SCALE_NO);
            param.put("P_INC_PER", data.INC_PER);
            param.put("P_INC_RATE", data.INC_RATE);
            param.put("P_AMT", data.AMT);
            param.put("P_INC_AMT ", data.INC_AMT);
            param.put("P_NEW_BASIC", data.NEW_BASIC);
            param.put("P_NEW_GROSS", data.NEW_GROSS);
            param.put("P_CURRENT_BASIC", data.CURRENT_BASIC);
            param.put("P_STEP_NO", data.STEP_NO);
            param.put("P_TYPE", data.TYPE);
            param.put("P_OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);

            param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("P_NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_PER_ON", data.PER_ON);

            param.put("P_MAX_AMT", data.MAX_AMT);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_JOIN_DATE", data.JOIN_DATE);
            param.put("P_APPROVE_BY", data.APPROVE_BY);

            param.put("P_ELEMENT_NAME", data.ELEMENT_NAME);
            param.put("P_INCREMENT_ELEMENT1", data.INCREMENT_ELEMENT1);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            spRepo.callProcedure(null, "PS_HR1139_APPLY_DEF_INCREMENT", param);

      

        return data;

    }


}
