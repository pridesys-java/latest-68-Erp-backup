/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1062Dao;
import com.pridesyserp.hr.dto.HR1062Dto;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1062 Roster Status
 */
@Repository
public class HR1062DaoOrcl implements HR1062Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
       @Autowired
    HrSchedulepolRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    public HR1062DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
     @Override
    public HrSchedulepol  saveschedulePool(HrSchedulepol master) {

        
            
            Map<String, Object> pram = new HashMap();
            pram.put("P_EMP_NO", master.EMP_NO);
            pram.put("P_SHIFT_NO", master.SHIFT_NO);
            pram.put("P_ST_DATE", master.ST_DATE);
            pram.put("G_COMPANY_NO", auth.getCompanyNo());
            pram.put("G_USER_NO", auth.getUserNo());

       //  Long V_CNT = spRepo.callFunctionMap("FG_HR_1062_SCHEDULEPOL_COUNT", pram).longValue();
           Long V_CNT = spRepo.callFunctionNumber("FG_HR_1062_SCHEDULEPOL_COUNT", pram).longValue();

                if (master.SHIFT_NO != null & master.ST_DATE != null) {
                if (V_CNT == 0) {
                    if (master.EMP_NO != null) {

                        modelService.bindAccessInfoWithNoWhenInsert(master);
                        master = modelService.save(masterRepo, master);
                     master.STATUS="DONE";
                    }
                    else
                        
                    {
                    
                             master.STATUS="Not Checked";
                    }

                }
                else
                {
                master.STATUS=" Already Exists";
                }

            }
             
            else
                
            {
            master.STATUS=" Schedule date and Shift must be entered!";
            
            }
                     

      

        return master;

    }
    
    
 @Override
    public HrSchedulepol updateschedulePool(HrSchedulepol master) {

      

            Map<String, Object> pram = new HashMap();
            pram.put("P_SCHDPOL_NO", master.SCHDPOL_NO);
            pram.put("P_SHIFT_NO", master.SHIFT_NO);
            pram.put("G_COMPANY_NO", auth.getCompanyNo());
            pram.put("G_USER_NO", auth.getUserNo());

            Map result = spRepo.callFunctionMap("FG_HR1062_CNT_SCHEDULEPOL", pram);

            Long V_CNT = ParserUtils.getLong(result, "CNT");
            
           Map<String, Object> pram01 = new HashMap();
            pram01.put("P_EMP_NO", master.EMP_NO);
            pram01.put("P_ATTN_DATE", master.SCHEDULE_DATE);
            pram01.put("G_COMPANY_NO", auth.getCompanyNo());
            pram01.put("G_USER_NO", auth.getUserNo());

            Map result01 = spRepo.callFunctionMap("FG_HR_COMM_ATTN_LOCK_CHK", pram01);

            Long ATTN_LOCK_CHK = ParserUtils.getLong(result01, "ATTN_LOCK_CHK");
            
            

            if (master.SHIFT_NO != null) {
                if (V_CNT == 0 && ATTN_LOCK_CHK==0) {

                    if (master.EMP_NO != null) {

                        masterRepo.update(master.SCHDPOL_NO, master.EMP_NO, master.SCHEDULE_DATE, master.SHIFT_NO);
                        master.STATUS = " DONE";
                    }

                } else {
                    master.STATUS = " Already Exists";
                }

            } else {
                master.STATUS = " Already Exists";

            }

    
        return master;

    }
    
     @Override
    public HR1062Dto saveTemData1(HR1062Dto comDto )
    {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("EMP_NO", comDto.EMP_NO);
        params.put("JOBTITLE_NO", comDto.JOBTITLE_NO);
        params.put("BU_NO", comDto.BU_NO);
        params.put("HR_TYPE_NO", comDto.HR_TYPE_NO);       
        params.put("JOB_TYPE_NO", comDto.JOB_TYPE_NO);
        params.put("LINE_NO", comDto.LINE_NO);
        params.put("COMPANY_NO", comDto.COMPANY_NO);
        params.put("SHIFT_NO", comDto.SHIFT_NO);
        params.put("ATTN_DATE", comDto.ATTN_DATE);
        params.put("SCH_DATE", comDto.SCH_DATE);
       
  

        if (comDto.SQL_STATE == KEY.SQL_INSERT) {

         
          
            sql.append("  INSERT INTO HR_DATA_IM_TEMP (EMP_NO");
//            sql.append("  JOBTITLE_NO,");
//            sql.append("  BU_NO,");
//            sql.append("  HR_TYPE_NO,");
//            sql.append("  JOB_TYPE_NO,");
//            sql.append("  LINE_NO,");
//
//            sql.append("  COMPANY_NO,");
//            sql.append("  SHIFT_NO,");
//            sql.append("  ATTN_DATE,");
//            
            sql.append("  )");
            sql.append("  VALUES (:EMP_NO");
//            sql.append(" :JOBTITLE_NO,");
//            sql.append("  :BU_NO,");
//            sql.append("  :HR_TYPE_NO,");
//            sql.append("  :JOB_TYPE_NO,");
//            sql.append("  :LINE_NO,");
//
//            sql.append("  :COMPANY_NO,");
//            sql.append("  :SHIFT_NO,");
//            sql.append("  :ATTN_DATE,");
            
            sql.append(" )");
            db.update(sql.toString(), params);
            comDto.SQL_STATE = KEY.SQL_UPDATE;
        }
        return comDto;
    }

    
     @Override
    public void temDataDelete() {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" TRUNCATE TABLE HR_DATA_IM_TEMP");       
        db.update(sql.toString(), parms);

    }
    
    @Override
    public Map saveTemData (String  empList) {

//        String[] strArr = empList.split(",");
//        int[] numArr = new int[strArr.length];
//        for(int i=0 ; i<numArr.length ; i++){
//            numArr[i] = Integer.parseInt(strArr[i]);
//        }
        
        Map<String, Object> param = new HashMap();
       param.put("P_EMP_NO_LIST", empList);      
        Map result = spRepo.callProcedure(null, "PS_HR1062_TEMP_DATA_INSERT", param);
        return result;

    }

}
