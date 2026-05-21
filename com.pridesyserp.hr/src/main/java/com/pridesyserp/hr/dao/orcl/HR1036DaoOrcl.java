/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1036Dao;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1036 Transfer/Promotion
 */
@Repository
public class HR1036DaoOrcl implements HR1036Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1036DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
      @Override
    public HrTransfer saveProcessTransfer(HrTransfer master) {

        Map<String, Object> param01 = new HashMap();
        param01.put("P_EMP_NO", master.EMP_NO);
        param01.put("P_REPORTING_TO", master.REPORTING_TO);
        param01.put("P_REPORTING", master.REPORTING);
        param01.put("P_NEW_EMP_TYPE", master.NEW_EMP_TYPE);
        param01.put("P_NEW_JOBTYPE_NO", master.NEW_JOBTYPE_NO);       
        param01.put("P_NEWJOBTITLE", master.NEWJOBTITLE);
        param01.put("P_NEW_BUNO", master.NEW_BUNO);
        param01.put("P_NEW_ATTN_POL_NO", master.NEW_ATTN_POL_NO);
        param01.put("P_NEW_DEFAULT_SHIFT_NO", master.NEW_DEFAULT_SHIFT_NO);
        param01.put("P_NEW_BASIC", master.NEW_BASIC);
        param01.put("P_TRANSFER_DATE", master.TRANSFER_DATE);
        param01.put("P_NEW_STEP_NO", master.NEW_STEP_NO);
        param01.put("P_NEW_SCALE_NO", master.NEW_SCALE_NO);
        param01.put("P_NEW_COMPANY_NO", master.NEW_COMPANY_NO);
        param01.put("P_NEW_LINE_NO", master.NEW_LINE_NO);
        param01.put("P_NEW_POLEMPMASTER_NO", master.NEW_POLEMPMASTER_NO);
        param01.put("P_PRO_SCH", master.PRO_SCH);
        param01.put("P_TRANSFER_AS_HOD", master.TRANSFER_AS_HOD);
        
        param01.forEach((k,v) -> System.out.println(k + " : "+ v));

        Map result01 = spRepo.callProcedure(null, "PS_HR_1036_SAVE_MASTER", param01);
        master.OUT_STATUS = ParserUtils.getLong(result01, "P_OUT_STATUS");
        master.OUT_MSG = ParserUtils.getString(result01, "P_OUT_MSG");

        return master;
    }
    
   @Override
    public HrTransfer  processMassEntry(HrTransfer  data) {

       

            Map<String, Object> pram_02 = new HashMap();
            pram_02.put("P_EMP_NO", data.EMP_NO);
            pram_02.put("P_END_DATE", data.END_DATE);
            pram_02.put("G_COMPANY_NO", auth.getCompanyNo());
            pram_02.put("G_USER_NO", auth.getUserNo());

            Map result02 = spRepo.callFunctionMap("FG_HR_COMM_EMP", pram_02);

       //     if (!result02.isEmpty()) {
              if (result02 != null) {

                Map<String, Object> param = new HashMap();
                param.put("P_EMP_NO", data.EMP_NO);
                param.put("P_EMP_NAME_ID", data.EMP_NAME_ID);//New add
                param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
                param.put("P_NEW_BUNO", data.NEW_BUNO);
                param.put("P_DEFAULT_SHIFT_NO", data.DEFAULT_SHIFT_NO);
                param.put("P_NEWJOBTITLE", data.NEWJOBTITLE);
                param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
                param.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
                param.put("P_NEW_JOBTYPE_NO", data.NEW_JOBTYPE_NO);
                param.put("P_STEP_NO", data.STEP_NO);
                param.put("P_SCALE_NO", data.SCALE_NO);
                param.put("P_NEW_COMPANY_NO", data.NEW_COMPANY_NO);
                param.put("P_NEW_LINE_NO", data.NEW_LINE_NO);
                param.put("P_NO_LINE", data.NO_LINE);
                param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
                param.put("P_NEW_ATTN_POL_NO", data.NEW_ATTN_POL_NO);
                param.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
                param.put("P_NEW_BASIC", data.NEW_BASIC);
                param.put("P_APPROVED_BY", data.APPROVED_BY);
                param.put("P_REMARKS", data.REMARKS);
                param.put("G_COMPANY_NO", auth.getCompanyNo());
                param.put("G_USER_NO", auth.getUserNo());

                Map result = spRepo.callProcedure(null, "PS_HR1036_MASS_ENTRY_OK_BTN", param);

                data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
                data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

            } else {
                data.OUT_MSG = "INVALID EMPLOYEE NO";

            }
       

        return data;

    }

   @Override
    public Map processDelete(HrTransfer data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_TRANSFER_NO", data.TRANSFER_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_OLD_EMP_TYPE", data.OLD_EMP_TYPE);
        param.put("P_OLD_JOBTYPE_NO", data.OLD_JOBTYPE_NO);
        param.put("P_OLDJOBTITLE", data.OLDJOBTITLE);
        param.put("P_OLD_BUNO", data.OLD_BUNO);
        param.put("P_OLD_ATTN_POL_NO", data.OLD_ATTN_POL_NO);
        param.put("P_OLD_DEFAULT_SHIFT_NO", data.OLD_DEFAULT_SHIFT_NO);

        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);
        param.put("P_OLD_STEP_NO", data.OLD_STEP_NO);
        param.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);
        param.put("P_OLD_COMPANY_NO", data.OLD_COMPANY_NO);
        param.put("P_OLD_LINE_NO", data.OLD_LINE_NO);
        param.put("P_OLD_POLEMPMASTER_NO", data.OLD_POLEMPMASTER_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1036_MASTER_DELETE", param);
         

        return result;

    }

   @Override
    public Map getEmpGrossBasic(HrTransfer data) {

        Map<String, Object> param = new HashMap();

        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_CURRENT_BASIC", data.CURRENT_BASIC);

        Map result = spRepo.callProcedure(null, "PG_HR1036_EMP_GROSS_BASIC", param);

        return result;

    }
  
}
