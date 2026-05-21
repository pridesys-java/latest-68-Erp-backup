/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1005Dao;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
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
public class SL1005DaoOrcl implements SL1005Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1005DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
   public Map savePost(SlInvoice master) {

        Map<String, Object> param = new HashMap();
        param.put("P_SC_NO", master.SC_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_AC_POST_FLAG", master.AC_POST_FLAG);
        param.put("P_POST_FLAG", master.POST_FLAG);
        param.put("P_PAY_TYPE", master.PAY_TYPE);
        param.put("P_SETTLEMENT_TYPE", master.SETTLEMENT_TYPE);
        param.put("P_VOUCHER_OPTION", master.VOUCHER_OPTION);
        param.put("P_SI_NO", master.SI_NO);
        param.put("P_INV_CUSTOMER_NO", master.INV_CUSTOMER_NO);
        param.put("P_PI_NO", master.PI_NO);

        param.put("P_PI_CUSTOMER_NO", master.PI_CUSTOMER_NO);
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_INTEREST_AMT", master.INTEREST_AMT);
        param.put("P_DISC_AMT", master.DISC_AMT);
        param.put("P_V_NO", master.V_NO);
        param.put("P_VID", master.VID);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1005_POST_VOUCHER", param);
        return result;

    }

}
