/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1842Dao;
import com.pridesyserp.gr.jpa.entity.GrPi;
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
public class GR1842DaoOrcl implements GR1842Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public GR1842DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
@Override
    public Map saveAproveStatusSave(GrPi master) {

        Map<String, Object> param = new HashMap();
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_PI_NO", master.PI_NO);
        param.put("P_TASK", master.TASK);
        param.put("P_REMARKS", master.REMARKS);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1842_APROVE_STATUS_SAVE", param);
        return result;

    }

    @Override
    public Map savePostVoucher(GrPi master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", master.PI_NO);
        param.put("P_GL_POSTING", master.GL_POSTING);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_NARRATION", master.NARRATION);
        param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
        param.put("P_AUDITED_VALUE", master.AUDITED_VALUE);
        param.put("P_V_NO", master.V_NO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1842_POST_VOUCHER", param);
        return result;

    }
    
    @Override
    public Map prcSetContext(GrPi master) {

        Map<String, Object> param = new HashMap();
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_SUBMENU_ID", "GR_1842");
        param.put("P_APP_PROCESSTYPE_NO", master.APP_PROCESSTYPE_NO);
        param.put("P_PI_NO", master.PI_NO);    
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1842_SET_CONTEXT", param);
        return result;

    }

   
}
