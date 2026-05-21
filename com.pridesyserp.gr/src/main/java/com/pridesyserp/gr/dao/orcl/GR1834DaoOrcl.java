/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1834Dao;
import com.pridesyserp.gr.jpa.entity.GrSuppdoc;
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
public class GR1834DaoOrcl implements GR1834Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public GR1834DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Override
    public Map savePostVoucher(GrSuppdoc master) {

        Map<String, Object> param = new HashMap();
        param.put("P_SUPPINVOICE_NO", master.SUPPINVOICE_NO);
        param.put("P_SUPPDOC_NO", master.SUPPDOC_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_POSTING", master.GL_POSTING);
        param.put("P_V_NO", master.V_NO);
        param.put("P_ACC_NAME", master.ACC_NAME);
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_ACCEPTANCE_VALUE", master.ACCEPTANCE_VALUE);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1834_POST_VOUCHER", param);
        return result;

    }

    @Override
    public Map procPSuppDocStatus(GrSuppdoc master) {

        Map<String, Object> param = new HashMap();

        param.put("P_SUPPDOC_NO", master.SUPPDOC_NO);
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_TASK_NO", master.TASK_NO);
        param.put("P_REMARKS", master.REMARKS);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1834_SUPPDOC_STATUS", param);
        return result;

    }
}