/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1136Dao;
import com.pridesyserp.hr.dto.HR136Dto;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1136 Transfer and Promotion
 */
@Repository
public class HR1136DaoOrcl implements HR1136Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    AuthService auth;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public HR1136DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public HR136Dto saveTransfer(HR136Dto hrTransfer) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("TRANSFER_NO", hrTransfer.TRANSFER_NO);
        params.put("EMP_NO", hrTransfer.EMP_NO);
        params.put("OLDJOBTITLE", hrTransfer.OLDJOBTITLE);
        params.put("OLD_COMPANY_NO", hrTransfer.OLD_COMPANY_NO);

        params.put("NEW_ATTN_POL_NO", hrTransfer.NEW_ATTN_POL_NO);
        params.put("NEWJOBTITLE", hrTransfer.NEWJOBTITLE);
        params.put("OLD_BUNO", hrTransfer.OLD_BUNO);
        params.put("NEW_BUNO", hrTransfer.NEW_BUNO);
        params.put("SS_CREATED_ON", hrTransfer.SS_CREATED_ON);
        params.put("SS_OG_NO", hrTransfer.SS_OG_NO);
        params.put("SS_MODIFIER", hrTransfer.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", hrTransfer.SS_MODIFIED_ON);
        params.put("TRANSFER_TYPE", hrTransfer.TRANSFER_TYPE);
        params.put("TRANSFER_DATE", hrTransfer.TRANSFER_DATE);
        params.put("NEW_BASIC", hrTransfer.NEW_BASIC);
        params.put("OLD_BASIC", hrTransfer.OLD_BASIC);
        params.put("SS_CREATOR", hrTransfer.SS_CREATOR);
        params.put("PS_NODE_ID", hrTransfer.PS_NODE_ID);

        params.put("REMARKS", hrTransfer.REMARKS);

        params.put("OLD_JOBTITLE_DATE", hrTransfer.OLD_JOBTITLE_DATE);
        params.put("APPROVED_BY", hrTransfer.APPROVED_BY);
        params.put("OLD_DEFAULT_SHIFT_NO", hrTransfer.OLD_DEFAULT_SHIFT_NO);

        params.put("NEW_DEFAULT_SHIFT_NO", hrTransfer.NEW_DEFAULT_SHIFT_NO);
        params.put("OLD_ATTN_POL_NO", hrTransfer.OLD_ATTN_POL_NO);
        params.put("NEXT_TRANSFER_DATE", hrTransfer.NEXT_TRANSFER_DATE);

        params.put("OLD_EMP_TYPE", hrTransfer.OLD_EMP_TYPE);
        params.put("NEW_EMP_TYPE", hrTransfer.NEW_EMP_TYPE);
        params.put("OLD_STEP_NO", hrTransfer.OLD_STEP_NO);
        params.put("NEW_STEP_NO", hrTransfer.NEW_STEP_NO);
        params.put("OLD_GROSS", hrTransfer.OLD_GROSS);

        params.put("NEW_GROSS", hrTransfer.NEW_GROSS);
        params.put("OLD_SCALE_NO", hrTransfer.OLD_SCALE_NO);
        params.put("NEW_SCALE_NO", hrTransfer.NEW_SCALE_NO);

        params.put("COMPANY_NO", hrTransfer.COMPANY_NO);
        params.put("BASIC", hrTransfer.BASIC);
        params.put("SPECIAL_BASIC", hrTransfer.SPECIAL_BASIC);

        params.put("INCREMENT_ELEMENT1", hrTransfer.INCREMENT_ELEMENT1);
        params.put("INCR_AMT", hrTransfer.INCR_AMT);
        params.put("OLD_COMPANY_NO ", hrTransfer.OLD_COMPANY_NO);

        params.put("NEW_COMPANY_NO", hrTransfer.NEW_COMPANY_NO);
        params.put("OLD_LINE_NO", hrTransfer.OLD_LINE_NO);
        params.put("NEW_LINE_NO", hrTransfer.NEW_LINE_NO);

        params.put("NEXT_INC_DATE", hrTransfer.NEXT_INC_DATE);
        params.put("ACTUAL_INCR_ON", hrTransfer.ACTUAL_INCR_ON);
        params.put("OLD_JOBTYPE_NO", hrTransfer.OLD_JOBTYPE_NO);

        params.put("NEXT_INC_DATE", hrTransfer.NEXT_INC_DATE);
        params.put("NEW_JOBTYPE_NO", hrTransfer.NEW_JOBTYPE_NO);
        //params.put("OLD_JOBTYPE_NO", hrTransfer.OLD_JOBTYPE_NO);
        // postType.POST_NO = String.valueOf(keyDao.getPk("AC_POST"));
        params.put("OLD_LINE_NAME", hrTransfer.OLD_LINE_NAME);
        params.put("JOBTITLE_DATE", hrTransfer.JOBTITLE_DATE);
        params.put("OLD_GRADE", hrTransfer.OLD_GRADE);
        params.put("NEW_EMP_TYPE_NAME", hrTransfer.NEW_EMP_TYPE_NAME);
        params.put("OLD_EMP_TYPE_NAME", hrTransfer.OLD_EMP_TYPE_NAME);
        params.put("OLD_COMPANY_NAME", hrTransfer.OLD_COMPANY_NAME);
        params.put("NEW_LINE_NAME", hrTransfer.NEW_LINE_NAME);
        params.put("NEW_GRADE", hrTransfer.NEW_GRADE);
        params.put("NEW_COMPANY_NAME", hrTransfer.NEW_COMPANY_NAME);
        params.put("NEW_BU_NO", hrTransfer.NEW_BU_NO);
        params.put("NEW_BU_NAME", hrTransfer.NEW_BU_NAME);
        params.put("NEW_SHIFT_ID", hrTransfer.NEW_SHIFT_ID);
        params.put("NEW_JOBTITLE", hrTransfer.NEW_JOBTITLE);

        if (hrTransfer.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            // hrTransfer.TRANSFER_NO = keyDao.getPk("HR_TRANSFER");
            params.put("TRANSFER_NO", hrTransfer.TRANSFER_NO);
            sql.append("  INSERT INTO HR_TRANSFER (TRANSFER_NO,");
            sql.append("  EMP_NO,");
            sql.append("  OLDJOBTITLE,");
            sql.append("  NEWJOBTITLE,");
            sql.append("  OLD_BUNO,");
            sql.append("  NEW_BUNO,");

            sql.append("  TRANSFER_TYPE,");
            sql.append("  TRANSFER_DATE,");
            sql.append("  NEW_BASIC,");
            sql.append("  OLD_BASIC,");
            sql.append("  REMARKS,");
            sql.append("  OLD_JOBTITLE_DATE,");
            sql.append("  APPROVED_BY,");
            sql.append("  OLD_DEFAULT_SHIFT_NO,");
            sql.append("  NEW_DEFAULT_SHIFT_NO,");
            sql.append("  OLD_ATTN_POL_NO,");
            sql.append("  NEW_ATTN_POL_NO,");
            sql.append("  NEXT_TRANSFER_DATE,");
            sql.append("  OLD_EMP_TYPE,");
            sql.append("  NEW_EMP_TYPE,");
            sql.append("  OLD_STEP_NO,");
            sql.append("  NEW_STEP_NO,");
            sql.append("  OLD_GROSS,");
            sql.append("  NEW_GROSS,");
            sql.append("  OLD_SCALE_NO,");
            sql.append("  NEW_SCALE_NO,");
            sql.append("  BASIC,");
            sql.append("SPECIAL_BASIC,");
            sql.append("INCREMENT_ELEMENT1,");
            sql.append("INCR_AMT,");
            sql.append("OLD_COMPANY_NO,");
            sql.append("NEW_COMPANY_NO,");
            sql.append("OLD_LINE_NO,");
            sql.append("NEW_LINE_NO,");
            sql.append("NEXT_INC_DATE,");
            sql.append("ACTUAL_INCR_ON,");
            sql.append("OLD_JOBTYPE_NO,");
            sql.append("NEW_JOBTYPE_NO,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:TRANSFER_NO,");
            sql.append(" :EMP_NO,");
            sql.append("  :OLDJOBTITLE,");
            sql.append("  :NEWJOBTITLE,");
            sql.append("  :OLD_BUNO,");
            sql.append("  :NEW_BUNO,");

            sql.append("  :TRANSFER_TYPE,");
            sql.append("  :TRANSFER_DATE,");
            sql.append("  :NEW_BASIC,");
            sql.append("  :OLD_BASIC,");
            sql.append("  :REMARKS,");
            sql.append("  :OLD_JOBTITLE_DATE,");
            sql.append("  :APPROVED_BY,");
            sql.append("  :OLD_DEFAULT_SHIFT_NO,");
            sql.append("  :NEW_DEFAULT_SHIFT_NO,");
            sql.append("  :OLD_ATTN_POL_NO,");
            sql.append("  :NEW_ATTN_POL_NO,");
            sql.append("  :NEXT_TRANSFER_DATE,");
            sql.append("  :OLD_EMP_TYPE,");
            sql.append("  :NEW_EMP_TYPE,");
            sql.append("  :OLD_STEP_NO,");
            sql.append("  :NEW_STEP_NO,");
            sql.append("  :OLD_GROSS,");
            sql.append("  :NEW_GROSS,");
            sql.append("  :OLD_SCALE_NO,");
            sql.append("  :NEW_SCALE_NO,");
            sql.append("  :BASIC,");
            sql.append(":SPECIAL_BASIC,");
            sql.append(":INCREMENT_ELEMENT1,");
            sql.append(":INCR_AMT,");
            sql.append(":OLD_COMPANY_NO,");
            sql.append(":NEW_COMPANY_NO,");
            sql.append(":OLD_LINE_NO,");
            sql.append(":NEW_LINE_NO,");
            sql.append(":NEXT_INC_DATE,");
            sql.append(":ACTUAL_INCR_ON,");
            sql.append(":OLD_JOBTYPE_NO,");
            sql.append(":NEW_JOBTYPE_NO,");
            sql.append(" :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" :SS_OG_NO,");
            sql.append(" :COMPANY_NO)");
            db.update(sql.toString(), params);
            hrTransfer.SQL_STATE = KEY.SQL_UPDATE;

        }

        return hrTransfer;

    }

    @Override
    public Map getValidationIncrRecord(HrTransfer data) {

        Map<String, Object> param = new HashMap();

        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
        param.put("P_INCR_AMT", data.INCR_AMT);
        param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
        param.put("P_JOIN_DATE", data.JOIN_DATE);
        param.put("P_SCALE_NO", data.SCALE_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_NEW_SCALE_NO", data.NEW_SCALE_NO);
        param.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);

        param.put("P_NEW_GROSS", null);
        param.put("P_NEW_BASIC", null);

        Map result = spRepo.callProcedure(null, "PS_HR1136_SET_INCR_RECORD", param);

        return result;

    }

    @Override
    public HrTransfer processDelete(HrTransfer data) {

        Map<String, Object> param = new HashMap();

        param.put("P_TRANSFER_NO", data.TRANSFER_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_OLDJOBTITLE", data.OLD_JOBTITLE_NO);
        param.put("P_OLD_EMP_TYPE", data.OLD_EMP_TYPE);
        param.put("P_OLD_BUNO", data.OLD_BU_NO);
        param.put("P_OLD_ATTN_POL_NO", data.OLD_ATTN_POL_NO);
        param.put("P_OLD_DEFAULT_SHIFT_NO", data.OLD_DEFAULT_SHIFT_NO);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);
        param.put("P_OLD_STEP_NO", data.OLD_STEP_NO);
        param.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);
        param.put("P_OLD_COMPANY_NO", data.OLD_COMPANY_NO);
        param.put("P_OLD_LINE_NO", data.OLD_LINE_NO);
        //  param.put("P_OLD_JOBTYPE_NO", data.OLD_JOBTYPE_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1136_MASTER_DELETE", param);
        data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
        data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

        return data;
    }

    //  KeyDao keyDao;
    @Override
    public HR136Dto saveProcessTransfer(HR136Dto master) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", master.EMP_NO);
        param.put("P_REPORTING_TO", master.REPORTING_TO);
        param.put("P_REPORTING", master.REPORTING);
        // param.put("P_TRANSFER_NO", master.pickNo());
        param.put("P_TRANSFER_NO", master.TRANSFER_NO);
        param.put("P_TRANSFER_DATE", master.TRANSFER_DATE);
        param.put("P_NEW_BUNO", master.NEW_BU_NO);
        param.put("P_OLD_BUNO", master.OLD_BU_NO);
        param.put("P_NEWJOBTITLE", master.NEW_JOBTITLE_NO);
        param.put("P_OLDJOBTITLE", master.OLD_JOBTITLE_NO);
        param.put("P_NEXT_INC_DATE", master.NEXT_INC_DATE);
        param.put("P_NEW_LINE_NO", master.NEW_LINE_NO);
        param.put("P_OLD_LINE_NO", master.OLD_LINE_NO);
        param.put("P_NEW_COMPANY_NO", master.NEW_COMPANY_NO);
        param.put("P_OLD_COMPANY_NO", master.OLD_COMPANY_NO);
        param.put("P_OLD_LINE_NO", master.OLD_LINE_NO);
        param.put("P_NEW_ATTN_POL_NO", master.NEW_ATTN_POL_NO);
        param.put("P_NEW_SCALE_NO", master.NEW_SCALE_NO);
        param.put("P_OLD_SCALE_NO", master.OLD_SCALE_NO);
        param.put("P_NEW_STEP_NO", master.NEWSTEP_NO);
        param.put("P_OLD_STEP_NO", master.OLD_STEP_NO);
        param.put("P_NEW_EMP_TYPE", master.NEW_EMP_TYPE);
        param.put("P_NEW_DEFAULT_SHIFT_NO", master.NEW_SHIFT_NO);
        param.put("P_OLD_DEFAULT_SHIFT_NO", master.OLD_SHIFT_NO);
        param.put("P_NEW_BASIC", master.NEW_BASIC);
        param.put("P_NEW_GROSS", master.NEW_GROSS);
        param.put("P_INCREMENT_ELEMENT1", master.INCREMENT_ELEMENT1);
        param.put("P_CREATE_PAYROLL", master.CREATE_PAYROLL);

//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
        Map result01 = spRepo.callProcedure(null, "PS_HR_1136_SAVE_MASTER", param);
        master.OUT_STATUS = ParserUtils.getLong(result01, "P_OUT_STATUS");
        master.OUT_MSG = ParserUtils.getString(result01, "P_OUT_MSG");

        return master;
    }

    @Override
    public HrTransfer runPostProc(HrTransfer data) {
        
        Map<String, Object> params = new HashMap();
        
        params.put("P_EMP_NO", data.EMP_NO);
        params.put("P_REPORTING_TO", data.REPORTING_TO);
        params.put("P_REPORTING", data.REPORTING);
        params.put("P_TRANSFER_NO", data.TRANSFER_NO);
        params.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        params.put("P_NEW_BUNO", data.NEW_BU_NO);
        params.put("P_OLD_BUNO", data.OLD_BU_NO);
        params.put("P_NEWJOBTITLE", data.NEW_JOBTITLE_NO);
        params.put("P_OLDJOBTITLE", data.OLD_JOBTITLE_NO);
        params.put("P_NEXT_INC_DATE", data.NEXT_INC_DATE);
        params.put("P_NEW_LINE_NO", data.NEW_LINE_NO);
        params.put("P_OLD_LINE_NO", data.OLD_LINE_NO);
        params.put("P_NEW_COMPANY_NO", data.NEW_COMPANY_NO);
        params.put("P_OLD_COMPANY_NO", data.OLD_COMPANY_NO);
        params.put("P_OLD_LINE_NO", data.OLD_LINE_NO);
        params.put("P_NEW_ATTN_POL_NO", data.NEW_ATTN_POL_NO);
        params.put("P_NEW_SCALE_NO", data.NEW_SCALE_NO);
        params.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);
        params.put("P_NEW_STEP_NO", data.NEWSTEP_NO);
        params.put("P_OLD_STEP_NO", data.OLD_STEP_NO);
        params.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
        params.put("P_NEW_DEFAULT_SHIFT_NO", data.NEW_SHIFT_NO);
        params.put("P_OLD_DEFAULT_SHIFT_NO", data.OLD_SHIFT_NO);
        params.put("P_NEW_BASIC", data.NEW_BASIC);
        params.put("P_NEW_GROSS", data.NEW_GROSS);
        params.put("P_INCREMENT_ELEMENT1", data.INCREMENT_ELEMENT1);
        params.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
        
        params.forEach((k,v)-> System.out.println(k +" : "+ v));

        Map res = spRepo.callProcedure(null, "PS_HR_1136_SAVE_MASTER", params);
        data.OUT_STATUS = ParserUtils.getLong(res, "P_OUT_STATUS");
        data.OUT_MSG = ParserUtils.getString(res, "P_OUT_MSG");

        return data;
    }
}
