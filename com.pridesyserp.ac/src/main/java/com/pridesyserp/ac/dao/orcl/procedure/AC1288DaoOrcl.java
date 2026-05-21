/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1288Dao;
import com.pridesyserp.ac.model.Moneyadjust;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1288DaoOrcl implements AC1288Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;

    @Autowired
    SpRepo spRepo;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1288DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public Moneyadjust saveMoneyadjust(Moneyadjust data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("MONEYADJUST_NO", data.MONEYADJUST_NO);
        params.put("MONEYADJUST_ID", data.MONEYADJUST_ID);
        params.put("MONEYADJUST_DATE", data.MONEYADJUST_DATE);
        params.put("MONEYSCHEDULE_NO", data.MONEYSCHEDULE_NO);
        params.put("BILL_NO", data.BILL_NO);
        params.put("V_NO", data.V_NO);       
        
          params.put("ADJUST_VALUE", data.ADJUST_VALUE);
        params.put("STAT", data.STAT);
        params.put("STATUS_NO", data.STATUS_NO);
        params.put("NEXT_STATUS_NO", data.NEXT_STATUS_NO);
        params.put("APPSET_NO", data.APPSET_NO);
        params.put("APPROVE_BY", data.APPROVE_BY);
        
          params.put("APPROVE_DATE", data.APPROVE_DATE);
        params.put("APPROVE_FLAG", data.APPROVE_FLAG);
        
        //NDB
        params.put("V_ID", data.V_ID);
        params.put("V_DATE", data.V_DATE);
        params.put("COST_NAME", data.COST_NAME);
        params.put("DR", data.DR);        
         params.put("PENDING_VALUE", data.PENDING_VALUE);
        params.put("MONEYSCHEDULE_ID", data.MONEYSCHEDULE_ID);
        params.put("WO_ID", data.WO_ID);
        params.put("WO_DATE", data.WO_DATE);
        
        params.put("SUPPLIER", data.SUPPLIER);
        params.put("BILL_AMT", data.BILL_AMT);
        params.put("ADVANCE_AMOUNT", data.ADVANCE_AMOUNT);
        params.put("BALANCE", data.BALANCE);
//END DB
        
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.MONEYADJUST_NO = db.queryForObject(" SELECT S_AC_MONEYADJUST.NEXTVAL  FROM DUAL ", params1, Long.class);

            params.put("MONEYADJUST_NO", data.MONEYADJUST_NO);
            data.MONEYADJUST_ID = keyDao.getId("AC_MONEYADJUST", "MONEYADJUST_ID", data.MONEYADJUST_NO , data.NewDate, "MSCV", "Money_Req");
            params.put("MONEYADJUST_ID", data.MONEYADJUST_ID);
            sql.append("    INSERT INTO AC_MONEYADJUST (");
            sql.append("    MONEYADJUST_NO,");
            sql.append("    MONEYADJUST_ID,");
            sql.append("    MONEYADJUST_DATE,");
            sql.append("    MONEYSCHEDULE_NO,");
            sql.append("    BILL_NO,");
            sql.append("    V_NO,");
            sql.append("    ADJUST_VALUE,");
             sql.append("    STAT,");
            sql.append("    STATUS_NO,");
            sql.append("    NEXT_STATUS_NO,");
            sql.append("    APPSET_NO,");
            sql.append("    APPROVE_BY,");
            sql.append("    APPROVE_DATE,");            
            sql.append("    APPROVE_FLAG,");          
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :MONEYADJUST_NO,");          
            sql.append("    :MONEYADJUST_ID,");
            sql.append("    :MONEYADJUST_DATE,");
            sql.append("    :MONEYSCHEDULE_NO,");
            sql.append("    :BILL_NO,");
            sql.append("    :V_NO,");
             sql.append("    :ADJUST_VALUE,");
            sql.append("    :STAT,");
            sql.append("    :STATUS_NO,");
            sql.append("    :NEXT_STATUS_NO,");
            sql.append("    :APPSET_NO,");
            sql.append("    :APPROVE_BY,");
            sql.append("    :APPROVE_DATE,");            
            sql.append("    :APPROVE_FLAG,"); 
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_MONEYADJUST SET ");
          sql.append("    MONEYADJUST_DATE=:MONEYADJUST_DATE,");
            sql.append("   MONEYSCHEDULE_NO= :MONEYSCHEDULE_NO,");
            sql.append("   BILL_NO= :BILL_NO,");
            sql.append("   V_NO= :V_NO,");
             sql.append("  ADJUST_VALUE=  :ADJUST_VALUE,");
            sql.append("  STAT=  :STAT,");
            sql.append("  STATUS_NO=  :STATUS_NO,");
            sql.append("   NEXT_STATUS_NO= :NEXT_STATUS_NO,");
            sql.append("   APPSET_NO= :APPSET_NO,");
            sql.append("   APPROVE_BY= :APPROVE_BY,");
            sql.append("  APPROVE_DATE=  :APPROVE_DATE,");            
            sql.append("   APPROVE_FLAG= :APPROVE_FLAG,"); 

            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

            sql.append("    WHERE MONEYADJUST_NO = :MONEYADJUST_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_MONEYADJUST WHERE MONEYADJUST_NO = :MONEYADJUST_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }

}