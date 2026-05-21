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
import com.pridesyserp.hr.dao.HR1129Dao;
import com.pridesyserp.hr.dto.HR136Dto;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1129 Promotion(Mahmud)
 */
@Repository
public class HR1129DaoOrcl implements HR1129Dao {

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
    public HR1129DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public HR136Dto saveTransfer(HR136Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_REPORTING_TO", data.REPORTING_TO);
        param.put("P_NEW_REPORTING_TO", data.NEW_REPORTING_TO);
        param.put("P_TRANSFER_NO", data.TRANSFER_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_ELEMENT_NO", data.ELEMENT_NO);
        param.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
        param.put("P_NEW_JOBTITLE", data.NEW_JOBTITLE);
        param.put("P_SCALE_NO", data.SCALE_NO);
        param.put("P_STEP_NO", data.STEP_NO);
        param.put("P_NEW_BUNO", data.NEW_BUNO);
        param.put("P_NEW_BASIC", data.NEW_BASIC);
        param.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
        param.put("P_GROSS", data.GROSS);
        param.put("P_ELEMENT", data.ELEMENT);
        param.put("P_NEW_ATTN_POL_NO", data.NEW_ATTN_POL_NO);
        param.put("P_NEW_DEFAULT_SHIFT_NO", data.NEW_DEFAULT_SHIFT_NO);
        param.put("P_NEWJOBTITLE", data.NEWJOBTITLE);
        param.put("P_OLDJOBTITLE", data.OLDJOBTITLE);
        param.put("P_NEWSCALE_NO", data.NEWSCALE_NO);
        param.put("P_OLDSCALE_NO", data.OLDSCALE_NO);
        param.put("P_NEWSTEP_NO", data.NEWSTEP_NO);
        param.put("P_OLDSTEP_NO", data.OLDSTEP_NO);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_HR1129_SAVE_MASTER", param);

        data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
        data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");

        return data;

    }

    //need
    @Override
    public void processDeleteTransfer(HrTransfer data) {

        Map<String, Object> param = new HashMap();

        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_TRANSFER_NO", data.TRANSFER_NO);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_OLD_JOBTITLE", data.OLD_JOBTITLE);
        param.put("P_OLD_BUNO", data.OLD_BUNO);
        param.put("P_OLD_EMP_TYPE", data.OLD_EMP_TYPE);
        param.put("P_OLD_ATTN_POL_NO", data.OLD_ATTN_POL_NO);
        param.put("P_OLD_DEFAULT_SHIFT_NO", data.OLD_DEFAULT_SHIFT_NO);

        param.put("P_OLD_JOBTITLE_DATE", data.OLD_JOBTITLE_DATE);
        param.put("P_OLD_BASIC", data.OLD_BASIC);
        param.put("P_OLD_STEP_NO", data.OLD_STEP_NO);
        param.put("P_OLD_SCALE_NO", data.OLD_SCALE_NO);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure(null, "PS_HR1129_MASTER_DELETE", param);

    }
//need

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

        Map result = spRepo.callProcedure(null, "PS_HR1129_EMP_BASIC_GROSS", param);
        return result;

    }

//need
    @Override
    public HrTransfer processPromotionMass(HrTransfer data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_NEW_ATTN_POL_NO", data.NEW_ATTN_POL_NO);
        param.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
        param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
        param.put("P_NEWJOBTITLE", data.NEWJOBTITLE);
        param.put("P_NEW_BUNO", data.NEW_BUNO);
        param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
        param.put("P_TRANSFER_DATE", data.TRANSFER_DATE);
        param.put("P_NEW_BASIC", data.NEW_BASIC);
        param.put("P_REMARKS", data.REMARKS);
        param.put("P_APPROVED_BY", data.APPROVED_BY);
        param.put("P_NEW_DEFAULT_SHIFT_NO", data.NEW_DEFAULT_SHIFT_NO);
        param.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
        param.put("P_STEP_NO", data.STEP_NO);
        param.put("P_SCALE_NO", data.SCALE_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1129_EMP_PROMOTION_MASS", param);

        data.OUT_MSG = ParserUtils.getString(result, "P_MSG");
        data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");

        return data;

    }

}
