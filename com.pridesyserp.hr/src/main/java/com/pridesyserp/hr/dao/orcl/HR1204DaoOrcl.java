/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1204Dao;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedDtl;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedMst;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
@Repository
public class HR1204DaoOrcl implements HR1204Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public HR1204DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Override
    public boolean deleteByData(HrBillAllowDedMst data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("BILL_ALLOW_DED_MST_NO", data.BILL_ALLOW_DED_MST_NO);
            String sqldtl = "DELETE FROM HR_BILL_ALLOW_DED_DTL WHERE BILL_ALLOW_DED_MST_NO=:BILL_ALLOW_DED_MST_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM HR_BILL_ALLOW_DED_MST WHERE BILL_ALLOW_DED_MST_NO=:BILL_ALLOW_DED_MST_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e){
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex){
            Logger.getLogger(HR1204DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    };
    
    @Override
    public boolean deleteByDtlData(HrBillAllowDedDtl data){
         
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
        Map<String,Object> params = new HashMap<>();
        params.put("BILL_ALLOW_DED_MST_NO",data.BILL_ALLOW_DED_MST_NO);
        String sqldtl = " DELETE FROM HR_BILL_ALLOW_DED_DTL WHERE BILL_ALLOW_DED_MST_NO = :BILL_ALLOW_DED_MST_NO";
       
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            return false;
        }
        
         db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
         return true;
        } catch (SQLException ex) {
            Logger.getLogger(HR1204DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
    };

}
