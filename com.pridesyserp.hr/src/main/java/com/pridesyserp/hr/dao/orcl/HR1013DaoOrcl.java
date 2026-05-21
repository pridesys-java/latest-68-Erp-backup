/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1013Dao;
import com.pridesyserp.hr.dto.HR1013Dto;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 *HR_1013 Leave Application
 */
@Repository
public class HR1013DaoOrcl implements HR1013Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    public HR1013DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
      @Autowired
    SpRepo spRepo;

    @Override
    public  HR1013Dto saveLeaveTran(HR1013Dto leaveTran) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("LEAVETRAN_NO", leaveTran.LEAVETRAN_NO);
        params.put("LEAVE_NO", leaveTran.LEAVE_NO);
        params.put("EMP_NO", leaveTran.EMP_NO);
        params.put("TRAN_DATE", leaveTran.TRAN_DATE);
        params.put("LEAVE_STDATE", leaveTran.LEAVE_STDATE);
        params.put("LEAVE_ENDDATE", leaveTran.LEAVE_ENDDATE);
        params.put("LEAVE_HOUR", leaveTran.LEAVE_HOUR);
        params.put("OBAL_HOUR", leaveTran.OBAL_HOUR);
        params.put("SS_CREATOR", leaveTran.SS_CREATOR);
        params.put("SS_CREATED_ON", leaveTran.SS_CREATED_ON);
        params.put("JOIN_DATE", leaveTran.JOIN_DATE);
        params.put("LEAVE_REASON", leaveTran.LEAVE_REASON);
        params.put("TRAN_TYPE", leaveTran.TRAN_TYPE);
        
        
        params.put("APPLICATION_TO", leaveTran.APPLICATION_TO);
        params.put("FIRSTDAY_HOUR", leaveTran.FIRSTDAY_HOUR);
        params.put("JOBTITLE_NO", leaveTran.JOBTITLE_NO);
        params.put("PERIOD_NO", leaveTran.PERIOD_NO);
        params.put("FORWARD_TO", leaveTran.FORWARD_TO);
        params.put("FORWARD_STEP", leaveTran.FORWARD_STEP);
        params.put("REF_EMP_NO", leaveTran.REF_EMP_NO);
        params.put("LEAVE_ADDRESS1", leaveTran.LEAVE_ADDRESS1);
        params.put("LEAVE_PHONE1", leaveTran.LEAVE_PHONE1);
        params.put("LEAVE_STATION", leaveTran.LEAVE_STATION);
        params.put("APP_STDATE", leaveTran.APP_STDATE);
        params.put("APP_ENDDATE", leaveTran.APP_ENDDATE);
        params.put("APP_LEAVE_HOUR", leaveTran.APP_LEAVE_HOUR);
        
        params.put("COMPANY_NO", leaveTran.COMPANY_NO);
        params.put("ENCASH_FLAG", leaveTran.ENCASH_FLAG);
        params.put("SS_MODIFIER", leaveTran.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", leaveTran.SS_MODIFIED_ON);
         params.put("PS_NODE_ID", leaveTran.PS_NODE_ID);

        if (leaveTran.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            leaveTran.LEAVETRAN_NO = db.queryForObject(" SELECT S_HR_LEAVETRAN.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("LEAVETRAN_NO", leaveTran.LEAVETRAN_NO);
            sql.append("  INSERT INTO HR_LEAVETRAN  (LEAVETRAN_NO,");
            sql.append("  LEAVE_NO,");
            sql.append("  EMP_NO,");
            sql.append("  TRAN_DATE,");
            sql.append("  LEAVE_STDATE,");
            sql.append("  LEAVE_ENDDATE,");
            sql.append("  LEAVE_HOUR,");
            sql.append("  OBAL_HOUR,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  JOIN_DATE,");
            sql.append("  LEAVE_REASON,");
            sql.append("  TRAN_TYPE,");
            sql.append("  APPLICATION_TO,");
            sql.append("  FIRSTDAY_HOUR,");
            sql.append("  JOBTITLE_NO,");
            sql.append("  PERIOD_NO,");
            sql.append("  FORWARD_TO,");
            sql.append("  REF_EMP_NO,");
            sql.append("  LEAVE_ADDRESS1,");
            sql.append("  LEAVE_PHONE1,");
            sql.append("  LEAVE_STATION,");
            sql.append("  APP_STDATE,");            
            sql.append("  APP_ENDDATE,");
            sql.append("  APP_LEAVE_HOUR,");
            sql.append("  COMPANY_NO,");
            sql.append("  ENCASH_FLAG,");         
            sql.append("  FORWARD_STEP)");
            sql.append("  VALUES (:LEAVETRAN_NO,");
          sql.append("  :LEAVE_NO,");
            sql.append("  :EMP_NO,");
            sql.append("  :TRAN_DATE,");
            sql.append("  :LEAVE_STDATE,");
            sql.append("  :LEAVE_ENDDATE,");
            sql.append("  :LEAVE_HOUR,");
            sql.append("  :OBAL_HOUR,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :JOIN_DATE,");
            sql.append("  :LEAVE_REASON,");
            sql.append("  :TRAN_TYPE,");
            sql.append("  :APPLICATION_TO,");
            sql.append("  :FIRSTDAY_HOUR,");
            sql.append("  :JOBTITLE_NO,");
            sql.append("  :PERIOD_NO,");
            sql.append("  :FORWARD_TO,");
            sql.append("  :REF_EMP_NO,");
            sql.append("  :LEAVE_ADDRESS1,");
            sql.append("  :LEAVE_PHONE1,");
            sql.append("  :LEAVE_STATION,");
            sql.append("  :APP_STDATE,");            
            sql.append("  :APP_ENDDATE,");
            sql.append("  :APP_LEAVE_HOUR,");
            sql.append("  :COMPANY_NO,");
            sql.append("  :ENCASH_FLAG,");         
            sql.append("  :FORWARD_STEP)");

            db.update(sql.toString(), params);
            leaveTran.SQL_STATE = KEY.SQL_UPDATE;

        } else if (leaveTran.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE HR_LEAVETRAN");
            sql.append(" SET LEAVE_NO = :LEAVE_NO,");
            sql.append("  EMP_NO=:EMP_NO,");
            sql.append("  TRAN_DATE=:TRAN_DATE,");
            sql.append(" LEAVE_STDATE= :LEAVE_STDATE,");
            sql.append("  LEAVE_ENDDATE=:LEAVE_ENDDATE,");
            sql.append(" LEAVE_HOUR= :LEAVE_HOUR,");
            sql.append("  OBAL_HOUR=:OBAL_HOUR,");          
           // sql.append("  SS_CREATED_ON=:SS_CREATED_ON,");
            sql.append(" JOIN_DATE= :JOIN_DATE,");
            sql.append(" LEAVE_REASON= :LEAVE_REASON,");
            sql.append("  TRAN_TYPE=:TRAN_TYPE,");
            sql.append(" APPLICATION_TO= :APPLICATION_TO,");
            sql.append(" FIRSTDAY_HOUR= :FIRSTDAY_HOUR,");
            sql.append(" JOBTITLE_NO= :JOBTITLE_NO,");
            sql.append("  PERIOD_NO=:PERIOD_NO,");
            sql.append(" FORWARD_TO= :FORWARD_TO,");
            sql.append("  REF_EMP_NO=:REF_EMP_NO,");
            sql.append("  LEAVE_ADDRESS1=:LEAVE_ADDRESS1,");
            sql.append(" LEAVE_PHONE1= :LEAVE_PHONE1,");
            sql.append(" LEAVE_STATION= :LEAVE_STATION,");
            sql.append(" APP_STDATE= :APP_STDATE,");            
            sql.append("  APP_ENDDATE=:APP_ENDDATE,");
            sql.append("APP_LEAVE_HOUR=  :APP_LEAVE_HOUR,");
            sql.append("  COMPANY_NO=:COMPANY_NO,");
            sql.append(" ENCASH_FLAG= :ENCASH_FLAG,");         
            sql.append(" FORWARD_STEP= :FORWARD_STEP)");           
               sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            //   sql.append(" SS_COMPANY_NO = :SS_COMPANY_NO");
            sql.append(" WHERE LEAVETRAN_NO = :LEAVETRAN_NO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        } else if (leaveTran.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM HR_LEAVETRAN WHERE LEAVETRAN_NO = :LEAVETRAN_NO");
            db.update(sql.toString(), params);
        }

        return leaveTran;

    }
    
    
    
    
    @Override
    public HR1013Dto saveFstran(HR1013Dto fsTran) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("FSTRAN_NO", fsTran.FSTRAN_NO);
        params.put("FS_FOR", fsTran.FS_FOR);
        params.put("FS_BY", fsTran.FS_BY);
        params.put("FS_DATE", fsTran.FS_DATE);
        params.put("DESCR", fsTran.DESCR);
        params.put("PF_CONT_OWN_AMT", fsTran.PF_CONT_OWN_AMT);
        params.put("PF_CONT_COMP_AMT", fsTran.PF_CONT_COMP_AMT);
        params.put("PF_PROFIT_OWN_AMT", fsTran.PF_PROFIT_OWN_AMT);
        params.put("PF_PROFIT_COMP_AMT", fsTran.PF_PROFIT_COMP_AMT);
        params.put("FS_NO", fsTran.FS_NO);
        params.put("ACTIVE_STAT", fsTran.ACTIVE_STAT);
         params.put("EMP_NO", fsTran.EMP_NO);
       
        params.put("EMP_NAME_ID", fsTran.EMP_NAME_ID);
        params.put("FS_BY_NAME", fsTran.FS_BY_NAME);
        params.put("FS_NAME", fsTran.FS_NAME);
        params.put("FS_BY_NAME", fsTran.FS_BY_NAME);


        params.put("COMPANY_NO", fsTran.COMPANY_NO);
        params.put("SS_CREATOR", fsTran.SS_CREATOR);
        params.put("SS_CREATED_ON", fsTran.SS_CREATED_ON);
        params.put("SS_MODIFIER", fsTran.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", fsTran.SS_MODIFIED_ON);
        params.put("SS_OG_NO", fsTran.SS_OG_NO);
        params.put("PS_NODE_ID", fsTran.PS_NODE_ID);
        if (fsTran.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            fsTran.FSTRAN_NO = db.queryForObject(" SELECT S_HR_FSTRAN.NEXTVAL  FROM DUAL ", params1,  Long.class);
            params.put("FSTRAN_NO", fsTran.FSTRAN_NO);
            sql.append("  INSERT INTO HR_FSTRAN (FSTRAN_NO,");
            sql.append("  FS_FOR,");
            sql.append("  FS_BY,");
            sql.append("  FS_DATE,");
            sql.append("  DESCR,");
            sql.append("  PF_CONT_OWN_AMT,");
            sql.append("  PF_CONT_COMP_AMT,");
            sql.append("  PF_PROFIT_OWN_AMT,");
            sql.append("  PF_PROFIT_COMP_AMT,");
            sql.append("  FS_NO,");
           // sql.append("  ACTIVE_STAT,");
           //  sql.append("  EMP_NO,");            
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:FSTRAN_NO,");
            sql.append("  :FS_FOR,");
            sql.append("  :FS_BY,");
            sql.append("  :FS_DATE,");
            sql.append("  :DESCR,");
            sql.append("  :PF_CONT_OWN_AMT,");
            sql.append("  :PF_CONT_COMP_AMT,");
            sql.append("  :PF_PROFIT_OWN_AMT,");
            sql.append("  :PF_PROFIT_COMP_AMT,");
            sql.append("  :FS_NO,");
           sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
          //  sql.append("  :ACTIVE_STAT,");
          //   sql.append("  :EMP_NO,");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            fsTran.SQL_STATE = KEY.SQL_UPDATE;

        } else if (fsTran.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("  UPDATE HR_FSTRAN");
            sql.append("  SET FS_DATE = :FS_DATE,");
            sql.append("  FS_FOR = :FS_FOR,");
            sql.append("  FS_BY = :FS_BY,");
            sql.append("  DESCR = :DESCR,");
            sql.append("  PF_CONT_OWN_AMT = :PF_CONT_OWN_AMT,");
            sql.append("  PF_CONT_COMP_AMT = :PF_CONT_COMP_AMT,");
            sql.append("  PF_PROFIT_OWN_AMT = :PF_PROFIT_OWN_AMT,");
            sql.append("  PF_PROFIT_COMP_AMT = :PF_PROFIT_COMP_AMT,");
            sql.append("  FS_NO = :FS_NO,");
           // sql.append("  ACTIVE_STAT = :ACTIVE_STAT,");
         //   sql.append("  EMP_NO = :EMP_NO,");
           sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            sql.append("  WHERE FSTRAN_NO = :FSTRAN_NO");
            db.update(sql.toString(), params);

        } else if (fsTran.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM HR_FSTRAN WHERE FSTRAN_NO = :FSTRAN_NO");
            db.update(sql.toString(), params);
        }

      //  VoucherType.VTYPE_NUMBER = vType.VTYPE_NO;
        return fsTran;
    }
    
    @Override
    public Map periodBalance(HR1013Dto data) {

        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_LEAVE_NO", data.LEAVE_NO);
        pram_01.put("P_EMP_NO", data.EMP_NO);
        pram_01.put("P_START_PERIOD_DATE", data.START_PERIOD_DATE);
        pram_01.put("P_END_PERIOD_DATE", data.END_PERIOD_DATE);
        
//        pram_01.put("P_OBAL_DAY", null);
//        pram_01.put("P_ENJOYED_DAY", null);
//        pram_01.put("P_ENCASHED_DAY", null);
//        pram_01.put("P_CBAL_DAY", null);       

        Map result = spRepo.callProcedure(null, "PS_HR1013_PERIOD_BALANCE", pram_01);
        return result;
    }
}
