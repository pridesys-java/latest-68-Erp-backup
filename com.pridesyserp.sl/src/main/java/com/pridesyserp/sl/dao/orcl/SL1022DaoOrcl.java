/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1022Dao;
import com.pridesyserp.sl.jpa.entity.SlReturn;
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
public class SL1022DaoOrcl implements SL1022Dao {

    private final NamedParameterJdbcTemplate db;
   @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth; 

    @Autowired
    public SL1022DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
 @Override
    public Map savePostVoucher(SlReturn master) {

        Map<String, Object> param = new HashMap();
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_SO_NO", master.SO_NO);
        param.put("P_BASE_VAL_SUM", master.BASE_VAL_SUM);
        param.put("P_SI_NO", master.SI_NO);
        param.put("P_DESCR", master.DESCR);
        param.put("P_TRN_ID", master.TRN_ID);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_CUR_NO", master.CUR_NO);
        param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_GL_POSTDT", master.GL_POSTDT);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1022_RETURN_POST_VOUCHER", param);
        return result;

    }

}
