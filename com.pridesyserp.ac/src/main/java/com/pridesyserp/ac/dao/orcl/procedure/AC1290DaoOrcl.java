/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1290Dao;
import com.pridesyserp.ac.model.Appprivilege;
import com.pridesyserp.ac.model.Appset;
import com.pridesyserp.ac.model.AppsetDtl;
import com.pridesyserp.ac.model.Appuser;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1290DaoOrcl implements AC1290Dao {
    private final NamedParameterJdbcTemplate db;
    @Autowired
    private KeyDao keyDao;
    @Autowired
    SpRepo spRepo;
//    @Autowired
//    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1290DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public Appset saveAppset(Appset data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("APPSET_NO", data.APPSET_NO);
        params.put("BU_NO", data.BU_NO);
        params.put("SUBMENU_ID", data.SUBMENU_ID);
        params.put("ORDER_SL", data.ORDER_SL);
        params.put("START_STATUS_NO", data.START_STATUS_NO);
        params.put("LAST_STATUS_NO", data.LAST_STATUS_NO);
        params.put("APP_PROCESSTYPE_NO", data.APP_PROCESSTYPE_NO);
        params.put("USER_PERMISSION_TYPE", data.USER_PERMISSION_TYPE);
        params.put("PAYMENT_MODE", data.PAYMENT_MODE);
        params.put("MODULE_NO", data.MODULE_NO);
        params.put("ISSUE_TYPE", data.ISSUE_TYPE);
        params.put("VAL_RANGE_FROM", data.VAL_RANGE_FROM);
        params.put("VAL_RANGE_TO", data.VAL_RANGE_TO);
        params.put("EFFECT_DATE", data.EFFECT_DATE); 
              
        //NDB
        params.put("COMPANY_NAME", data.COMPANY_NAME);
        params.put("BU_NAME", data.BU_NAME);
        params.put("SUBMENU_NAME_USER", data.SUBMENU_NAME_USER);       
//END DB
        
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.APPSET_NO = db.queryForObject(" SELECT S_SA_APPSET.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("APPSET_NO", data.APPSET_NO);       
            sql.append("    INSERT INTO SA_APPSET (");
            sql.append("    APPSET_NO,");
            sql.append("    BU_NO,");
            sql.append("    SUBMENU_ID,");
            sql.append("    ORDER_SL,");
            sql.append("    START_STATUS_NO,");
            sql.append("    LAST_STATUS_NO,");
            sql.append("    APP_PROCESSTYPE_NO,");
            sql.append("    USER_PERMISSION_TYPE,");
            sql.append("    PAYMENT_MODE,");
            sql.append("    MODULE_NO,");
            sql.append("    ISSUE_TYPE,");
            sql.append("    VAL_RANGE_FROM,");
            sql.append("    VAL_RANGE_TO,");            
            sql.append("    EFFECT_DATE,");          
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :APPSET_NO,");          
            sql.append("    :BU_NO,");
            sql.append("    :SUBMENU_ID,");
            sql.append("    :ORDER_SL,");
            sql.append("    :START_STATUS_NO,");
            sql.append("    :LAST_STATUS_NO,");
            sql.append("    :APP_PROCESSTYPE_NO,");
            sql.append("    :USER_PERMISSION_TYPE,");
            sql.append("    :PAYMENT_MODE,");
            sql.append("    :MODULE_NO,");
            sql.append("    :ISSUE_TYPE,");
            sql.append("    :VAL_RANGE_FROM,");
            sql.append("    :VAL_RANGE_TO,");            
            sql.append("    :EFFECT_DATE,"); 
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("  UPDATE SA_APPSET SET ");
            sql.append("  BU_NO=:BU_NO,");
            sql.append("  SUBMENU_ID= :SUBMENU_ID,");
            sql.append("  ORDER_SL= :ORDER_SL,");
            sql.append("  START_STATUS_NO= :START_STATUS_NO,");
            sql.append("  LAST_STATUS_NO=  :LAST_STATUS_NO,");
            sql.append("  APP_PROCESSTYPE_NO=  :APP_PROCESSTYPE_NO,");
            sql.append("  USER_PERMISSION_TYPE=  :USER_PERMISSION_TYPE,");
            sql.append("  PAYMENT_MODE= :PAYMENT_MODE,");
            sql.append("  MODULE_NO= :MODULE_NO,");
            sql.append("  ISSUE_TYPE= :ISSUE_TYPE,");
            sql.append("  VAL_RANGE_FROM=  :VAL_RANGE_FROM,");
            sql.append("  VAL_RANGE_TO= :VAL_RANGE_TO,");
            sql.append("  EFFECT_DATE= :EFFECT_DATE,");
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("  WHERE APPSET_NO = :APPSET_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SA_APPSET WHERE APPSET_NO = :APPSET_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
    @Override
    public AppsetDtl saveAppsetDtl(AppsetDtl data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("APPSET_NO", data.APPSET_NO);
        params.put("APPSETDTL_NO", data.APPSETDTL_NO);
        params.put("TASK_NAME", data.TASK_NAME);
        params.put("STATUS_NO", data.STATUS_NO);
        params.put("NEXT_STATUS_NO", data.NEXT_STATUS_NO);
        params.put("SCHEDULE_FLAG", data.SCHEDULE_FLAG);
        params.put("REVISE_STATUS_NO", data.REVISE_STATUS_NO);
        params.put("CAN_EDIT_UPTO_STATUS", data.CAN_EDIT_UPTO_STATUS);
        params.put("CAN_OPEN_LC_AFTER_STATUS", data.CAN_OPEN_LC_AFTER_STATUS);
        params.put("SIGNATURE_TYPE_NO", data.SIGNATURE_TYPE_NO);
        params.put("IF_DIGITAL_SIGNATURE", data.IF_DIGITAL_SIGNATURE);
        params.put("IF_INITIATOR_DEPT_APP", data.IF_INITIATOR_DEPT_APP);
        params.put("TASK_TYPE", data.TASK_TYPE);
        params.put("SIGNATURE_HEAD", data.SIGNATURE_HEAD); 
        
        params.put("DEVHEAD_CHANGE_FLAG", data.DEVHEAD_CHANGE_FLAG);
        params.put("DEV_CHANGE_FLAG", data.DEV_CHANGE_FLAG);
        params.put("QC_CHANGE_FLAG", data.QC_CHANGE_FLAG);
        params.put("SIGNATURE_SERIAL", data.SIGNATURE_SERIAL);               
        //NDB
        params.put("COMPANY_NAME", data.COMPANY_NAME);
        params.put("BU_NAME", data.BU_NAME);
        params.put("PRIV_NAME", data.PRIV_NAME);       
//END DB
        
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {
            Map<String, Object> params1 = new HashMap<>();
            data.APPSETDTL_NO = db.queryForObject(" SELECT S_SA_APPSETDTL.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("APPSETDTL_NO", data.APPSETDTL_NO);       
            sql.append("    INSERT INTO SA_APPSETDTL (");
            sql.append("    APPSETDTL_NO,");
            sql.append("    APPSET_NO,");
            sql.append("    TASK_NAME,");
            sql.append("    STATUS_NO,");
            sql.append("    NEXT_STATUS_NO,");
            sql.append("    SCHEDULE_FLAG,");
            sql.append("    REVISE_STATUS_NO,");
            sql.append("    CAN_EDIT_UPTO_STATUS,");
            sql.append("    CAN_OPEN_LC_AFTER_STATUS,");
            sql.append("    SIGNATURE_TYPE_NO,");
            sql.append("    IF_DIGITAL_SIGNATURE,");
            sql.append("    IF_INITIATOR_DEPT_APP,");
            sql.append("    TASK_TYPE,");
            sql.append("    SIGNATURE_HEAD,");            
            sql.append("    DEVHEAD_CHANGE_FLAG,"); 
            sql.append("    QC_CHANGE_FLAG,"); 
             sql.append("    SIGNATURE_SERIAL,");      
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :APPSETDTL_NO,");          
            sql.append("    :APPSET_NO,");
            sql.append("    :TASK_NAME,");
            sql.append("    :STATUS_NO,");
            sql.append("    :NEXT_STATUS_NO,");
            sql.append("    :SCHEDULE_FLAG,");
            sql.append("    :REVISE_STATUS_NO,");
            sql.append("    :CAN_EDIT_UPTO_STATUS,");         
            sql.append("    :CAN_OPEN_LC_AFTER_STATUS,");
            sql.append("    :SIGNATURE_TYPE_NO,");
            sql.append("    :IF_DIGITAL_SIGNATURE,");
            sql.append("    :IF_INITIATOR_DEPT_APP,");            
            sql.append("    :TASK_TYPE,"); 
            sql.append("    :SIGNATURE_HEAD,"); 
            sql.append("    :DEVHEAD_CHANGE_FLAG,"); 
            sql.append("    :QC_CHANGE_FLAG,"); 
            sql.append("    :SIGNATURE_SERIAL,");            
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("  UPDATE SA_APPSETDTL SET ");
            sql.append("  APPSET_NO=:APPSET_NO,");
            sql.append("  TASK_NAME= :TASK_NAME,");
            sql.append("  STATUS_NO= :STATUS_NO,");
            sql.append("  NEXT_STATUS_NO= :NEXT_STATUS_NO,");
            sql.append("  SCHEDULE_FLAG=  :SCHEDULE_FLAG,");
            sql.append("  REVISE_STATUS_NO=  :REVISE_STATUS_NO,");
            sql.append("  CAN_EDIT_UPTO_STATUS=  :CAN_EDIT_UPTO_STATUS,");
            sql.append("  CAN_OPEN_LC_AFTER_STATUS= :CAN_OPEN_LC_AFTER_STATUS,");
            sql.append("  SIGNATURE_TYPE_NO= :SIGNATURE_TYPE_NO,");
            sql.append("  IF_DIGITAL_SIGNATURE= :IF_DIGITAL_SIGNATURE,");
            sql.append("  IF_INITIATOR_DEPT_APP=  :IF_INITIATOR_DEPT_APP,");
            sql.append("  TASK_TYPE= :TASK_TYPE,");
            sql.append("  SIGNATURE_HEAD= :SIGNATURE_HEAD,");            
            sql.append("  DEVHEAD_CHANGE_FLAG= :DEVHEAD_CHANGE_FLAG,");
            sql.append("  QC_CHANGE_FLAG= :QC_CHANGE_FLAG,");
            sql.append("  SIGNATURE_SERIAL= :SIGNATURE_SERIAL,");
            
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("  WHERE APPSETDTL_NO = :APPSETDTL_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SA_APPSETDTL WHERE APPSETDTL_NO = :APPSETDTL_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
    
     @Override
    public Appprivilege saveAppprivilege(Appprivilege data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("APPPRIVILEGE_NO", data.APPPRIVILEGE_NO);
        params.put("APPSETDTL_NO", data.APPSETDTL_NO);
        params.put("PRIVILEGE_NO", data.PRIVILEGE_NO);
        params.put("REMARKS", data.REMARKS);
        
        //NON DB
        params.put("PRIV_NAME", data.PRIV_NAME);
       
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {
            Map<String, Object> params1 = new HashMap<>();
            data.APPPRIVILEGE_NO = db.queryForObject(" SELECT S_SA_APPPRIVILEGE.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("APPPRIVILEGE_NO", data.APPPRIVILEGE_NO);          
            sql.append("    INSERT INTO SA_APPPRIVILEGE (");
            sql.append("    APPPRIVILEGE_NO,");
            sql.append("    APPSETDTL_NO,");
            sql.append("    PRIVILEGE_NO,");
            sql.append("    REMARKS,");           
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :APPPRIVILEGE_NO,");
            sql.append("    :APPSETDTL_NO,");
            sql.append("    :PRIVILEGE_NO,");
            sql.append("    :REMARKS,");           
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE SA_APPPRIVILEGE SET ");
            sql.append("    PRIVILEGE_NO = :PRIVILEGE_NO,");
            sql.append("    REMARKS = :REMARKS,");         
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("    WHERE APPPRIVILEGE_NO = :APPPRIVILEGE_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SA_APPPRIVILEGE WHERE APPPRIVILEGE_NO = :APPPRIVILEGE_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
     @Override
    public Appuser saveAppuser(Appuser data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("APPUSER_NO", data.APPUSER_NO);
        params.put("APPSETDTL_NO", data.APPSETDTL_NO);
        params.put("USER_NO", data.USER_NO);     
        //NON DB
        params.put("JOBTITLE", data.JOBTITLE);
        params.put("BU_NAME", data.BU_NAME);
        params.put("DEPARTMENT", data.DEPARTMENT);
         params.put("INT_EMP_NAME", data.INT_EMP_NAME);
         
       
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {
            Map<String, Object> params1 = new HashMap<>();
            data.APPUSER_NO = db.queryForObject(" SELECT S_SA_APPUSER.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("APPUSER_NO", data.APPUSER_NO);          
            sql.append("    INSERT INTO SA_APPUSER (");
            sql.append("    APPUSER_NO,");
            sql.append("    APPSETDTL_NO,");
            sql.append("    USER_NO,");           
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :APPUSER_NO,");
            sql.append("    :APPSETDTL_NO,");
            sql.append("    :USER_NO,");           
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE SA_APPUSER SET ");
            sql.append("    APPSETDTL_NO = :APPSETDTL_NO,");
            sql.append("    USER_NO = :USER_NO,");         
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("    WHERE APPUSER_NO = :APPUSER_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SA_APPUSER WHERE APPUSER_NO = :APPUSER_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
    
    @Override
    public Map procCreateNewBu(Long appsetNo,String buName,  Long buNo ) {
        Map<String, Object> param = new HashMap();
        param.put("P_APPSET_NO", appsetNo);
        param.put("P_BU_NAME", buName);
        param.put("P_BU_NO", buNo);       

        Map result = spRepo.callProcedure(null, "PS_AC1290_NEW_BU_CREATE", param);
        return result;
    }
    
     @Override
    public Map procCopyUser(Long openLov,  Long copyUserNo,Long userNo ) {
        Map<String, Object> param = new HashMap();
        param.put("P_OPEN_LOV", openLov);
        param.put("P_COPY_USER_NO", copyUserNo);
        param.put("P_USER_NO", userNo);       

        Map result = spRepo.callProcedure(null, "PS_AC1290_COPY_USER", param);
        return result;
    }
    
    
    @Override
    public String appsetDelete(Long appsetNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPUSER\n"
                + "         WHERE APPSETDTL_NO IN ( SELECT A.APPSETDTL_NO\n"
                + "        FROM SA_APPUSER A, SA_APPSETDTL B\n"
                + "          WHERE A.APPSETDTL_NO = B.APPSETDTL_NO\n"
                + "       AND B.APPSET_NO IN (SELECT APPSET_NO FROM SA_APPSET WHERE APPSET_NO=:APPSET_NO))");
        parms.put("APPSET_NO", appsetNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPPRIVILEGE\n"
                + "         WHERE APPSETDTL_NO IN ( SELECT A.APPSETDTL_NO\n"
                + "        FROM SA_APPPRIVILEGE A, SA_APPSETDTL B\n"
                + "          WHERE A.APPSETDTL_NO = B.APPSETDTL_NO\n"
                + "       AND B.APPSET_NO IN (SELECT APPSET_NO FROM SA_APPSET WHERE APPSET_NO=:APPSET_NO))");
        parms.put("APPSET_NO", appsetNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPSETDTL WHERE APPSET_NO = :APPSET_NO");
        parms.put("APPSET_NO", appsetNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPSET WHERE APPSET_NO = :APPSET_NO");
        parms.put("APPSET_NO", appsetNo);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }
    
     @Override
    public String appsetDeleteDtl(Long appsetDtlNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPPRIVILEGE WHERE APPSETDTL_NO = :APPSETDTL_NO");
        parms.put("APPSETDTL_NO", appsetDtlNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPUSER WHERE APPSETDTL_NO = :APPSETDTL_NO");
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SA_APPSETDTL WHERE APPSETDTL_NO = :APPSETDTL_NO");
        db.update(sql.toString(), parms);

        return null;
        //return true;
    }


}


