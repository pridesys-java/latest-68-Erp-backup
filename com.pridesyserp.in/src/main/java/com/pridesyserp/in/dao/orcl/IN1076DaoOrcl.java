/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1076Dao;
import com.pridesyserp.in.jpa.entity.InTrndtl;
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
public class IN1076DaoOrcl implements IN1076Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1076DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
 
    @Override
    public Map procDataDelete(InTrndtl dtlTrn) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_TRN_NO", dtlTrn.TRN_NO);
        param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param01.put("P_CURR_BU", dtlTrn.CURR_BU);
        param01.put("P_QTY", dtlTrn.QTY);
        param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param01.put("P_FLAG", dtlTrn.FLAG);//2
        param01.put("P_IR_FLAG", "R");

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param01);

        return result;

    }
    
   
}
