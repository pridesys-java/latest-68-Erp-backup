/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1196Dao;
import com.pridesyserp.in.jpa.entity.InBillPayment;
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
public class IN1196DaoOrcl implements IN1196Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1196DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
     @Override
    public Map savePostVoucher(InBillPayment master) {

        Map<String, Object> param = new HashMap();
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);
        param.put("P_VOUCHER_OPTION", master.VOUCHER_OPTION);
        param.put("P_BILL_PAYNO", master.BILL_PAYNO);
        param.put("P_V_NO", master.V_NO);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_IN1196_POST_VOUCHER", param);
        return result;

    }
    
}