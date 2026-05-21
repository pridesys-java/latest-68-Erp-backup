/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1823Dao;
import com.pridesyserp.gr.jpa.entity.GrInvoice;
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
public class GR1823DaoOrcl implements GR1823Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public GR1823DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map savePostVoucher(GrInvoice master) {

        Map<String, Object> param = new HashMap();
        param.put("P_INVOICE_NO", master.INVOICE_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_POST_FLAG", master.POST_FLAG);
        param.put("P_GL_CHECK", master.GL_CHECK);
        param.put("P_V_NO", master.V_NO);
        param.put("P_CONTRACT_NO", master.CONTRACT_NO);
        param.put("P_EXFECTORY_DATE", master.EXFECTORY_DATE);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1823_POST_VOUCHER", param);
        return result;

    }

    @Override
    public Map getAitSalesInvValue(GrInvoice master) {

        Map<String, Object> param = new HashMap();
        param.put("P_NET_INVOICE_VALUE", master.INVOICE_VALUE);
        param.put("P_INVOICE_DATE", master.INVOICE_DATE);

        Map result = spRepo.callProcedure(null, "PG_GR1823_AIT_SALES_INV_VALUE", param);
        return result;

    }
    
    
   

    
}
