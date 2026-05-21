/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1286Dao;
import com.pridesyserp.hr.dto.HR1286Dto;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1286DaoOrcl implements HR1286Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1286DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map createBillPayment(HR1286Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PAYMENT_SUBMIT_FLAG", data.PAYMENT_SUBMIT_FLAG);
        param.put("P_APP_STATUS", data.P_APP_STATUS);
        param.put("P_MEMO_NO", data.PAYMENT_MEMO_NO);
        param.put("P_MEMO_DATE", data.PAYMENT_MEMO_DATE);
        param.put("P_PAYMENT_FLAG", data.PAYMENT_FLAG);
        param.put("P_PAYMENT_BY", data.PAYMENT_BY);
        param.put("P_PAYMENT_BY_DATE", data.PAYMENT_BY_DATE);
        param.put("P_PENSION_TRAN_NO", data.PENSION_TRAN_NO);


        Map result = spRepo.callProcedure(null, "PS_HR1286_BILL_PAYMENT", param);
        return result;

    };
    
    
    
}
