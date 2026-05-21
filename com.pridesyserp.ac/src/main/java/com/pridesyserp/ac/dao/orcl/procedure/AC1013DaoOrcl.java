/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1013Dao;
import com.pridesyserp.ac.model.CostCenter;
import com.pridesyserp.ac.model.CostCompany;
import com.pridesyserp.ac.model.CostModule;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import static java.util.Collections.list;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1013DaoOrcl implements AC1013Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;   
        @Autowired
    SpRepo spRepo;


    @Autowired
    public AC1013DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }  

   
    @Override
    @Transactional
    public String CostCenterDelete(String costNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_COST_MODULE   WHERE COST_NO=:COST_NO");
        parms.put("COST_NO", costNo);
        db.update(sql.toString(), parms);
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_COST_COMPANY   WHERE COST_NO=:COST_NO");
        parms.put("COST_NO", costNo);
        db.update(sql.toString(), parms);
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_COSTCENTER   WHERE COST_NO=:COST_NO");
        parms.put("COST_NO", costNo);
        db.update(sql.toString(), parms);       

        return null;
  
    }

    @Override
    public CostCenter saveCostCenter(CostCenter data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("COST_NO", data.COST_NO);
        params.put("COST_NO_PARENT", data.COST_NO_PARENT);
        params.put("COST_NAME", data.COST_NAME);

        params.put("DESCR", data.DESCR);
        params.put("INACTIVE_STAT", data.INACTIVE_STAT);
        params.put("OPER_NO", data.OPER_NO);
        params.put("PP_FLAG", data.PP_FLAG);
        params.put("RECURRING_FLAG", data.RECURRING_FLAG);
        params.put("PP_DATE", data.PP_DATE);
        params.put("ACC_NO", data.ACC_NO);        
        
        params.put("ACC_CODE_NAME", data.ACC_CODE_NAME);
        params.put("REF_NAME", data.REF_NAME);
        params.put("REF_NO_PARENT", data.REF_NO_PARENT);
        params.put("REF_INVOICE_NO", data.REF_INVOICE_NO);
        params.put("ACC_NAME", data.ACC_NAME);
        params.put("PARENT_COST_NAME", data.PARENT_COST_NAME);       
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);
        
        if (data.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           Map<String, Object> params1 = new HashMap<>();
            data.COST_NO = db.queryForObject(" SELECT S_AC_COSTCENTER_COST_NO.NEXTVAL  FROM DUAL ", params1, Long.class);        
            params.put("COST_NO", data.COST_NO);
            sql.append("   INSERT INTO AC_COSTCENTER (COST_NO,");
            sql.append("   COST_NO_PARENT,");
            sql.append("   COST_NAME,");
            sql.append("   DESCR,");
            sql.append("   INACTIVE_STAT,");
            sql.append("   OPER_NO,");
            sql.append("   PP_FLAG,");
            sql.append("   RECURRING_FLAG,");
            sql.append("   PP_DATE,");   
            sql.append("   ACC_NO,");         
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO)");
            sql.append("   VALUES (:COST_NO,");
            sql.append("   :COST_NO_PARENT,");
            sql.append("   :COST_NAME,");
            sql.append("   :DESCR,");
            sql.append("   :INACTIVE_STAT,");
            sql.append("   :OPER_NO,");
            sql.append("   :PP_FLAG,");
            sql.append("   :RECURRING_FLAG,");
            sql.append("   :PP_DATE,");       
            sql.append("   :ACC_NO,");  
            sql.append("   :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;

        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE AC_COSTCENTER");
            sql.append(" SET COST_NO_PARENT = :COST_NO_PARENT,");
            sql.append(" COST_NAME= :COST_NAME,");
            sql.append(" DESCR= :DESCR,");
            sql.append(" INACTIVE_STAT= :INACTIVE_STAT,");
            sql.append(" OPER_NO=  :OPER_NO,");
            sql.append(" PP_FLAG= :PP_FLAG,");
            sql.append(" RECURRING_FLAG=  :RECURRING_FLAG,");
            sql.append(" PP_DATE= :PP_DATE,");
            sql.append("  ACC_NO= :ACC_NO,");       
            sql.append(" SS_MODIFIER = :SS_MODIFIER,");
            sql.append(" SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append(" WHERE COST_NO = :COST_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {
            sql.append(" DELETE FROM AC_COSTCENTER WHERE COST_NO = :COST_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }

    @Override
    public CostCompany saveCostCompany(CostCompany data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("ACC_COST_NO", data.ACC_COST_NO);
        params.put("COST_NO", data.COST_NO);
        params.put("COMPANY_ID", data.COMPANY_ID);
        params.put("COMPANY_NO", data.COMPANY_NO);    
        params.put("ACTIVE_STAT", data.ACTIVE_STAT);
        params.put("COMPANY_NAME", data.COMPANY_NAME);
     
        
        params.put("SS_COMPANY_NO", data.SS_COMPANY_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);
        if (data.SQL_STATE == KEY.SQL_INSERT) {
       
            Map<String, Object> params1 = new HashMap<>();
            data.ACC_COST_NO = db.queryForObject(" SELECT S_AC_COST_COMPANY.NEXTVAL  FROM DUAL ", params1, String.class);
        
            params.put("ACC_COST_NO", data.ACC_COST_NO);
         
            sql.append("   INSERT INTO AC_COST_COMPANY (ACC_COST_NO,");
            sql.append("   COST_NO,");           
            sql.append("   COMPANY_NO,");
            sql.append("   COMPANY_ID,");
            sql.append("   ACTIVE_STAT,");
            sql.append("   SS_COMPANY_NO ,");
            sql.append("   SS_CREATOR,");  
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO)");
            sql.append("   VALUES (:ACC_COST_NO,");
            sql.append("   :COST_NO,");
            sql.append("   :COMPANY_NO,");          
            sql.append("   :COMPANY_ID,");
            sql.append("   :ACTIVE_STAT,");
            sql.append("   :SS_COMPANY_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO)");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;

        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_COST_COMPANY");
            sql.append("  COST_NO= :COST_NO,");
            sql.append("  COMPANY_NO= :COMPANY_NO,");
            sql.append("  COMPANY_ID= :COMPANY_ID,");
            sql.append("  ACTIVE_STAT= :ACTIVE_STAT,");
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("  WHERE ACC_COST_NO = :ACC_COST_NO");

            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_COST_COMPANY WHERE ACC_COST_NO = :ACC_COST_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }

   
   @Override
    public CostModule saveCostModule(CostModule data) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("PK_NO", data.PK_NO);
        params.put("COST_NO", data.COST_NO);
        params.put("MODULE", data.MODULE);
         params.put("PK_ID", data.PK_ID);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);
        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.PK_NO = db.queryForObject(" SELECT S_AC_COST_MODULE.NEXTVAL  FROM DUAL ", params1, String.class);
            params.put("PK_NO", data.PK_NO);
            sql.append("   INSERT INTO AC_COST_MODULE (PK_NO,");
            sql.append("   COST_NO,");
            sql.append("   MODULE,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO)");

            sql.append("   VALUES (:PK_NO,");
            sql.append("   :COST_NO,");
            sql.append("   :MODULE,");
            sql.append("   :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;

        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_COST_MODULE");
            sql.append("  COST_NO= :COST_NO,");
            sql.append("  MODULE= :MODULE,");
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("  WHERE PK_NO = :PK_NO");

            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_COST_MODULE WHERE PK_NO = :PK_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
    
     @Override 
    public List getCostCenter(CostCenter data) {
    
        Map<String, Object> param = new HashMap();
        List result01 = spRepo.callFunctionForList("FG_AC1013_COSTCENTER_TREE_LIST", param);      
     
        return result01;
    }


}
