/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1011Dao;
import com.pridesyserp.ac.model.StatementSetup;
import com.pridesyserp.ac.model.StatementMstrSetup;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;

import java.util.HashMap;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Jubayer
 */
@Repository
public class AC1011DaoOrcl implements AC1011Dao {

    private NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    AC1011DaoOrcl(NamedParameterJdbcTemplate db) {
        this.db = db;
    }

  

    @Override
    public StatementMstrSetup saveStatement(StatementMstrSetup statementmstr) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("MSTR_SETUP_NO", statementmstr.MSTR_SETUP_NO);
        parms.put("SL_NO", statementmstr.SL_NO);
        parms.put("HEADING", statementmstr.HEADING);
        parms.put("ALIAS", statementmstr.ALIAS);
        parms.put("FORMULA", statementmstr.FORMULA);
        parms.put("SHOW_IN", statementmstr.SHOW_IN);
        parms.put("SS_CREATOR", statementmstr.SS_CREATOR);
        parms.put("SS_CREATED_ON", statementmstr.SS_CREATED_ON);
        parms.put("SS_MODIFIER", statementmstr.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", statementmstr.SS_MODIFIED_ON);
        parms.put("SS_OG_NO", statementmstr.SS_OG_NO);
        parms.put("COMPANY_NO", statementmstr.COMPANY_NO);

        if (statementmstr.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
           // Map<String, Object> params1 = new HashMap<>();
           // statementmstr.MSTR_SETUP_NO = db.queryForObject(" SELECT S_AC_STATEMENTMSTRSETUP.NEXTVAL  FROM DUAL ", params1, String.class);
           statementmstr.MSTR_SETUP_NO = String.valueOf(keyDao.getPk("AC_STATEMENTMSTRSETUP"));
            parms.put("MSTR_SETUP_NO", statementmstr.MSTR_SETUP_NO);
            sql.append("   INSERT INTO AC_STATEMENTMSTRSETUP (MSTR_SETUP_NO,");
            sql.append("   SL_NO,");
            sql.append("   HEADING,");
            sql.append("   ALIAS,");
            sql.append("   FORMULA,");
            sql.append("   SHOW_IN,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO)");
            sql.append("   VALUES (:MSTR_SETUP_NO,");
            sql.append("   :SL_NO,");
            sql.append("   :HEADING,");
            sql.append("   :ALIAS,");
            sql.append("   :FORMULA,");
            sql.append("   :SHOW_IN,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), parms);
        } else if (statementmstr.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("    UPDATE AC_STATEMENTMSTRSETUP");
            sql.append("    SET SL_NO = :SL_NO,");
            sql.append("    HEADING = :HEADING,");
            sql.append("    ALIAS = :ALIAS,");
            sql.append("    FORMULA = :FORMULA,");
            sql.append("    SHOW_IN = :SHOW_IN,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("    SS_OG_NO = :SS_OG_NO,");
           // sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE MSTR_SETUP_NO = :MSTR_SETUP_NO");

            db.update(sql.toString(), parms);
        } else if (statementmstr.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM  AC_STATEMENTMSTRSETUP  WHERE MSTR_SETUP_NO=:MSTR_SETUP_NO");
            db.update(sql.toString(), parms);
        }

        statementmstr.SQL_STATE = KEY.SQL_UPDATE;
        statementmstr.MSTR_NO = statementmstr.MSTR_SETUP_NO;
        return statementmstr;
    }

    @Override
    public StatementSetup saveStatementSetupList(StatementSetup statementSetup) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("SETUP_NO", statementSetup.SETUP_NO);
        parms.put("NATURE_NO", statementSetup.NATURE_NO);
        parms.put("SL_NO", statementSetup.SL_NO);
        parms.put("ALIAS", statementSetup.ALIAS);
        parms.put("FORMULA", statementSetup.FORMULA);
        parms.put("MSTR_SETUP_NO", statementSetup.MSTR_SETUP_NO);
        parms.put("STOCK_OS_CS", statementSetup.STOCK_OS_CS);
        parms.put("STRTYPE_NO", statementSetup.STRTYPE_NO);
        parms.put("SS_CREATOR", statementSetup.SS_CREATOR);
        parms.put("SS_OG_NO", statementSetup.SS_OG_NO);
        parms.put("SS_MODIFIER", statementSetup.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", statementSetup.SS_MODIFIED_ON);
        parms.put("REF_ACC_NO", statementSetup.REF_ACC_NO);
        parms.put("SHOW_IN", statementSetup.SHOW_IN);
        parms.put("CHANGE_OF_SIGN", statementSetup.CHANGE_OF_SIGN);
        parms.put("IF_FIELD_HIDDEN", statementSetup.IF_FIELD_HIDDEN);
        parms.put("IS_FIELD_BOLD", statementSetup.IS_FIELD_BOLD);
        parms.put("POLICY_TYPE", statementSetup.POLICY_TYPE);
        parms.put("COMPANY_NO", statementSetup.COMPANY_NO);

        if (statementSetup.SQL_STATE == KEY.SQL_INSERT) {
          //  Map<String, Object> params1 = new HashMap<>();
           // statementSetup.SETUP_NO = db.queryForObject(" SELECT S_AC_STATEMENTSETUP.NEXTVAL  FROM DUAL ", params1, String.class);
            statementSetup.SETUP_NO = String.valueOf(keyDao.getPk("AC_STATEMENTSETUP"));
            parms.put("SETUP_NO", statementSetup.SETUP_NO);
            sql.append("   INSERT INTO AC_STATEMENTSETUP (SETUP_NO,");
            sql.append("   NATURE_NO,");
            sql.append("   SL_NO,");
            sql.append("   ALIAS,");
            sql.append("   FORMULA,");
            sql.append("   MSTR_SETUP_NO,");
            sql.append("   STOCK_OS_CS,");
            sql.append("   STRTYPE_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   REF_ACC_NO,");
            sql.append("   SHOW_IN,");
            sql.append("   CHANGE_OF_SIGN,");
            sql.append("   IF_FIELD_HIDDEN,");
            sql.append("   IS_FIELD_BOLD,");
            sql.append("   POLICY_TYPE,");
            sql.append("   COMPANY_NO)");
            
            sql.append("   VALUES (:SETUP_NO,");
            sql.append("   :NATURE_NO,");
            sql.append("   :SL_NO,");
            sql.append("   :ALIAS,");
            sql.append("   :FORMULA,");
            sql.append("   :MSTR_SETUP_NO,");
            sql.append("   :STOCK_OS_CS,");
            sql.append("   :STRTYPE_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :REF_ACC_NO,");
            sql.append("   :SHOW_IN,");
            sql.append("   :CHANGE_OF_SIGN,");
            sql.append("   :IF_FIELD_HIDDEN,");
            sql.append("   :IS_FIELD_BOLD,");
            sql.append("   :POLICY_TYPE,");
            
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), parms);
            statementSetup.SQL_STATE = KEY.SQL_UPDATE;

        } else if (statementSetup.SQL_STATE == KEY.SQL_UPDATE) {
            sql.append("   UPDATE AC_STATEMENTSETUP");
            sql.append("   SET  NATURE_NO = :NATURE_NO,");
            sql.append("   SL_NO = :SL_NO,");
            sql.append("   ALIAS = :ALIAS,");
            sql.append("   FORMULA = :FORMULA,");
            sql.append("   MSTR_SETUP_NO = :MSTR_SETUP_NO,");
            sql.append("   STOCK_OS_CS = :STOCK_OS_CS,");
            sql.append("   STRTYPE_NO = :STRTYPE_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("   REF_ACC_NO = :REF_ACC_NO,");
            sql.append("   SHOW_IN = :SHOW_IN,");
            sql.append("   CHANGE_OF_SIGN = :CHANGE_OF_SIGN,");
            sql.append("   IF_FIELD_HIDDEN = :IF_FIELD_HIDDEN,");
            sql.append("   IS_FIELD_BOLD = :IS_FIELD_BOLD,");
            sql.append("   POLICY_TYPE = :POLICY_TYPE,");
            
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            //sql.append("   SS_OG_NO = :SS_OG_NO,");
            //sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE SETUP_NO = :SETUP_NO");
            db.update(sql.toString(), parms);

        } else if (statementSetup.SQL_STATE == KEY.SQL_DELETE) {
            sql.append(" DELETE FROM AC_STATEMENTSETUP WHERE SETUP_NO=:SETUP_NO");
            db.update(sql.toString(), parms);
        }

        return statementSetup;
    }

   

}
