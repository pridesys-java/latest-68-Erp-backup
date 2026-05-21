/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1202Dao;
import com.pridesyserp.hr.dto.HR1202Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionTran;
import com.pridesyserp.hr.jpa.entity.HrPensionTranLoanInfo;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1202DaoOrcl implements HR1202Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1202DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(HrPensionTran data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("PENSION_TRAN_NO", data.PENSION_TRAN_NO);
            params.put("COMPANY_NO", data.COMPANY_NO);
            String sqldtl = "DELETE FROM HR_PENSION_TRAN_LOAN_INFO WHERE PENSION_TRAN_NO=:PENSION_TRAN_NO and COMPANY_NO=:COMPANY_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM HR_PENSION_TRAN WHERE PENSION_TRAN_NO=:PENSION_TRAN_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e){
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex){
            Logger.getLogger(HR1219DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    @Override
    public boolean deleteByDtlData(HrPensionTranLoanInfo data){
         
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
        Map<String,Object> params = new HashMap<>();
        params.put("PENSION_TRAN_LOAN_INFO",data.PENSION_TRAN_LOAN_INFO);
        String sqldtl = " DELETE FROM HR_PENSION_TRAN_LOAN_INFO WHERE PENSION_TRAN_LOAN_INFO = :PENSION_TRAN_LOAN_INFO";
       
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            return false;
        }
        
         db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
         return true;
        } catch (SQLException ex) {
            Logger.getLogger(HR1219DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
    }
    
    @Override
    public Map submit (HR1202Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PENSION_TRAN_NO", data.P_PENSION_TRAN_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1202_SUBMIT", param);
        return result;

    }
    
    @Override
    public Map pensionPayment (HR1202Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PENSION_TRAN_NO", data.P_PENSION_TRAN_NO);
        param.put("P_PAYMENT_FLAG", data.P_PAYMENT_FLAG);
        param.put("P_PAYMENT_SUBMIT_FLAG", data.P_PAYMENT_SUBMIT_FLAG);

        Map result = spRepo.callProcedure(null, "PS_HR1202_PENSION_PAYMENT_PROCESS", param);
        return result;

    }
    
}
