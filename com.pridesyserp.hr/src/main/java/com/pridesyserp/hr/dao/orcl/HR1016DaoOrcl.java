/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1016Dao;
import com.pridesyserp.hr.dto.HR1016Dto;
import com.pridesyserp.hr.jpa.entity.HrEmppayroll;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1016 Employee Wise Payroll
 */
@Repository
public class HR1016DaoOrcl implements HR1016Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    public HR1016DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Override
    public Map processPayrollSetup(HR1016Dto data) {

            Map<String, Object> param = new HashMap();
            param.put("P_SCALE_NO", data.SCALE_NO);
            param.put("P_STEP_NO", data.STEP_NO);
            param.put("P_CHK_COPY", data.CHK_COPY);
            param.put("P_OVERWRITE", data.OVERWRITE);
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_JOBTITLE_DATE", data.JOBTITLE_DATE);
            param.put("P_BU_NO", data.BU_NO);
            param.put("P_EFFECTIVE_DATE", data.EFFECTIVE_DATE);
            param.put("P_EMP_NAME_ID", data.EMP_NAME_ID);
            param.put("P_COMPANY_NO", data.COMPANY_NO);

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            Map result = spRepo.callProcedure(null, "PS_HR1016_PAYROLL_SETUP", param);


        return result;

    }
    
    

    @Override
    public List<HrEmppayroll> getActualAmt(List<HrEmppayroll> masterList) {

        for (HrEmppayroll data : masterList) {

            if (data.AMT == null) {
                data.AMT = 0.00;
            }

            if (data.AMT1 == null) {
                data.AMT1 = 0.00;
            }

            if (data.GROSS == null) {
                data.GROSS = 0.00;
            }

            if (data.GROSS1 == null) {
                data.GROSS1 = 0.00;
            }

            if (data.MAX_AMT == null) {
                data.MAX_AMT = 0.00;
            }

            Map<String, Object> param = new HashMap();
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_GROSS", data.PARAM_GROSS);
            param.put("P_GROSS1", data.GROSS1);
            param.put("P_AMT", data.AMT);
            param.put("P_AMT1", data.AMT1);
            param.put("P_PER", data.PER);
            param.put("P_PERON", data.PERON);
            param.put("P_MAX_AMT", data.MAX_AMT);
            param.put("P_EARNING", data.EARNING);
            param.put("P_EFFECT_TYPE", data.EFFECT_TYPE);

            try {
                data.CNT = spRepo.callFunctionNumber("FG_HR1016_ACTUAL_AMT", param).longValue();
            } catch (Exception e) {
            }

            if (data.GROSS == 1 & data.ACTIVE == 1) {

                data.ACTUAL_AMT = data.CNT;
            } else {
                data.ACTUAL_AMT = 0L;
            }

            // data.V_GROSS_AMT = ParserUtils.getDouble(result);
        }

        return masterList;

    }

    @Override
    public List<HR1016Dto> processEmpPayrollUpdate(List<HR1016Dto> masterList) {

        for (HR1016Dto data : masterList) {

            Map<String, Object> param = new HashMap();
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
            param.put("P_BU_NO", data.BU_NO);
            param.put("P_PAYROLL_DATE", data.PAYROLL_DATE);
            param.put("P_CREATE_PAYROLL", data.CREATE_PAYROLL);
            param.put("P_ELEMENT_NO", data.ELEMENT_NO);
            param.put("P_AMT", data.AMT);
            param.put("P_PER", data.PER);
            param.put("P_PERON", data.PERON);
            param.put("P_PROVISION_MONTH", data.PROVISION_MONTH);
            param.put("P_MAX_AMT", data.MAX_AMT);
            param.put("P_ACTIVE", data.ACTIVE);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            spRepo.callProcedure(null, "PS_HR1016_EMPPAYROLL_UPD_INS", param);

        }

        return masterList;

    }
    
    @Override
    public List<HR1016Dto> processEmpPayrollDtlUpdate(List<HR1016Dto> masterList) {

        for (HR1016Dto data : masterList) {

            Map<String, Object> param = new HashMap();
            param.put("P_EMPPAYROLL_NO", data.EMPPAYROLL_NO);
            param.put("P_ELEMENT_NO", data.ELEMENT_NO);
            param.put("P_AMT", data.AMT);
            param.put("P_PER", data.PER);
            param.put("P_PERON", data.PERON);
            param.put("P_PROVISION_MONTH", data.PROVISION_MONTH);
            param.put("P_MAX_AMT", data.MAX_AMT);
            param.put("P_ACTIVE", data.ACTIVE);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            spRepo.callProcedure(null, "PS_HR1016_PAYROLLDTL_UPD_INS", param);

        }

        return masterList;

    }
    
    @Override
    public Map SalaryBenefit(HR1016Dto data) {

            Map<String, Object> param = new HashMap();
            param.put("P_ELEMENT_NO", data.ELEMENT_NO);
            param.put("P_EMP_NO", data.EMP_NO);
            param.put("P_SAL_BENEFIT_MST_NO", data.P_SAL_BENEFIT_MST_NO);
            param.put("P_SAL_BENEFIT_DTL_NO", data.P_SAL_BENEFIT_DTL_NO);
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            Map result = spRepo.callProcedure(null, "PS_HR1016_SAL_BENIFIT_EMPCOPY", param);


        return result;

    }
    
    @Override
    public Map SalaryBenefitRemove(HR1016Dto data) {

            Map<String, Object> param = new HashMap();
            param.put("P_SAL_BENEFIT_EMP_NO", data.P_SAL_BENEFIT_EMP_NO);
       
            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            Map result = spRepo.callProcedure(null, "PS_HR1016_SAL_BENIFIT_EMPREMOVE", param);


        return result;

    }
    

    @Override
    public String updateBasicAmount(Double amt, Double cashAmt, Long cashRatio, Double chequeamt,
            Long chequeRatio, Long empPayrollNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("AMT", amt);
        params.put("CASH_AMT", cashAmt);
        params.put("CASH_RATIO", cashRatio);
        params.put("CHEQUE_AMT", chequeamt);
        params.put("CHEQUE_RATIO", chequeRatio);
        params.put("EMPPAYROLL_NO", empPayrollNo);
        params.put("SS_MODIFIER", auth.getUserNo());

        sql.append("   UPDATE HR_EMPPAYROLLDTL");
        sql.append("   SET AMT = :AMT,");
        sql.append("  CASH_AMT = :CASH_AMT,");
        sql.append("  CASH_RATIO = :CASH_RATIO,");
        sql.append("  CHEQUE_AMT = :CHEQUE_AMT,");
        sql.append("  CHEQUE_RATIO = :CHEQUE_RATIO,");
        sql.append("   SS_MODIFIER = :SS_MODIFIER,");
        sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
        sql.append("   WHERE EMPPAYROLL_NO = :EMPPAYROLL_NO");
        sql.append("   AND  ELEMENT_NO =1");

        db.update(sql.toString(), params);

        return "";
    }
}
