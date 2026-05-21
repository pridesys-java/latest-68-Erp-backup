/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1122Dao;
import com.pridesyserp.hr.dto.HR1122Dto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1122DaoOrcl implements HR1122Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1122DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

   

    @Override
    @Transactional
    public Map processManual(HrLeavetran data) {
        Map result;
        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_LEAVE_NO", data.LEAVE_NO);
        param.put("P_LEAVE_STDATE", data.LEAVE_STDATE);
        param.put("P_LEAVE_ENDDATE", data.LEAVE_ENDDATE);
        Map result01 = spRepo.callFunctionMap("FG_HR_COMM_LEAVE_CHECK", param);

        Long leaveChk = ParserUtils.getLong(result01, "LEAVE_CHECK");
        if (leaveChk > 0) {
            data.OUT_MSG = "Not Valid User";
            this.updateLeaveEmp(data.EMP_NO, data.START_DATE);
            return result01;

        } else {
            Map<String, Object> pram_01 = new HashMap();
            pram_01.put("P_LEAVE_NO", data.LEAVE_NO);
            pram_01.put("P_EMP_NO", data.EMP_NO);
            pram_01.put("P_APP_DATE", data.APP_DATE);
            pram_01.put("P_START_DATE", data.START_DATE);
            pram_01.put("P_END_DATE", data.END_DATE);
            pram_01.put("P_LEAVE_HOUR", data.LEAVE_HOUR);
            pram_01.put("P_LEAVE_REASON", data.LEAVE_REASON);
            pram_01.put("P_APP_TO_NO", data.APP_TO_NO);
            pram_01.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            pram_01.put("P_PERIOD_NO", data.PERIOD_NO);
            result = spRepo.callProcedure(null, "PS_HR1122_MANUAL_PROCESS", pram_01);
        }

        return result;

    }

       @Override
    public String updateLeaveEmp(Long empNo, Date stdate) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        sql = new StringBuilder();
        sql.append(" UPDATE HR_MASS_LEAVE_EMP  SET LEAVETRAN_NO = null"
                + "WHERE EMP_NO = :EMP_NO \n"
                + "         AND CAL_DT = :START_DATE");
        parms.put("EMP_NO", empNo);
        parms.put("START_DATE", stdate);

        return null;
        //return true;
    }
    
    @Override
    public Map processPeriodBalance(HR1122Dto data) {

        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_LEAVE_NO", data.LEAVE_NO);
        pram_01.put("P_EMP_NO", data.EMP_NO);

        pram_01.put("P_START_PERIOD_DATE", data.START_PERIOD_DATE);
        pram_01.put("P_END_PERIOD_DATE", data.END_PERIOD_DATE);

        Map result = spRepo.callProcedure(null, "PS_HR1122_PERIOD_BALANCE", pram_01);
        return result;
    }
    
    
    @Override
    @Transactional
    public Map processMassEntry(HrLeavetran data) {

        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_LEAVE_NO", data.LEAVE_NO);
        pram_01.put("P_EMP_NO", data.EMP_NO);
        pram_01.put("P_APP_DATE", data.APP_DATE);
        pram_01.put("P_START_DATE", data.START_DATE);
        pram_01.put("P_END_DATE", data.END_DATE);
        pram_01.put("P_LEAVE_HOUR", data.LEAVE_HOUR);
        pram_01.put("P_LEAVE_REASON", data.LEAVE_REASON);
        pram_01.put("P_APP_TO_NO", data.APP_TO_NO);
        pram_01.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
        pram_01.put("P_PERIOD_NO", data.PERIOD_NO);       
         Map result = spRepo.callProcedure(null, "PS_HR1122_LEAVE_MASS_ENTRY", pram_01);
       

        return result;

    }


}

