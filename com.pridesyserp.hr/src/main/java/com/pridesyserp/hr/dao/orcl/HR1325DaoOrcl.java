/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1325Dao;
import com.pridesyserp.hr.dto.HR1325Dto;
import com.pridesyserp.hr.jpa.entity.HrFuelBill;
import com.pridesyserp.hr.jpa.entity.HrFuelBillMst;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1325DaoOrcl implements HR1325Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1325DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(HrFuelBillMst data){
        try {
           boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String,Object> params = new HashMap<>();
            params.put("FUEL_BILL_MST_NO", data.FUEL_BILL_MST_NO);
            params.put("COMPANY_NO", data.COMPANY_NO);
            String sqldtl = "DELETE FROM HR_FUEL_BILL WHERE FUEL_BILL_MST_NO=:FUEL_BILL_MST_NO and COMPANY_NO=:COMPANY_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM HR_FUEL_BILL_MST WHERE FUEL_BILL_MST_NO=:FUEL_BILL_MST_NO";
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
    public boolean deleteByDtlData(HrFuelBill data){
         
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
        Map<String,Object> params = new HashMap<>();
        params.put("FUEL_BILL_NO",data.FUEL_BILL_NO);
        String sqldtl = " DELETE FROM HR_FUEL_BILL WHERE FUEL_BILL_NO = :FUEL_BILL_NO";
       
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
    public Map createFuelBillMst(HR1325Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_APPROVE_BY", data.APPROVED_BY);
        param.put("P_DESCR", data.DESCR);
        param.put("P_FUEL_BILL_MST_NO", data.FUEL_BILL_MST_NO);


        Map result = spRepo.callProcedure(null, "PS_HR1325_FUEL_BILL_MST", param);
        return result;

    };
    
    @Override
    public Map deleteFuelBillMst(HR1325Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_ELEMENT_NO", data.ELEMENT_NO);
        param.put("P_FUEL_BILL_MST_NO", data.FUEL_BILL_MST_NO);


        Map result = spRepo.callProcedure(null, "PS_HR1325_DELETE_ALL", param);
        return result;

    };
    
    
    @Override
    public Map GetEmpInfo(HashMap<String,Object> param) {
        
        String sql = new String();
        sql="SELECT P.EMP_NO, V.EMP_NAME_ID, V.EMP_TYPE_NAME, V.JOBLOC_NAME, V.JOBTITLE, V.BU_NAME " +
"          FROM HR_FUEL_POL P, HR_EMP_V V " +
"        WHERE P.EMP_NO = V.EMP_NO (+) " +
"         AND UPPER (EMP_ID) = UPPER (:P_EMP_ID) " +
"           AND P.COMPANY_NO = :P_COMPANY_NO" ;
        
         return db.queryForMap(sql, param);

//        String sqldtl = "SELECT P.EMP_NO, V.EMP_NAME_ID, V.EMP_TYPE_NAME, V.JOBLOC_NAME " +
//"          FROM HR_FUEL_POL P, HR_EMP_V V  " +
//"         WHERE P.EMP_NO = V.EMP_NO (+) " +
//"         AND UPPER (EMP_ID) = UPPER (:P_EMP_ID) " +
//"           AND P.COMPANY_NO = :P_COMPANY_NO ";
//        return db.queryForMap(sqldtl, param);

    }; 
    
    @Override
    public Map fetchData(HashMap<String,Object> param){
        String sql = new String();
        
         sql = "SELECT SD.ELEMENT_NO, S.FUEL_BILL_START_DATE, SD.EMP_NO " +
"          FROM HR_FUEL_BILL_MST S, HR_FUEL_BILL SD " +
"         WHERE S.FUEL_BILL_MST_NO = SD.FUEL_BILL_MST_NO " +
"           AND SD.ELEMENT_NO = :P_ELEMENT_NO " +
"           AND SD.EMP_NO = :P_EMP_NO " +
"           AND S.FUEL_BILL_START_DATE BETWEEN ADD_MONTHS (TRUNC (:P_EFFECTIVE_DATE, 'MONTH'), -36) AND LAST_DAY (:P_EFFECTIVE_DATE) ";
    
         return db.queryForMap(sql, param);
    };
}
