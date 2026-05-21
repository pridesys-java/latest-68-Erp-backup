/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1163Dao;
import com.pridesyserp.in.jpa.entity.InItem;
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
public class IN1163DaoOrcl implements IN1163Dao {

    private final NamedParameterJdbcTemplate db;    
    
    @Autowired
    SpRepo spRepo;
        @Autowired
    AuthService auth;

    @Autowired
    public IN1163DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
      @Override
    //   @Transactional
    public Map saveStoreItem(InItem data) {

        Map<String, Object> param = new HashMap();

        param.put("P_ITEM_NO", data.ITEM_NO);
        Map result = spRepo.callProcedure(null, "PS_IN1163_INSERT_STOREITEM", param);

        return result;

    }
}