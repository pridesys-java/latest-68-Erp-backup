/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1219Dao;
import com.pridesyserp.hr.jpa.entity.HrPensionBank;
import com.pridesyserp.hr.jpa.entity.HrPensionBankBranch;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1219DaoOrcl implements HR1219Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1219DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(HrPensionBank data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("PENSION_BANK_NO", data.PENSION_BANK_NO);
            params.put("COMPANY_NO", data.COMPANY_NO);
            String sqldtl = "DELETE FROM HR_PENSION_BANK_BRANCH WHERE PENSION_BANK_NO=:PENSION_BANK_NO and COMPANY_NO=:COMPANY_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                throw AppEx.get(AppEx.NOT_VALID, e.getMessage());
            }
            String sqldtl1 = "DELETE FROM HR_PENSION_BANK WHERE PENSION_BANK_NO=:PENSION_BANK_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e){
                throw AppEx.get(AppEx.NOT_VALID, e.getMessage());
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex){
            Logger.getLogger(HR1219DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            throw AppEx.get(AppEx.SQL_EXCEPTION, ex.getMessage());
        }
    };
    
    @Override
    public boolean deleteByDtlData(HrPensionBankBranch data){
         
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
        Map<String,Object> params = new HashMap<>();
        params.put("PENSION_BANK_BRANCH_NO",data.PENSION_BANK_BRANCH_NO);
        String sqldtl = " DELETE FROM HR_PENSION_BANK_BRANCH WHERE PENSION_BANK_BRANCH_NO = :PENSION_BANK_BRANCH_NO";
       
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            
            throw AppEx.get(AppEx.get(null, "Data integrity Violated", e));
        }
        
         db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
         return true;
         
        } catch (SQLException ex) {
            Logger.getLogger(HR1219DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            throw AppEx.get(AppEx.SQL_EXCEPTION, ex.getMessage());
        }
        
    };
    
}
