/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.hr.dao.HR1215Dao;
import com.pridesyserp.hr.dto.HR1215Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionPayroll;
import com.pridesyserp.hr.jpa.entity.HrPensionPayrollDtl;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1215DaoOrcl implements HR1215Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    
    @Autowired
    CommonService commonService;

    @Autowired
    public HR1215DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(HrPensionPayroll data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("PENSION_PAYROLL_NO", data.PENSION_PAYROLL_NO);
            params.put("COMPANY_NO", data.COMPANY_NO);
            String sqldtl = "DELETE FROM HR_PENSION_PAYROLL_DTL WHERE PENSION_PAYROLL_NO=:PENSION_PAYROLL_NO and COMPANY_NO=:COMPANY_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM HR_PENSION_PAYROLL WHERE PENSION_PAYROLL_NO=:PENSION_PAYROLL_NO";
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
    };
    
    @Override
    public boolean deleteByDtlData(HrPensionPayrollDtl data){
         
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
        Map<String,Object> params = new HashMap<>();
        params.put("PENSION_PAYROLL_DTL_NO",data.PENSION_PAYROLL_DTL_NO);
        String sqldtl = " DELETE FROM HR_PENSION_PAYROLL_DTL WHERE PENSION_PAYROLL_DTL_NO = :PENSION_PAYROLL_DTL_NO";
       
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
        
    };
    
    @Override
    public HR1215Dto createPensionPayroll(HR1215Dto data) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
        try{
        Map<String, Object> param = new HashMap();
        param.put("P_PAYROLL", data.P_STATUS_NO);
        param.put("P_PPO_NO", data.PPO_NO);
        param.put("P_EFFECTIVE_DATE",sdf.format(data.EFFECTIVE_DATE));
        param.put("P_PENSION_BASIC", data.PENSION_BASIC);
        param.put("P_PEN_PAYROLL_CATEGORY_NO", data.PEN_PAYROLL_CATEGORY_NO);
        
        Map result =spRepo.callProcedure(null, "PS_HR1215_CREATE_PENSION_PAYROLL", param);
        
        data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
        data.P_OUT_CODE = result.get("P_OUT_CODE").toString();}
        catch(Exception e){
            System.out.print(e.getMessage());
       }
        return data;

    }
    
    @Override
    public HR1215Dto modifyPensionPayrollMultiple(HR1215Dto data) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
        try{
 
//            PS_HR1215_PEN_PAYROLL_UPD_INS (
//                P_OUT_MSG             OUT VARCHAR2,
//                P_OUT_CODE            OUT VARCHAR2,
//                P_EMP_NO                  HR_EMP.EMP_NO%TYPE,
//                P_PPO_NO                  HR_PENSION_PAYMENT_ORDER.PPO_NO%TYPE,
//                P_PENSION_TYPE            HR_PENSION_PAYMENT_ORDER.PEN_PAYROLL_CATEGORY_NO%TYPE,
//            //    P_BU_NO                   HR_BU.BU_NO%TYPE,
//                P_CREATE_PAYROLL          NUMBER DEFAULT 0,
//                P_PAYROLL_DATE            DATE,
//
//                P_ELEMENT_NO              NUMBER,
//                P_AMT                     NUMBER,
//                P_PCT                     NUMBER,
//                P_PCTON                   NUMBER,
//                P_MAX_AMT                 NUMBER,
//                P_MIN_AMT                 NUMBER,
//                G_COMPANY_NO       IN     NUMBER,
//                G_USER_NO          IN     NUMBER)
            
            
        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_PPO_NO", data.PPO_NO);
        param.put("P_PENSION_TYPE", data.PEN_PAYROLL_CATEGORY_NO); // = P_PENSION_TYPE
//        param.put("P_BU_NO", null); // = P_PENSION_TYPE
        param.put("P_CREATE_PAYROLL", data.P_CREATE_PAYROLL); // = P_PENSION_TYPE
        param.put("P_PAYROLL_DATE", data.P_PAYROLL_DATE!=null? sdf.format(data.P_PAYROLL_DATE):null); 
        param.put("P_ELEMENT_NO", data.P_ELEMENT_NO);
        param.put("P_AMT", data.P_AMT);
        param.put("P_PCT", data.P_PCT);
        param.put("P_PCTON", data.P_PCTON);
        param.put("P_MAX_AMT", data.P_MAX_AMT);
        param.put("P_MIN_AMT", data.P_MIN_AMT);
        
        Map result =spRepo.callProcedure(null, "PS_HR1215_PEN_PAYROLL_UPD_INS", param);
        
        data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
        data.P_OUT_CODE = result.get("P_OUT_CODE").toString();}
        catch(Exception e){
            System.out.print(e.getMessage());
       }
        return data;

    }
    
    
    
    
    
    
}
