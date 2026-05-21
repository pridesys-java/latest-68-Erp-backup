/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1824Dao;
import com.pridesyserp.gr.jpa.entity.GrInvoice;
import java.util.HashMap;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class GR1824DaoOrcl implements GR1824Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public GR1824DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Transactional
    @Override
    public Map procApprove(GrInvoice master) {

        Map<String, Object> param = new HashMap();
        param.put("P_INVOICE_NO", master.INVOICE_NO);
        param.put("P_POST", master.POST);
        param.put("P_APPROVE_STATUS", master.APPROVE_STATUS);
        
        Map result = spRepo.callProcedure(null, "PS_GR1824_APPROVE", param);
        return result;

    }

   
}