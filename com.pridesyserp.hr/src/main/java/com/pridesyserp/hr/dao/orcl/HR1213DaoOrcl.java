/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1213Dao;
import com.pridesyserp.hr.jpa.entity.HrPensionEmp;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1213DaoOrcl implements HR1213Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1213DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public HrPensionEmp updateEmployee(HrPensionEmp data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("PENSION_EMP_NO" ,data.PENSION_EMP_NO);
        params.put("EMP_NO" ,data.EMP_NO);
        params.put("OFFICE_ORDER_NO" ,data.OFFICE_ORDER_NO);
        params.put("OFFICE_ORDER_DATE" ,data.OFFICE_ORDER_DATE);
        params.put("PENSION_DATE" ,data.PENSION_DATE);
        params.put("PENSION_BASIC" ,data.PENSION_BASIC);
//        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("SS_CREATOR" ,data.SS_CREATOR);
        params.put("SS_CREATED_ON" ,data.SS_CREATED_ON);
        
        StringBuilder sqldtl = new StringBuilder();
        
        sqldtl.append("UPDATE BMS.HR_PENSION_EMP " +
                        " SET   PENSION_BASIC         = :PENSION_BASIC, " +
                        "       PENSION_DATE          = :PENSION_DATE, " +
                        "       OFFICE_ORDER_DATE     = :OFFICE_ORDER_DATE, " +
                        "       OFFICE_ORDER_NO       = :OFFICE_ORDER_NO, " +
                        "       SS_CREATOR            = :SS_CREATOR, " +
                        "       SS_MODIFIER           = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON        = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       EMP_NO                = :EMP_NO " +
                        "       WHERE  PENSION_EMP_NO = :PENSION_EMP_NO " );
             db.update(sqldtl.toString(), params);
             
             return data;

       };
    
}
