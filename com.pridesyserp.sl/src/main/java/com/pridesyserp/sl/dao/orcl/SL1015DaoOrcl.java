/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1015Dao;
import com.pridesyserp.sl.jpa.entity.SlNegotiation;
import com.pridesyserp.sl.jpa.entity.SlRealization;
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
public class SL1015DaoOrcl implements SL1015Dao {

    private final NamedParameterJdbcTemplate db;
   @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;


    @Autowired
    public SL1015DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public void saveRealizePostInsert(SlRealization master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REALIZATION_DATE", master.REALIZATION_DATE);
        param.put("P_NEGOTIATION_NO", master.NEGOTIATION_NO);
        param.put("P_REALIZATION_NO", master.REALIZATION_NO);
        param.put("P_SALESCONTRACT_NO", master.SALESCONTRACT_NO);
        param.put("P_INVOICE_TYPE", master.INVOICE_TYPE);
        param.put("P_DR", master.DR);
        param.put("P_CR", master.CR);
        param.put("P_BANK_REF_NO", master.BANK_REF_NO);
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_REALIZATION_DESCR", master.REALIZATION_DESCR);
        param.put("P_ACC_NO", master.ACC_NO);
        param.put("P_CURRENCY_NO", master.CURRENCY_NO);
         param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
        spRepo.callProcedure(null, "PS_SL1015_REALIZ_POST_INSERT", param);

    }
    
     @Override
    public Map processDeleteSlNegotiation(SlNegotiation data) {

        Map<String, Object> param = new HashMap();
        param.put("P_NEGOTIATION_NO", data.NEGOTIATION_NO);
        param.put("P_NEGOTIATION_DATE", data.NEGOTIATION_DATE);
        param.put("P_REAL_VNO", data.REAL_VNO);
        param.put("P_MODULE", data.MODULE);
        param.put("P_SALESCONTRACT_NO", data.SALESCONTRACT_NO);
        param.put("P_REALIZATION_DATE", data.REALIZATION_DATE);
        param.put("P_BANK_REF_NO", data.BANK_REF_NO);

         param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
        Map result = spRepo.callProcedure(null, "PS_SL1015_DELETE_NEGOTIATION", param);
        return result;

    }
//00
    @Override
    public Map savePostVoucher(SlNegotiation master) {

        Map<String, Object> param = new HashMap();
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);
        param.put("P_VOUCHER_OPTION", master.VOUCHER_OPTION);
        param.put("P_NEGOTIATION_NO", master.NEGOTIATION_NO);
        param.put("P_REAL_VNO", master.REAL_VNO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1015_POST_VOUCHER", param);
        return result;

    }
    
     @Override
    public Map procGetNegoDescr(SlNegotiation master) {

        Map<String, Object> param = new HashMap();
        param.put("P_CUST_NO", master.CUST_NO);
        param.put("P_BANK_NO", master.BANK_NO);   
        
        Map result = spRepo.callProcedure(null, "PG_AC1127_NEGOTIATION_DESCR", param);
        return result;

    }
}