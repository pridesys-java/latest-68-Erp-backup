/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1290Dao;
import com.pridesyserp.hr.dto.HR1290Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionIncrement;
import com.pridesyserp.hr.jpa.entity.HrPensionIncrementSch;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1290DaoOrcl implements HR1290Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1290DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public HR1290Dto update(HR1290Dto data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("PPO_NO" ,data.PPO_NO);
        params.put("PPO_ID" ,data.PPO_ID);
        params.put("EMP_NO" ,data.EMP_NO);
        params.put("PENSIONER" ,data.PENSIONER);
        params.put("RELATIONSHIP_NO" ,data.RELATIONSHIP_NO);
        params.put("DOB" ,data.DOB);
        params.put("RELIGION" ,data.RELIGION);
        params.put("GENDER" ,data.GENDER);
        params.put("NID" ,data.NID);
        params.put("CONTACT_NO" ,data.CONTACT_NO);
        params.put("SALARY_BANK_ACC_NO" ,data.SALARY_BANK_ACC_NO);
        params.put("SALARY_BANK_ACC_NAME" ,data.SALARY_BANK_ACC_NAME);
        params.put("EFFECTIVE_DATE" ,data.EFFECTIVE_DATE);
        params.put("END_DATE" ,data.END_DATE);
        params.put("ACTIVE_STAT" ,data.ACTIVE_STAT);
        params.put("PENSION_PCT" ,data.PENSION_PCT);
        params.put("PENSION_BASIC" ,data.PENSION_BASIC);
        params.put("CURRENT_BASIC" ,data.CURRENT_BASIC);
        params.put("PEN_PAYROLL_CATEGORY_NO" ,data.PEN_PAYROLL_CATEGORY_NO);
        params.put("PENSIONER_TYPE" ,data.PENSIONER_TYPE);
        params.put("PRESENT_ADDRESS" ,data.PRESENT_ADDRESS);
        params.put("PERMANENT_ADDRESS" ,data.PERMANENT_ADDRESS);
        params.put("PENSION_BANK_NO" ,data.PENSION_BANK_NO);
        params.put("PENSION_BANK_BRANCH_NO" ,data.PENSION_BANK_BRANCH_NO);
        params.put("LAST_SAL_DATE" ,data.LAST_SAL_DATE);
        params.put("PENSION_EMP_NO" ,data.PENSION_EMP_NO);
        params.put("BANK_ACC_NO" ,data.BANK_ACC_NO);
        params.put("BANK_BRANCH_DISTRICT" ,data.BANK_BRANCH_DISTRICT);
        params.put("BANK_CODE" ,data.BANK_CODE);
        params.put("BANK_NAME" ,data.BANK_NAME);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("SS_CREATOR" ,data.SS_CREATOR);
        params.put("SS_CREATED_ON" ,data.SS_CREATED_ON);
        params.put("BRANCH_CODE" ,data.BRANCH_CODE);
        params.put("BRANCH_NAME" ,data.BRANCH_NAME);
        params.put("COMPANY_NAME" ,data.COMPANY_NAME);
        params.put("GENDER_NAME" ,data.GENDER_NAME);
        params.put("RELATIONSHIP" ,data.RELATIONSHIP);
        params.put("RELIGION_NO" ,data.RELIGION_NO);
        params.put("ROUTING_NO" ,data.ROUTING_NO);
        
        params.put("PENSION_INCREMENT_NO" ,data.PENSION_INCREMENT_NO);
        params.put("INCREMENT_DATE" ,data.INCREMENT_DATE);
        params.put("INCREMENT_TYPE" ,data.INCREMENT_TYPE);
        params.put("NEW_BASIC" ,data.NEW_BASIC);
        params.put("OLD_GROSS" ,data.OLD_GROSS);
        params.put("NEW_GROSS" ,data.NEW_GROSS);
        params.put("INCR_AMT" ,data.INCR_AMT);
        params.put("INCR_ON" ,data.INCR_ON);
        params.put("INCR_PER" ,data.INCR_PER);
        params.put("PENSION_PAYROLL_NO" ,data.PENSION_PAYROLL_NO);
        params.put("REMARKS" ,data.REMARKS);
       
        StringBuilder sqldtl = new StringBuilder();
        StringBuilder sqldtl2 = new StringBuilder();
        StringBuilder sqldtl3 = new StringBuilder();
        StringBuilder sqldtl4 = new StringBuilder();
        StringBuilder sqldtl5 = new StringBuilder();
        
        
                sqldtl.append("UPDATE BMS.HR_PENSION_PAYMENT_ORDER " +
                        " SET    PPO_ID                = :PPO_ID, " +
                        "       PENSIONER                = :PENSIONER, " +
                        "       EMP_NO         = :EMP_NO, " +
                        "       RELATIONSHIP_NO       = :RELATIONSHIP_NO, " +
                        "       DOB           = :DOB, " +
                        "       RELIGION          = :RELIGION, " +
                        "       GENDER          = :GENDER, " +
                        "       NID     = :NID, " +
                        "       CONTACT_NO                = :CONTACT_NO, " +
                        "       PENSION_BANK_NO           = :PENSION_BANK_NO, " +
                        "       PENSION_BANK_BRANCH_NO                  = :PENSION_BANK_BRANCH_NO, " +
                        "       SALARY_BANK_ACC_NO              = :SALARY_BANK_ACC_NO, " +
                        "       SALARY_BANK_ACC_NAME           = :SALARY_BANK_ACC_NAME, " +
                        "       EFFECTIVE_DATE             = :EFFECTIVE_DATE, " +
                        "       END_DATE         = :END_DATE, " +
                        "       ACTIVE_STAT         = :ACTIVE_STAT, " +
                        "       COMPANY_NO        = :COMPANY_NO, " +
                        "       PENSION_PCT     = :PENSION_PCT, " +
                        "       PENSION_BASIC         = :PENSION_BASIC, " +
                        "       CURRENT_BASIC               = :CURRENT_BASIC, " +
                        "       PEN_PAYROLL_CATEGORY_NO               = :PEN_PAYROLL_CATEGORY_NO, " +
                        
                        "       SS_CREATOR                = :SS_CREATOR, " +
                        "       SS_MODIFIER               = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON            = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS') " +
                        
                        "       WHERE  PPO_NO       = :PPO_NO " );
             db.update(sqldtl.toString(), params);
             
             
             sqldtl2.append("UPDATE BMS.HR_PEN_PAYROLL_CATEGORY " +
                        " SET    EFFECTIVE_DATE           = :EFFECTIVE_DATE, " +
                        "       CATEGORY_ID               = :CATEGORY_ID, " +
                        "       SS_CREATOR                = :SS_CREATOR, " +
                        "       SS_MODIFIER               = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON            = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       CATEGORY_NAME             = :CATEGORY_NAME " +
                        " WHERE  PEN_PAYROLL_CATEGORY_NO            = :PEN_PAYROLL_CATEGORY_NO " );
             db.update(sqldtl2.toString(), params);
    
             
             sqldtl3.append("UPDATE BMS.HR_PENSION_BANK " +
                        " SET    BANK_NAME                = :BANK_NAME, " +
                        "       BANK_CODE                 = :BANK_CODE, " +
                        "       SS_CREATOR                = :SS_CREATOR, " +
                        "       SS_MODIFIER               = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON            = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       BANK_ACC_NO               = :BANK_ACC_NO " +
                        " WHERE  PENSION_BANK_NO          = :PENSION_BANK_NO " );
             db.update(sqldtl3.toString(), params);
    
    
             sqldtl4.append("UPDATE BMS.HR_PENSION_BANK_BRANCH " +
                        " SET    BRANCH_NAME            = :BRANCH_NAME, " +
                        "       BRANCH_CODE             = :BRANCH_CODE, " +
                        "       DISTRICT                = :DISTRICT, " +
                        "       SS_CREATOR              = :SS_CREATOR, " +
                        "       SS_MODIFIER             = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON          = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       ROUTING_NO              = :ROUTING_NO " +
                        " WHERE  PENSION_BANK_BRANCH_NO            = :PENSION_BANK_BRANCH_NO " );
             db.update(sqldtl4.toString(), params);
             
             
             sqldtl5.append("UPDATE BMS.HR_PENSION_INCREMENT " +
                        " SET    INCREMENT_DATE       = :INCREMENT_DATE, " +
                        "       INCREMENT_TYPE        = :INCREMENT_TYPE, " +
                        "       NEW_BASIC             = :NEW_BASIC, " +
                        "      NEW_GROSS              = :NEW_GROSS, " +
                        "       INCR_AMT              = :INCR_AMT, " +
                        "       INCR_ON               = :INCR_ON, " +
                        "      INCR_PER               = :INCR_PER, " +
                        "       PENSION_PAYROLL_NO    = :PENSION_PAYROLL_NO, " +
                        "       REMARKS               = :REMARKS, " +
                        "       SS_CREATOR            = :SS_CREATOR, " +
                        "       SS_MODIFIER           = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON        = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       OLD_GROSS             = :OLD_GROSS " +
                        " WHERE  PENSION_INCREMENT_NO = :PENSION_INCREMENT_NO " );
             db.update(sqldtl5.toString(), params);
             
             
             
    return data;
    
  }
    
    @Override
    public HrPensionIncrementSch updateHrPensionIncrementSch(HrPensionIncrementSch data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("PENSION_INCREMENT_SCH_NO" ,data.PENSION_INCREMENT_SCH_NO);
        params.put("INCREMENT_DATE" ,data.INCREMENT_DATE);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("INCREMENT_TYPE" ,data.INCREMENT_TYPE);
        params.put("INCR_AMT" ,data.INCR_AMT);
        params.put("INCR_ON" ,data.INCR_ON);
        params.put("INCR_PER" ,data.INCR_PER);
        params.put("REMARKS" ,data.REMARKS);
        params.put("COMPANY_NO" ,data.COMPANY_NO);
        String sqldtl = " UPDATE BMS.HR_PENSION_INCREMENT_SCH  "
                + "  SET    INCREMENT_DATE    =:INCREMENT_DATE, "
                + "         SS_MODIFIER   =:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         INCREMENT_TYPE      =:INCREMENT_TYPE, "
                + "         INCR_AMT          =:INCR_AMT, "
                + "         INCR_ON      =:INCR_ON, "
                + "         INCR_PER          =:INCR_PER, "
                + "         COMPANY_NO    =:COMPANY_NO, "
                + "         REMARKS=:REMARKS "
                + " WHERE PENSION_INCREMENT_SCH_NO=:PENSION_INCREMENT_SCH_NO ";
            db.update(sqldtl, params);
        return  data;
    
    }
    
    @Override
    public boolean deleteHrPensionIncrement(HrPensionIncrement data){
        Map<String,Object> params = new HashMap<>();
        params.put("P_PENSION_INCREMENT_NO", data.PENSION_INCREMENT_NO);
//        params.put("COMPANY_NO", data.COMPANY_NO);
//        String sqlMst = "DELETE FROM HR_PENSION_INCREMENT WHERE PENSION_INCREMENT_NO=:PENSION_INCREMENT_NO AND COMPANY_NO=:COMPANY_NO";
        Map<String,Object> result = new HashMap<>();
        try {
            result =spRepo.callProcedure(null, "PS_HR1290_PEN_INCREMENT_DEL", params);
            return (result.get("P_OUT_CODE").toString().equalsIgnoreCase("001"));
//        db.update(sqlMst, params);
        } catch (Exception e){
            return false;
        }
    };
    
    @Override
    public Map pensionIncrementDel(HR1290Dto data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PENSION_INCREMENT_NO", data.PENSION_INCREMENT_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1290_PEN_INCREMENT_DEL", param);
        return result;

    }
    
    
    @Override
    public Map pensionIncrementProcess(HR1290Dto data) {

        Map<String, Object> params = new HashMap();
        params.put("P_PPO_NO", data.PPO_NO);
        params.put("P_INCREMENT_TYPE", data.P_INCREMENT_TYPE);
        params.put("P_INCREMENT_DATE", data.P_INCREMENT_DATE);
        params.put("P_PCTON", data.P_PCTON);
        params.put("P_PCT", data.P_PCT);
        params.put("P_FIXED_AMT", data.P_FIXED_AMT);
        params.put("P_CURR_BASIC", data.P_CURR_BASIC);
        params.put("P_INCREMENT_REMARKS", data.P_INCREMENT_REMARKS);
        
        

        Map result = spRepo.callProcedure(null, "PS_HR1290_PEN_INCREMENT_PROCESS", params,true);
         if(result == null)
             System.out.println("Process not done for all");

        return result;

    }
    
    
    
    
    
    
    
    
    
}