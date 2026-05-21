/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.DateUtils;
import com.pridesyserp.hr.dao.HR1020Dao;
import com.pridesyserp.hr.jpa.entity.HrJobtitle;
import com.pridesyserp.hr.jpa.entity.HrJobtitleGrade;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1007 loan /Advance 
 */
@Repository
public class HR1020DaoOrcl implements HR1020Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;

    @Autowired
    public HR1020DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Override
    public boolean deleteByData(HrJobtitle data){
        Map<String,Object> params = new HashMap<>();
        params.put("JOBTITLE_NO", data.JOBTITLE_NO);
        
        String sqldtl = "DELETE FROM HR_JOBTITLE_GRADE WHERE JOBTITLE_NO=:JOBTITLE_NO";
        String sqlMst = "DELETE FROM HR_JOBTITLE WHERE JOBTITLE_NO=:JOBTITLE_NO ";
        try {
        db.update(sqldtl, params);
        db.update(sqlMst, params);
        } catch (Exception e){
            return false;
        }
        return true;
    };
    
    @Override
    public boolean saveHrJobtitleGrade(HrJobtitleGrade data){
        Map<String,Object> params = new HashMap<>();
        data= modelService.bindAccessInfoWithNoWhenInsert(data);
        
        params.put("JOB_CONFIRM_MONTH",data.JOB_CONFIRM_MONTH);
        params.put("MIN_SALARY",data.MIN_SALARY);
        params.put("SALARY_GRADE",data.SALARY_GRADE);
        params.put("SS_CREATOR",data.SS_CREATOR);
        params.put("COMPANY_NO",data.COMPANY_NO);
        params.put("JOBTITLE_NO",data.JOBTITLE_NO);
        params.put("JOBTITLE_GRADE_NO",data.JOBTITLE_GRADE_NO);
        String sqldtl = " INSERT INTO HR_JOBTITLE_GRADE (JOBTITLE_GRADE_NO, JOBTITLE_NO, COMPANY_NO, SALARY_GRADE, SS_CREATOR, SS_CREATED_ON, JOB_CONFIRM_MONTH, MIN_SALARY)"
                + " VALUES (:JOBTITLE_GRADE_NO, :JOBTITLE_NO, :COMPANY_NO, :SALARY_GRADE, :SS_CREATOR, TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :JOB_CONFIRM_MONTH, :MIN_SALARY) ";
       
        db.update(sqldtl, params);
        return true;
    };
    
    @Override
    public boolean updateHrJobtitleGrade(HrJobtitleGrade data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("JOB_CONFIRM_MONTH",data.JOB_CONFIRM_MONTH);
        params.put("MIN_SALARY",data.MIN_SALARY);
        params.put("SALARY_GRADE",data.SALARY_GRADE);
        params.put("SS_MODIFIER",data.SS_MODIFIER);
        params.put("COMPANY_NO",data.COMPANY_NO);
        params.put("JOBTITLE_NO",data.JOBTITLE_NO);
        String sqldtl = " UPDATE HR_JOBTITLE_GRADE SET  "
                + "         SALARY_GRADE=:SALARY_GRADE, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         JOB_CONFIRM_MONTH=:JOB_CONFIRM_MONTH, "
                + "         MIN_SALARY=:MIN_SALARY "
                + "       WHERE JOBTITLE_NO=:JOBTITLE_NO AND COMPANY_NO=:COMPANY_NO";
            db.update(sqldtl, params);
        return true;
    };

   
}
