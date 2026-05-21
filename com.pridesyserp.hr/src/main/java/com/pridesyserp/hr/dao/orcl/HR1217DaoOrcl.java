/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1217Dao;
import com.pridesyserp.hr.dto.HR1217Dto;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1217DaoOrcl implements HR1217Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;

    @Autowired
    public HR1217DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map pensionSalary (HR1217Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PPO_NO", data.PPO_NO);
        param.put("P_PENSION_SALARY_NO", data.PENSION_SALARY_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1217_SEND_MSG", param);
        return result;

    }
    
    
    
    
    
    
    
    
}
