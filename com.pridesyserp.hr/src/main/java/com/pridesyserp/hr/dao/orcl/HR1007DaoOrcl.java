/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1007Dao;
import com.pridesyserp.hr.dto.HR1007Dto;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1007 loan /Advance 
 */
@Repository
public class HR1007DaoOrcl implements HR1007Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1007DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map createInstalment(HR1007Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_LOANADV_NO", data.LOANADV_NO);
        param.put("P_INSTALLMENT_NO", data.INSTALLMENT_NO);
        param.put("P_PAYMENT_METHOD", data.PAYMENT_METHOD);
        param.put("P_LOAN_AMT", data.LOAN_AMT);
        param.put("P_AMT", data.AMT);
        param.put("P_PAYABLE_AMOUNT", data.PAYABLE_AMOUNT);
        param.put("P_INTEREST_PER", data.INTEREST_PER);
        param.put("P_PAYMENT_FREQUENCE", data.PAYMENT_FREQUENCE);
        param.put("P_DEDUCT_DATE", data.DEDUCT_DATE);
        param.put("P_NO_OF_INSTALLMENT", data.NO_OF_INSTALLMENT);
        param.put("P_PAYMENT_INTERVAL", data.PAYMENT_INTERVAL);
        param.put("P_RE_ADJUST_INSTALLMENT", data.RE_ADJUST_INSTALLMENT);
        param.put("P_LOANADV_DATE", data.LOANADV_DATE);
        param.put("P_ACTUAL_LOAN", data.ACTUAL_LOAN);

        Map result = spRepo.callProcedure(null, "PS_HR1007_CREATE_INSTALLMENT", param);
        return result;

    }

    @Override
    public Map closeCalculation(HR1007Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_CLOSE", data.P_CLOSE);
        param.put("P_LOANADV_NO", data.LOANADV_NO);
        param.put("P_LOAN_COLLECTION_DATE", data.P_LOAN_COLLECTION_DATE);

        Map result = spRepo.callProcedure(null, "PG_HR1007_CLOSE_CALCULATION", param);
        return result;

    }
    
    
    @Override
    public Map closeCalculationPrl(HR1007Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_CLOSE", data.P_CLOSE);
        param.put("P_LOANADV_NO", data.LOANADV_NO);
        param.put("P_LOAN_COLLECTION_DATE", data.P_LOAN_COLLECTION_DATE);
        param.put("P_PRL_DATE", data.P_PRL_DATE);

        Map result = spRepo.callProcedure(null, "PG_HR1007_CLOSE_CALCULATION_PRL", param);
        return result;

    }
   
}
