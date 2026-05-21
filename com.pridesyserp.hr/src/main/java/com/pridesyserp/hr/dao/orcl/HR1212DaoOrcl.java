/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1212Dao;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategory;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategoryEle;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1212DaoOrcl implements HR1212Dao{
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1212DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(HrPenPayrollCategory data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("PEN_PAYROLL_CATEGORY_NO", data.PEN_PAYROLL_CATEGORY_NO);
            String sqldtl = "DELETE FROM HR_PEN_PAYROLL_CATEGORY_ELE WHERE PEN_PAYROLL_CATEGORY_NO=:PEN_PAYROLL_CATEGORY_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM HR_PEN_PAYROLL_CATEGORY WHERE PEN_PAYROLL_CATEGORY_NO=:PEN_PAYROLL_CATEGORY_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e){
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex){
            Logger.getLogger(HR1212DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    };
    
    @Override
    public boolean deleteByDtlData(HrPenPayrollCategoryEle data){
         
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
        Map<String,Object> params = new HashMap<>();
        params.put("PEN_PAYROLL_CATEGORY_ELE_NO",data.PEN_PAYROLL_CATEGORY_ELE_NO);
        String sqldtl = " DELETE FROM HR_PEN_PAYROLL_CATEGORY_ELE WHERE PEN_PAYROLL_CATEGORY_ELE_NO = :PEN_PAYROLL_CATEGORY_ELE_NO";
       
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            return false;
        }
        
         db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
         return true;
        } catch (SQLException ex) {
            Logger.getLogger(HR1212DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
    };
    
}
