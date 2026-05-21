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
import com.pridesyserp.hr.dao.HR1010Dao;
import com.pridesyserp.hr.jpa.entity.HrLeavepol;
import com.pridesyserp.hr.jpa.repo.HrLeavepolRepo;
import java.sql.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1010 Policies
 */
@Repository
public class HR1010DaoOrcl implements HR1010Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrLeavepolRepo leavePolRepo;
    
    @Autowired
    HrLeavepolRepo dtlPolRepo;

    @Autowired
    public HR1010DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<HrLeavepol> processApplyRule(List<HrLeavepol> dataList) {
    	
    	

        for (HrLeavepol hrLeavepol : dataList) {
            Map<String, Object> pram_01 = new HashMap();
            pram_01.put("P_JOBTITLE_NO", hrLeavepol.JOBTITLE_NO);
            pram_01.put("P_LEAVE_NO", hrLeavepol.LEAVE_NO);
            pram_01.put("P_PERIOD_NO", hrLeavepol.PERIOD_NO);
            pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
            pram_01.put("G_USER_NO", auth.getUserNo());

            Map result01 = spRepo.callFunctionMap("FG_HR1027_LEAVEPOL_LIST", pram_01);

            Long leavePoolNo01 = ParserUtils.getLong(result01, "LEAVEPOL_NO");

            if (hrLeavepol.CHK == 1) {

                if (result01 != null) {
                    dtlPolRepo.deleteHrLeavepol(leavePoolNo01);
                } else {
                    hrLeavepol.OLD_MAX_DURATION = -1L;
                }

                modelService.bindAccessInfoWithNoWhenInsert(hrLeavepol);
                modelService.save(leavePolRepo, hrLeavepol);

                if (hrLeavepol.LEAVE_TYPE == "N" || hrLeavepol.LEAVE_TYPE == "A" || hrLeavepol.LEAVE_TYPE == "C"
                        && hrLeavepol.OLD_MAX_DURATION >= 0 && hrLeavepol.OLD_MAX_DURATION != hrLeavepol.MAX_DURATION) {

                    Map<String, Object> param = new HashMap();
                    pram_01.put("P_JOBTITLE_NO", hrLeavepol.JOBTITLE_NO);
                    pram_01.put("P_PERIOD_NO", hrLeavepol.PERIOD_NO);
                    pram_01.put("P_LEAVE_NO", hrLeavepol.LEAVEPOL_NO);
                    pram_01.put("P_NEW_BAL_HOUR", hrLeavepol.MAX_DURATION);
                    pram_01.put("P_OLD_BAL_HOUR", hrLeavepol.OLD_MAX_DURATION);
                    pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
                    pram_01.put("G_USER_NO", auth.getUserNo());

                    spRepo.callProcedure("PS_HR1010_UPDATE_OPEN_BAL", param);

                }

            } else {

                // SHOW MESSAGE('Only one rule is applicable in a business period for a specific jobtitle')
                hrLeavepol.MSG = "Only one rule is applicable in a business period for a specific jobtitle";
            }

        }

        return dataList;

    }

    @Override
    public void processApply(HrLeavepol hrLeavepol) {

        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_JOBTITLE_NO", hrLeavepol.JOBTITLE_NO);
        pram_01.put("P_LEAVE_NO", hrLeavepol.LEAVE_NO);
        pram_01.put("P_PERIOD_NO", hrLeavepol.PERIOD_NO);
        pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
        pram_01.put("G_USER_NO", auth.getUserNo());

        Map result01 = spRepo.callFunctionMap("FG_HR1027_LEAVEPOL_LIST", pram_01);

        Long leavePoolNo01 = ParserUtils.getLong(result01, "LEAVEPOL_NO");

        if (hrLeavepol.CHK == 1) {

            if (result01 != null) {
                dtlPolRepo.delete(leavePoolNo01);
            } else {
                hrLeavepol.OLD_MAX_DURATION = -1L;
            }

            modelService.bindAccessInfoWithNoWhenInsert(hrLeavepol);
            modelService.save(leavePolRepo, hrLeavepol);

            if (hrLeavepol.LEAVE_TYPE == "N" || hrLeavepol.LEAVE_TYPE == "A" || hrLeavepol.LEAVE_TYPE == "C"
                    && hrLeavepol.OLD_MAX_DURATION >= 0 && hrLeavepol.OLD_MAX_DURATION != hrLeavepol.MAX_DURATION) {

                Map<String, Object> param = new HashMap();
                pram_01.put("P_JOBTITLE_NO", hrLeavepol.JOBTITLE_NO);
                pram_01.put("P_PERIOD_NO", hrLeavepol.PERIOD_NO);
                pram_01.put("P_LEAVE_NO", hrLeavepol.LEAVEPOL_NO);
                pram_01.put("P_NEW_BAL_HOUR", hrLeavepol.MAX_DURATION);
                pram_01.put("P_OLD_BAL_HOUR", hrLeavepol.OLD_MAX_DURATION);
                pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
                pram_01.put("G_USER_NO", auth.getUserNo());

                spRepo.callProcedure("PS_HR1010_UPDATE_OPEN_BAL", param);

            }

        } else {

            // SHOW MESSAGE('Only one rule is applicable in a business period for a specific jobtitle')
            hrLeavepol.MSG = "Only one rule is applicable in a business period for a specific jobtitle";
        }

    }
    
  @Override
    public Map saveTempAttnMatch(Map<String, Object> data) {
        Map result;
        List tempAttn = (List<Map<String, Object>>) data.get("data");
        Map<String, Object> map = new HashMap();
        for (Iterator it = tempAttn.iterator(); it.hasNext();) {
            Map<String, Object> object = (Map<String, Object>) it.next();
            map = ParserUtils.mapCheckedNull(object);
            Date attnDate = ParserUtils.getDate(map, "P_ATTN_DATE");
            String endDate = ParserUtils.getString(map, "P_CARD_NO");
            String machineId = ParserUtils.getString(map, "P_MACHINE_ID");
            String msg = ParserUtils.getString(map, "P_MSG");
            
            Map<String, Object> param = new HashMap();
            param.put("P_ATTN_DATE", attnDate);
            param.put("P_CARD_NO", endDate);
            
            param.put("P_MACHINE_ID", machineId);
            param.put("P_MSG", msg);
            
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            
            result = spRepo.callProcedure("PS_HR1141_ATTN_TEMPATTN_MACH", param);
            // return result;
        }
        return data;
    }
}
