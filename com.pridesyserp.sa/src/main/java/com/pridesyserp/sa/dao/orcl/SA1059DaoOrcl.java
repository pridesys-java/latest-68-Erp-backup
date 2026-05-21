/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1059Dao;
import com.pridesyserp.sa.jpa.entity.SaBuDtl;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1059DaoOrcl implements SA1059Dao{
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1059DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteSaBuDtl(SaBuDtl data){
        Map<String,Object> params = new HashMap<>();
        params.put("BUDTL_NO", data.BUDTL_NO);
        params.put("BU_NO", data.BU_NO);
        String sqlMst = "DELETE FROM HR_BUDTL WHERE BUDTL_NO=:BUDTL_NO AND BU_NO=:BU_NO";
        try {
        db.update(sqlMst, params);
        } catch (Exception e){
            return false;
        }
        return true;
    };
    
}
