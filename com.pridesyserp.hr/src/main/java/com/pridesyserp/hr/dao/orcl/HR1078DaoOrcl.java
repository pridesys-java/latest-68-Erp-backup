/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1078Dao;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 *  HR_1078 Promotion
 */
@Repository
public class HR1078DaoOrcl implements HR1078Dao {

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
    public HR1078DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
     //1
    @Override
    public Map getBasicGross(Long empNo, Date transferDate, Double oldBasic, Double basic) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", empNo);
        param.put("P_TRANSFER_DATE", transferDate);
        param.put("P_OLD_BASIC", oldBasic);
        param.put("P_BASIC", basic);
        param.put("P_CURRENT_BASIC", null);
        param.put("P_CURRENT_GROSS", null);
        param.put("P_NEW_GROSS", null);

        Map result = spRepo.callProcedure(null, "PS_HR1078_EMP_BASIC_GROSS", param);
        return result;

    }
    //2
    @Override
    public Map processIncrRecord(HrTransfer data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
        param.put("P_JOIN_DATE", data.JOIN_DATE);
        param.put("P_SCALE_NO", data.SCALE_NO);
        param.put("P_NEW_SCALE_NO", data.NEW_SCALE_NO);
        param.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_INCR_AMT", data.INCR_AMT);
        param.put("P_MAX_AMT", data.MAX_AMT);
        param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
        param.put("P_NEW_GROSS", null);
        param.put("P_NEW_BASIC", null);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_HR1078_SET_INCR_RECORD", param);
        return result;

    }

   
     

    //3
    @Override
    public HrTransfer  processPromotion(HrTransfer  data) {

            Map<String, Object> param = new HashMap();
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_NEW_ATTN_POL_NO", data.NEW_ATTN_POL_NO);
            param.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
            param.put("P_NEWJOBTITLE_NO", data.NEWJOBTITLE_NO);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_NEW_BUNO", data.NEW_BUNO);
            param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
            param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
            param.put("P_NEW_BASIC", data.NEW_BASIC);

            param.put("P_REMARKS", data.REMARKS);
            param.put("P_APPROVED_BY", data.APPROVED_BY);
            param.put("P_NEW_DEFAULT_SHIFT_NO", data.NEW_DEFAULT_SHIFT_NO);
            param.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
            param.put("P_MULTI_STEP_NO", data.MULTI_STEP_NO);
            param.put("P_SCALE_NO", data.SCALE_NO);

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            spRepo.callProcedure(null, "PS_HR1078_PROMOTION", param);       

        return data;

    }
     
    //5
       @Override
    public HrTransfer processDelete(HrTransfer data) {

           Map<String, Object> param = new HashMap();
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_OLD_EMPTYPE", data.OLD_EMPTYPE);
            param.put("P_OLDJOBTITLE", data.OLDJOBTITLE);
            param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
            param.put("P_DATE", data.DATE);
            param.put("P_OLD_STEP_NO", data.OLD_STEP_NO);
            param.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);
            param.put("P_JOBTYPE_NO", data.JOBTYPE_NO);
            
            param.put("P_TRANSFER_NO", data.TRANSFER_NO);
            param.put("P_ELEMENT_NO", data.ELEMENT_NO);
            param.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_CURRENT_BASIC", data.CURRENT_BASIC);
             param.put("P_SCALE_NO", data.SCALE_NO);
            param.put("P_STEP_NO", data.STEP_NO);
            param.put("P_BU_NO", data.BU_NO);
            param.put("P_BASIC", data.BASIC);
            
            param.put("P_GROSS", data.GROSS);
            param.put("P_ELEMENT", data.ELEMENT);
            param.put("P_BU_NO", data.BU_NO);
            param.put("P_BASIC", data.BASIC);
            
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
           Map result= spRepo.callProcedure(null, "PS_HR1078_TRANSFER_DELETE", param);
            data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
            data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
      

        return data;

    }
    

    //4
 @Override
    public HrTransfer saveTransfer(HrTransfer  master) {

        DateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
         master.PROS_TRANSFER_DATE = formatter.format(master.TRANSFER_DATE);
         // master.NEWSCALE_NO=master.OLD_SCALE_NO;
       
                    Map<String, Object> param = new HashMap();
            param.put("P_EMP_NO", master.EMP_NO);
            param.put("P_TRANSFER_NO", master.TRANSFER_NO);
            param.put("P_NEXT_INC_DATE", master.NEXT_INC_DATE);
            param.put("P_ATTN_SCHEDULE_POL", master.ATTN_SCHEDULE_POL);
            param.put("P_ELEMENT_NO", master.ELEMENT_NO);
            //param.put("P_NEWSCALE_NO", master.NEWSCALE_NO);
             param.put("P_NEWSCALE_NO", master.NEW_SCALE_NO);            
            param.put("P_NEWSTEP_NO", master.NEW_STEP_NO);
            
            param.put("P_CREATE_PAYROLL", master.CREATE_PAYROLL);
//            param.put("P_JOBTITLE_NO", master.NEW_JOBTITLE_NO);
            param.put("P_JOBTITLE_NO", master.NEWJOBTITLE);
            param.put("P_NEWJOBTITLE", master.NEWJOBTITLE);
            param.put("P_DEFAULT_SHIFT_NO", master.DEFAULT_SHIFT_NO);
            param.put("P_EMP_TYPE", master.NEW_EMP_TYPE);
            param.put("P_JOBTYPE_NO", master.NEW_JOBTYPE_NO);
            //NEW_SCALE_NO
          //  param.put("P_SCALE_NO", master.SCALE_NO);
             param.put("P_SCALE_NO", master.NEW_SCALE_NO);
            param.put("P_STEP_NO", master.NEW_STEP_NO);
            param.put("P_EMP",  master.EMP_NO);
            param.put("P_TRANSFER_DATE", master.PROS_TRANSFER_DATE);
            param.put("P_OLDJOBTITLE", master.OLDJOBTITLE);
            param.put("P_OLDSCALE_NO", master.OLD_SCALE_NO);
            param.put("P_OLDSTEP_NO", master.OLD_STEP_NO);
            param.put("P_BU_NO", master.NEW_BUNO);
            param.put("P_CURRENT_BASIC", master.NEW_BASIC);
            param.put("P_BASIC", master.NEW_BASIC);
            param.put("P_GROSS", master.NEW_GROSS);
            param.put("P_DATE", master.TRANSFER_DATE);
            param.put("P_ELEMENT", master.ELEMENT);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());

            Map result = spRepo.callProcedure(null, "PS_HR1078_SAVE_MASTER", param);
            master.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
            master.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");

           Map<String, Object> pram_02 = new HashMap();
          pram_02.put("P_EMP_NO", master.EMP_NO);
          pram_02.put("P_TRANSFER_DATE", master.TRANSFER_DATE);
          pram_02.put("G_COMPANY_NO", auth.getCompanyNo());
          pram_02.put("G_USER_NO", auth.getUserNo());

          Map result02 = spRepo.callFunctionMap("FG_HR1078_GAT_NEXT_TRAN", pram_02);
          master.NEXT_TRANSFER_NO = ParserUtils.getLong(result02, "TRANSFER_NO");

  
        return master;
    }

}
