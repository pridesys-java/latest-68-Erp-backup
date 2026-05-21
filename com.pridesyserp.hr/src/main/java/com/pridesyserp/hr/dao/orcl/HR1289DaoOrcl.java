/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1289Dao;
import com.pridesyserp.hr.dto.HR1289Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1289DaoOrcl implements HR1289Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1289DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(HrIncrement data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("INCREMENT_NO", data.INCREMENT_NO);
            String sqldtl = "DELETE FROM HR_INCREMENT WHERE INCREMENT_NO=:INCREMENT_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex){
            Logger.getLogger(HR1219DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    };
    
    
    @Override
    public Map createIncrementProcess(HR1289Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_DATE", data.P_INCREMENT_DATE);
        param.put("P_INCREMENT_TYPE", data.P_INCREMENT_TYPE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_CURR_SCALE", data.P_CURR_SCALE);
        param.put("P_CUR_STEP", data.P_CUR_STEP);
        param.put("P_CURR_BASIC", data.P_CURR_BASIC);
        param.put("P_CURR_GROSS", data.P_CURR_GROSS);
        param.put("P_NEW_GRADE_STEP", data.P_NEW_GRADE_STEP);
        param.put("P_NEW_SCALE", data.P_NEW_SCALE);
        param.put("P_NEW_STEP", data.P_NEW_STEP);
        param.put("P_NEW_BASIC", data.P_NEW_BASIC);
        param.put("P_NEW_GROSS", data.P_NEW_GROSS);
        param.put("P_REMARKS", data.P_REMARKS);

        Map result = spRepo.callProcedure(null, "PS_HR1289_INCREMENT_PROCESS", param);
        return result;

    };
    
    @Override
    public Map multiDeleteincrement(HR1289Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);


        Map result = spRepo.callProcedure(null, "PS_HR1289_INCREMENT_MULTIDELETE", param);
        return result;

    };
    
    
    @Override
    public Map Deleteincrement(HR1289Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_NO", data.INCREMENT_NO);


        Map result = spRepo.callProcedure(null, "PS_HR1289_INCREMENT_DELETE", param);
        return result;

    };
    
    
    
    
    
}
