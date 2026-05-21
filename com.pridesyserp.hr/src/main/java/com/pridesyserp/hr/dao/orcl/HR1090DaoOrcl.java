/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1090Dao;
import com.pridesyserp.hr.jpa.entity.HrLeavePayment;
import com.pridesyserp.hr.jpa.entity.HrLeavePaymentDtl;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1090DaoOrcl implements HR1090Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1090DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public HrLeavePayment processHrLeavePayment(HrLeavePayment data) {
        HashMap<String,Object> params =new HashMap<>();
//        P_OUT_CODE          OUT VARCHAR2,
//    P_OUT_MSG          OUT VARCHAR2,

        params.put("P_LEAVE_NO",data.LEAVE_NO);
        params.put("P_EMP_NO",data.EMP_NO);
        params.put("P_LEAVE_STDATE",data.LEAVE_STDATE); 
        params.put("P_LEAVE_ENDDATE",data.LEAVE_ENDDATE);
        params.put("P_TRAN_DATE",data.TRAN_DATE);
        params.put("P_LEAVETRAN_NO",data.LEAVETRAN_NO);
        params.put("G_COMPANY_NO",auth.getCompanyNo());
        params.put("G_USER_NO",auth.getUserNo());
        
        Map result = spRepo.callProcedure(null, "PS_HR1090_COPY", params);
        
        data.P_OUT_CODE = result.get("P_OUT_CODE").toString();
        data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
        return data;
    }
    @Override
    public boolean deleteByData(HrLeavePayment data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
            Map<String,Object> params = new HashMap<>();
            params.put("LEAVE_PAYMENT_NO", data.LEAVE_PAYMENT_NO);
            String sqldtl = "DELETE FROM HR_LEAVE_PAYMENT_DTL WHERE LEAVE_PAYMENT_NO=:LEAVE_PAYMENT_NO AND NVL(HR_LEAVE_PAYMENT_DTL.PAID_FLAG,0)=0";
            String sqldtl2 = "DELETE FROM HR_LEAVE_PAYMENT_ON_MONTH WHERE LEAVE_PAYMENT_NO=:LEAVE_PAYMENT_NO";
            String sqldtl3 = "DELETE FROM HR_LEAVE_ELEMENT_AMOUNT WHERE LEAVE_PAYMENT_NO=:LEAVE_PAYMENT_NO";
            try {
                db.update(sqldtl2, params);
                db.update(sqldtl3, params);
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM HR_LEAVE_PAYMENT WHERE LEAVE_PAYMENT_NO=:LEAVE_PAYMENT_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e){
                Logger.getLogger(HR1090DaoOrcl.class.getName()).log(Level.SEVERE, e.getMessage(), e);
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex){
            Logger.getLogger(HR1090DaoOrcl.class.getName()).log(Level.SEVERE, ex.getMessage(), ex);
            return false;
        }
    };
    
//    @Override
//    public boolean deleteByDtlData(HrLeavePaymentDtl data){
//         
//        try {
//            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
//            
//            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
//            
//        Map<String,Object> params = new HashMap<>();
//        params.put("LEAVE_PAYDTL_NO",data.LEAVE_PAYDTL_NO);
//        String sqldtl = " DELETE FROM HR_LEAVE_PAYMENT_DTL WHERE LEAVE_PAYDTL_NO = :LEAVE_PAYDTL_NO";
//       
//        try {
//        db.update(sqldtl, params);
//        } catch (Exception e){
//            return false;
//        }
//        
//         db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
//         return true;
//        } catch (SQLException ex) {
//            Logger.getLogger(HR1090DaoOrcl.class.getName()).log(Level.SEVERE, ex.getMessage(), ex);
//            return false;
//        }
//        
//    };

    
}
