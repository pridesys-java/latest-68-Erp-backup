/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1018Dao;
import com.pridesyserp.hr.dto.HR1018Dto;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1018_PAY_SALARY
 */
@Repository
public class HR1018DaoOrcl implements HR1018Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1018DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    @Transactional
    public void saveSalary(HR1018Dto salaryData) {

        DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
        String todayStr = dateFormat.format(Calendar.getInstance().getTime());
        List<HR1018Dto> result = new ArrayList<>();
        Map<String, Object> param = new HashMap();
        param.put("P_CHEQUE_AMT", salaryData.CHEQUE_AMT);
        param.put("P_CASH_AMT", salaryData.CASH_AMT);
        param.put("P_SALARY_NO", salaryData.SALARY_NO);
        param.put("P_CHK_PAID", salaryData.CHK_PAID);
        param.put("P_ST_DATE", salaryData.ST_DATE);
        param.put("P_END_DATE", salaryData.END_DATE);
        param.put("P_SS_MODIFIER", auth.getUserNo());
        param.put("P_SS_MODIFIED_ON", todayStr);// new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date()));
        param.put("P_EMP_NO", salaryData.EMP_NO);     
        param.put("DESCR", salaryData.DESCR);
        param.put("PS_NODE_ID", salaryData.PS_NODE_ID);
        param.put("EMP_NAME_ID", salaryData.EMP_NAME_ID);
        param.put("JOBTITLE", salaryData.JOBTITLE);
        param.put("SALEND_DATE", salaryData.SALEND_DATE);
        param.put("SALSTART_DATE", salaryData.SALSTART_DATE);
        param.put("TRAN_DATE", salaryData.TRAN_DATE);

        param.put("P_PAID_DATE", salaryData.PAID_DATE);
        param.put("P_SALARY_NO", salaryData.SALARY_NO);

        if (salaryData.SQL_STATE == 3) {

            spRepo.callProcedure("PS_HR1018_SALARY_DELETE", param);

        } else {
            spRepo.callProcedure("PS_HR1018_SALARY_UPDATE", param);
            result.add(salaryData);

        }

    }
}
