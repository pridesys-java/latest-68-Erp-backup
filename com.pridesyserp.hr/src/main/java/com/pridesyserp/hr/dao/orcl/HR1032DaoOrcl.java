/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1032Dao;
import com.pridesyserp.hr.dto.HR1139Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * Increment HR_1032
 */
@Repository
public class HR1032DaoOrcl implements HR1032Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1032DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
  
    @Override
    public HrIncrement saveIncrement(HrIncrement master) {

       if (master.isInsert()) {
        
       // modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
       // master = modelService.save(masterRepo, master);
           
           Map<String, Object> param01 = new HashMap();
           param01.put("P_EMP_NO", master.EMP_NO);
           param01.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
           param01.put("P_INCREMENT_DATE", master.INCREMENT_DATE);
           param01.put("P_OLD_BASIC", master.OLD_BASIC);
           param01.put("P_NEW_GROSS", master.NEW_GROSS);
           param01.put("P_NEW_BASIC", master.NEW_BASIC);
           param01.put("P_STEP_NO", master.STEP_NO);
           param01.put("P_NEXT_INCREMENT_DATE", master.NEXT_INCREMENT_DATE);
           param01.put("P_INC_RATE", master.INC_RATE);
           param01.put("P_SCALE_NO", master.SCALE_NO);
           param01.put("INC_BASIC_AMT", master.INC_BASIC_AMT);
           param01.put("P_BU_NO", master.BU_NO);
           param01.put("P_ACTUAL_INCR_ON", master.ACTUAL_INCR_ON);
           param01.put("P_ACTUAL_INCR_PER", master.ACTUAL_INCR_PER);
           param01.put("P_CURR_GROSS", master.CURR_GROSS);
           param01.put("P_OLD_JOBTITLE_DATE", master.OLD_JOBTITLE_DATE);  
            
           Map result01 = spRepo.callProcedure(null, "PS_HR1032_INCREMENT_INSERT", param01);
           master.OUT_STATUS = ParserUtils.getLong(result01, "P_OUT_STATUS");
           master.OUT_MSG = ParserUtils.getString(result01, "P_OUT_MSG");       
           

        
           Map<String, Object> param = new HashMap();
           param.put("P_EMP_NO", master.EMP_NO);
           param.put("P_INCREMENT_DATE", master.INCREMENT_DATE);
           param.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
           param.put("P_NEW_BASIC", master.NEW_BASIC);
           param.put("P_NEW_GROSS", master.NEW_GROSS);
           param.put("P_EMPPAYROLL_NO", master.EMPPAYROLL_NO);
           param.put("P_ELEMENT_NO", master.ELEMENT_NO);
           param.put("P_INCREMENT_NO", master.INCREMENT_NO);
           param.put("P_STEP_NO", master.STEP_NO);
           param.put("P_SCALE_NO", master.SCALE_NO);
           param.put("P_BU_NO", master.BU_NO);
           param.put("P_PAYROLLDTL", 1);
           param.put("P_NEXT_INCREMENT_DATE", master.NEXT_INCREMENT_DATE);
           param.put("P_INCREMENT_ELEMENT1", master.INCREMENT_ELEMENT1);

         Map result = spRepo.callProcedure(null, "PS_HR1032_POST_INSERT", param);
         master.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
         master.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
          }
       
      


        return master;
    }
    

        @Override
    public Map processPostDelete(HR1139Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        Map result = spRepo.callProcedure(null, "PS_HR1139_POST_DELETE", param);
        return result;

    }

     @Override

    public Map proceDelete(HR1139Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_NEW_BASIC", data.NEW_BASIC);
        param.put("P_OLD_GROSS", data.OLD_GROSS);
        param.put("P_INCREMENT_NO", data.INCREMENT_NO);
        param.put("P_MSG", data.MSG);

        spRepo.callProcedure(null, "PS_HR1139_PRE_DELETE", param);

        this.incrementDelete(data.INCREMENT_NO);

        Map<String, Object> param01 = new HashMap();
        param01.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
        param01.put("P_EMP_NO", data.EMP_NO);
        param01.put("P_OLD_BASIC", data.OLD_BASIC);

        Map result = spRepo.callProcedure(null, "PS_HR1139_POST_DELETE", param01);

        return result;
    }

    @Override
    public HR1139Dto  processApplyDefIncrement(HR1139Dto data,String date) {      

            Map<String, Object> param = new HashMap();
            param.put("P_SCALE_NO", data.SCALE_NO);
            param.put("P_INC_PER", data.INC_PER);
            param.put("P_INC_RATE", data.INC_RATE);
            param.put("P_AMT", data.AMT);
            param.put("P_INC_AMT", data.INC_AMT);
            param.put("P_NEXT_INC_DATE", data.NEXT_INC_DATE);
            param.put("P_CURRENT_BASIC", data.CURRENT_BASIC);
            param.put("P_STEP_NO", data.STEP_NO);
            param.put("P_TYPE", data.TYPE);
            param.put("P_OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);
            param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("P_NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_PER_ON", data.PER_ON);
            param.put("P_MAX_AMT", data.MAX_AMT);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_JOIN_DATE", data.JOIN_DATE);
            param.put("P_PAYROLLDTL", data.PAYROLLDTL);
            param.put("P_APPROVE_BY", data.APPROVE_BY);
            param.put("P_REMARKS", data.REMARKS);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());

            param.put("EMP_NAME_ID", data.EMP_NAME_ID);
            param.put("NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("APPROVED_EMP_NAME_ID", data.APPROVED_EMP_NAME_ID);

            param.put("SCALE_NO", data.SCALE_NO);
            param.put("INC_PER", data.INC_PER);
            param.put("INC_RATE", data.INC_RATE);

            param.put("AMT", data.AMT);
            param.put("INC_AMT", data.INC_AMT);
            param.put("NEXT_INC_DATE", data.NEXT_INC_DATE);

            param.put("STEP_NO", data.STEP_NO);
            param.put("TYPE", data.TYPE);

            param.put("OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);
            param.put("INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("EMP_NO", data.EMP_NO);
            param.put("PER_ON", data.PER_ON);
            param.put("MAX_AMT", data.MAX_AMT);
            param.put("JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("JOIN_DATE", data.JOIN_DATE);
            param.put("PAYROLLDTL", data.PAYROLLDTL);
            param.put("APPROVE_BY", data.APPROVE_BY);
            param.put("PS_NODE_ID", data.PS_NODE_ID);
            param.put("EMP_NAME_ID", data.EMP_NAME_ID);

            param.put("BU_NAME", data.BU_NAME);
            param.put("GRADE", data.GRADE);
            param.put("JOBTITLE", data.JOBTITLE);
            param.put("JOBTITLE_DATE", data.JOBTITLE_DATE);
            param.put("LAST_INCR_DATE", data.LAST_INCR_DATE);
            param.put("APPROVED_EMP_NAME_ID", data.APPROVED_EMP_NAME_ID);

            spRepo.callProcedure(null, "PS_HR1032_APPLY_DEF_INCREMENT", param);

            Map<String, Object> param01 = new HashMap();
            param01.put("P_EMP_NO", data.EMP_NO);

            Map result01 = spRepo.callFunctionMap(null, "FG_HR1032_CURRENT_BASIC", param01);

            data.CURRENT_BASIC = ParserUtils.getDouble(result01, "CURRENT_BASIC");

            try {
                Map<String, Object> param02 = new HashMap();
                param02.put("P_EMP_NO", data.EMP_NO);
                
           //    String Date = new SimpleDateFormat("yyy-MM-dd", Locale.getDefault()).format(new Date());
                param02.put("P_DATE", date);
                param02.put("P_EMPPAYROLL_NO", null);
                param02.put("P_OLD_GROSS", null);
                data.CURRENT_GROSS = spRepo.callFunctionNumber("FG_HR_COMM_EMP_GROSS", param02).doubleValue();

            } catch (Exception e) {
            }

        

        return data;

    }

    @Override
   // @Transactional
    public HR1139Dto  processApplyIncrement(HR1139Dto data) {

        

            Map<String, Object> param = new HashMap();
            param.put("P_SCALE_NO", data.SCALE_NO);
            param.put("P_STEP_SCALE_NO", data.STEP_SCALE_NO);
            param.put("P_INC_PER", data.INC_PER);
            param.put("P_INC_RATE", data.INC_RATE);
            param.put("P_AMT", data.AMT);
            param.put("P_INC_AMT", data.INC_AMT);
            param.put("P_CURRENT_BASIC", data.CURRENT_BASIC);
            param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("P_NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_PER_ON", data.PER_ON);
            param.put("P_MAX_AMT", data.MAX_AMT);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_JOIN_DATE", data.JOIN_DATE);
            param.put("P_NEW_BASIC", null);
            param.put("P_NEW_GROSS", null);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            param.put("EMP_NAME_ID", data.EMP_NAME_ID);
            param.put("CURRENT_GROSS", data.CURRENT_GROSS);
            param.put("PS_NODE_ID", data.PS_NODE_ID);

            param.put("BU_NAME", data.BU_NAME);
            param.put("GRADE", data.GRADE);
            param.put("JOBTITLE", data.JOBTITLE);
            param.put("JOBTITLE_DATE", data.JOBTITLE_DATE);
            param.put("LAST_INCR_DATE", data.LAST_INCR_DATE);

            Map result = spRepo.callProcedure(null, "PS_HR1032_APPLY_INCREMENT", param);

            data.NEW_BASIC = ParserUtils.getDouble(result, "P_NEW_BASIC");
            data.NEW_GROSS = ParserUtils.getDouble(result, "P_NEW_GROSS");

       
        return data;

    }

    @Override
    //@Transactional
    public HR1139Dto processMassDelete(HR1139Dto data) {

       

            Map<String, Object> param = new HashMap();
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_CHK_SELECT", data.CHECK_SELECT);
            param.put("P_OUT_REF", null);
            param.put("P_OUT_STATUS", null);
            param.put("P_OUT_MSG", null);

            Map result = spRepo.callProcedure(null, "PS_HR1032_Mass_Delete", param);
            data.STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");


        return data;

    }

  @Override
    public HR1139Dto  procDelete(HR1139Dto  data) {
            Map<String, Object> param = new HashMap();
            param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_OLD_BASIC", data.OLD_BASIC);
            param.put("P_NEW_BASIC", data.NEW_BASIC);
            param.put("P_OLD_GROSS", data.OLD_GROSS);
            param.put("P_INCREMENT_NO", data.INCREMENT_NO);
            param.put("P_MSG", data.MSG);

            spRepo.callProcedure(null, "PS_HR1139_PRE_DELETE", param);

            this.incrementDelete(data.INCREMENT_NO);

            Map<String, Object> param01 = new HashMap();
            param01.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
            param01.put("P_EMP_NO", data.EMP_NO);
            param01.put("P_OLD_BASIC", data.OLD_BASIC);

            spRepo.callProcedure(null, "PS_HR1139_POST_DELETE", param01);

      

        return data;

    }

    @Override
    public HR1139Dto getIncrementList(HR1139Dto data) {

       
            Map<String, Object> param = new HashMap();

            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_INC_RATE", data.INC_RATE);
            param.put("P_ACTUAL_INCR_AMT", data.ACTUAL_INCR_AMT);
            param.put("P_INC_AMT", data.INC_AMT);
            param.put("P_INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("P_NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_SCALE_NO", data.SCALE_NO);
            param.put("P_JOIN_DATE", data.JOIN_DATE);
            
            param.put("P_INCREMENT_SCALE_NO", data.INCREMENT_SCALE_NO);
            param.put("P_MAX_AMT", data.MAX_AMT);

            param.put("PS_NODE_ID", data.PS_NODE_ID);
            param.put("EMP_NO", data.EMP_NO);
            param.put("INC_RATE", data.INC_RATE);
            param.put("ACTUAL_INCR_AMT", data.ACTUAL_INCR_AMT);
            param.put("INC_AMT", data.INC_AMT);
            param.put("INCREMENT_DATE", data.INCREMENT_DATE);
            param.put("NEXT_INCR_DATE", data.NEXT_INCR_DATE);
            param.put("ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
            param.put("JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("SCALE_NO", data.SCALE_NO);
            param.put("JOIN_DATE", data.JOIN_DATE);
            param.put("INTEREST_TYPE_DIS", data.INTEREST_TYPE_DIS);
            param.put("DTL_NAME", data.DTL_NAME);
            param.put("SPECIAL_BASIC", data.SPECIAL_BASIC);
            param.put("BASIC", data.BASIC);
            param.put("NEXT_INCREMENT_DATE", data.NEXT_INCREMENT_DATE);
            param.put("INCREMENT_SCALE_NO", data.INCREMENT_SCALE_NO);
            param.put("MAX_AMT", data.MAX_AMT);
            
            //param.put("2", data.SQL_STATE);
            data.SQL_STATE = 2L;

            Map result = spRepo.callFunctionMap(null, "FG_HR1032_SET_INCREMENT_LIST", param);
            data.NEW_BASIC = ParserUtils.getDouble(result, "new_basic");
            data.BU_NO = ParserUtils.getLong(result, "BU_NO");
            data.INC_RATE = ParserUtils.getDouble(result, "increment_rate");
            data.INC_AMT = ParserUtils.getDouble(result, "increment_amt");
            // data.INCREMENT_DATE = ParserUtils.getDate(result, "increment_date");
            data.OLD_GROSS = ParserUtils.getDouble(result, "old_gross");
            data.OLD_BASIC = ParserUtils.getDouble(result, "old_basic");
            data.NEW_GROSS = ParserUtils.getDouble(result, "new_gross");
            data.OLD_BASIC_PER = ParserUtils.getDouble(result, "old_basic_per");
            data.INC_BASIC_AMT = ParserUtils.getDouble(result, "inc_basic_amt");
            data.INC_GROSS_AMT = ParserUtils.getDouble(result, "inc_gross_amt");

      

        return data;

    }

     @Override
        public HrIncrement saveremoveIncrement(HrIncrement master) {

       
            if (master.isInsert()) {

//                modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
//               // master.INCREMENT_TYPE=master.DTL_NAME;
//                master = modelService.save(masterRepo, master);
                Map<String, Object> param01 = new HashMap();
                param01.put("P_EMP_NO", master.EMP_NO);
                param01.put("P_INCREMENT_DATE", master.INCREMENT_DATE);
                param01.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
                param01.put("P_JOBTITLE_LIST_NO", master.JOBTITLE_LIST_NO);
                param01.put("P_JOIN_DATE", master.JOIN_DATE);
                param01.put("P_SCALE_NO", master.SCALE_NO);
                param01.put("P_CTRL_SCALE_NO", master.CTRL_SCALE_NO);
                param01.put("P_STEP_NO", master.STEP_NO);
                param01.put("P_INCREMENT_TYPE", master.INCREMENT_TYPE);
                param01.put("P_BASIC", master.BASIC);
                param01.put("P_SPECIAL_BASIC", master.SPECIAL_BASIC);
                param01.put("P_INCREMENT_ELEMENT1", master.INCREMENT_ELEMENT1);
                param01.put("P_PER", master.PER);
                param01.put("P_PER_ON", master.PER_ON);
                param01.put("P_INC_RATE", master.INC_RATE);
                param01.put("P_ACTUAL_INCR_AMT", master.ACTUAL_INCR_AMT);
                param01.put("P_MAX_AMT", master.MAX_AMT);
                param01.put("P_INC_AMT", master.INC_AMT);
                param01.put("P_NEXT_INCR_DATE", master.NEXT_INCR_DATE);
                param01.put("P_NEXT_INCREMENT_DATE", master.NEXT_INCREMENT_DATE);
                param01.put("P_JOBTITLE_DATE", master.JOBTITLE_DATE);
              
                Map result01 = spRepo.callProcedure(null, "PS_HR1032_MASTER_INSERT", param01);
                master.OUT_STATUS = ParserUtils.getLong(result01, "P_OUT_STATUS");
                master.OUT_MSG = ParserUtils.getString(result01, "P_OUT_MSG");

                Map<String, Object> param = new HashMap();
                param.put("P_EMP_NO", master.EMP_NO);
                param.put("P_INCREMENT_DATE", master.INCREMENT_DATE);
                param.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
                //   param.put("P_OLD_BASIC", master.OLD_BASIC);
                param.put("P_NEW_BASIC", master.NEW_BASIC);
                param.put("P_NEW_GROSS", master.NEW_GROSS);
                param.put("P_EMPPAYROLL_NO", master.EMPPAYROLL_NO);
                param.put("P_ELEMENT_NO", master.ELEMENT_NO);
                param.put("P_INCREMENT_NO", master.INCREMENT_NO);
                param.put("P_STEP_NO", master.STEP_NO);
                param.put("P_SCALE_NO", master.SCALE_NO);
                param.put("P_PAYROLLDTL", 1);
                param.put("P_BU_NO", master.BU_NO);
                param.put("P_NEXT_INCREMENT_DATE", master.NEXT_INCREMENT_DATE);
                param.put("P_INCREMENT_ELEMENT1", master.INCREMENT_ELEMENT1);

                Map result = spRepo.callProcedure(null, "PS_HR1032_POST_INSERT", param);
                master.POST_OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
                master.POST_OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
            } else if (master.isDelete()) {
                Map<String, Object> param = new HashMap();
                param.put("P_INCREMENT_DATE", master.INCREMENT_DATE);
                param.put("P_EMP_NO", master.EMP_NO);
                param.put("P_OLD_BASIC", master.OLD_BASIC);
                param.put("P_NEW_BASIC", master.NEW_BASIC);
                param.put("P_OLD_GROSS", master.OLD_GROSS);
                param.put("P_INCREMENT_NO", master.INCREMENT_NO);
                param.put("P_MSG", master.OUT_MSG);

                spRepo.callProcedure(null, "PS_HR1139_PRE_DELETE", param);

                this.incrementDelete(master.INCREMENT_NO);

                Map<String, Object> param01 = new HashMap();
                param01.put("P_INCREMENT_DATE", master.INCREMENT_DATE);
                param01.put("P_EMP_NO", master.EMP_NO);
                param01.put("P_OLD_BASIC", master.OLD_BASIC);

                spRepo.callProcedure(null, "PS_HR1139_POST_DELETE", param01);
            }

       

        return master;

    }
    
    
     @Override
    public String incrementDelete(Long incrementNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM  HR_INCREMENT  WHERE INCREMENT_NO=:INCREMENT_NO");
        parms.put("INCREMENT_NO", incrementNo);
        db.update(sql.toString(), parms);

       
        return null;
        //return true;
    }

}


