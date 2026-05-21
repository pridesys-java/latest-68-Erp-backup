/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1076Dao;
import com.pridesyserp.sl.jpa.entity.SlBillcollection;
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
public class SL1076DaoOrcl implements SL1076Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1076DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
     @Override
    public Map savePostVoucher(SlBillcollection master) {

        Map<String, Object> param = new HashMap();
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);
        param.put("P_VOUCHER_OPTION", master.VOUCHER_OPTION);
        param.put("P_COLL_NO", master.COLL_NO);
        param.put("P_V_NO", master.V_NO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1076_POST_VOUCHER", param);
        
         result.put("GL_CHECK", master.GL_CHECK);
        return result;

    }
}
