/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1032Dao;
import com.pridesyserp.sl.jpa.entity.SlCollection;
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
public class SL1032DaoOrcl implements SL1032Dao {

    private final NamedParameterJdbcTemplate db;
   @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth; 

    @Autowired
    public SL1032DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public void procCollectionUpdate(SlCollection master) {

        Map<String, Object> param = new HashMap();
        param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
        param.put("P_SC_NO", master.SC_NO);
        param.put("P_SC_ID", master.SC_ID);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_BU_NO", master.BU_NO);
        param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
        param.put("P_CUR_NO", master.CUR_NO);
        param.put("P_DESCR", master.DESCR);
        param.put("P_AMOUNT", master.AMOUNT);
        param.put("P_COLLECTION_DATE", master.COLLECTION_DATE);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
         

        spRepo.callProcedure(null, "PS_1032_COLLECTION_UPDATE", param);

    }
}