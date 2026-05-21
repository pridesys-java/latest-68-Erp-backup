/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1003Dao;
import com.pridesyserp.ac.model.Bank;
import com.pridesyserp.ac.model.BankDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.utils.ParserUtils;

import java.util.HashMap;


import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Jubayer
 */
@Repository
public class AC1003DaoOrcl implements AC1003Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    @Lazy
    private KeyDao keyDao;

    @Autowired
    public AC1003DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Autowired
    private JdbcTemplate dbTemplate;

    @Override
    public Bank saveBank(Bank bank) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("BANK_NO", bank.BANK_NO);
        parms.put("BRANCH_NAME", bank.BRANCH_NAME);
        parms.put("ALIAS", bank.ALIAS);
        parms.put("BRANCH_ADDR", bank.BRANCH_ADDR);
        parms.put("PHONE1", bank.PHONE1);
        parms.put("PHONE2", bank.PHONE2);
        parms.put("FAX", bank.FAX);
        parms.put("EMAIL", bank.EMAIL);
        parms.put("WEB", bank.WEB);
        parms.put("DIST_STATE", bank.DIST_STATE);
        parms.put("DESCR", bank.DESCR);
        parms.put("PHONE3", bank.PHONE3);
        parms.put("PHONE4", bank.PHONE4);
        parms.put("SWIFT_CODE", bank.SWIFT_CODE);
        parms.put("TELEX", bank.TELEX);
        parms.put("ROUTING_NO", bank.ROUTING_NO );
        parms.put("SUBBANK_OF", bank.SUBBANK_OF);
        parms.put("SS_CREATOR", bank.SS_CREATOR);
        parms.put("SS_CREATED_ON", bank.SS_CREATED_ON);
        parms.put("SS_MODIFIER", bank.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", bank.SS_MODIFIED_ON);
        parms.put("COMPANY_NO", bank.COMPANY_NO);
        parms.put("SS_UPLOADED_ONBYTE", bank.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", bank.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", bank.SS_IS_UPLOADED);
        parms.put("SS_UPLOADED_ON", bank.SS_UPLOADED_ON);
        parms.put("PS_NODE_ID", bank.PS_NODE_ID);
        if (bank.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
            //    Map<String, Object> params1 = new HashMap<>();

//          StringBuilder sql3 = new StringBuilder();
//            sql3.append("   SELECT COUNT(*)  VALUE1 FROM AC_BANK");
//            sql3.append("   WHERE BANK_NO=:BANK_NO ");
//            Map<String, Object> parms3 = new HashMap<String, Object>();
//            parms3.put("BANK_NO", bank.BANK_NO);
//            Map result = db.queryForMap(sql3.toString(), parms3);
//            parms3.putAll(result);
//            bank.VALID = ParserUtils.getLong(result, "VALUE1").intValue();
//            
//            if (bank.VALID.equals(0)) {
//
//             parms.put("SUBBANK_OF", bank.SUBBANK_OF);
//                
//            } 
//            
//            else 
//            
//            {
//            //  parms.put("SUBBANK_OF", bank.BANK_NO);
//              // bank.SUBBANK_OF=bank.BANK_NO;
//                
//             parms.put("SUBBANK_OF", ParserUtils.getString(parms, "BANK_NO"));
//              // String  mm = ParserUtils.getString(parms, "SUBBANK_OF");
//           //  String ss= parms.put("SUBBANK_OF","");
//            }
            if (bank.BANK_NO != null) {

                bank.SUBBANK_OF = bank.BANK_NO;
                parms.put("SUBBANK_OF", bank.BANK_NO);
            } else {
                parms.put("SUBBANK_OF", bank.SUBBANK_OF);
            }

            //   bank.BANK_NO = db.queryForObject(" SELECT S_AC_BANK.NEXTVAL  FROM DUAL ", params1, String.class);
            bank.BANK_NO = String.valueOf(keyDao.getPk("AC_BANK"));
            parms.put("BANK_NO", bank.BANK_NO);
            sql.append("   INSERT INTO AC_BANK (BANK_NO,");
            sql.append("   BRANCH_NAME,");
            sql.append("   ALIAS,");
            sql.append("   BRANCH_ADDR,");
            sql.append("   PHONE1,");
            sql.append("   PHONE2,");
            sql.append("   FAX,");
            sql.append("   EMAIL,");
            sql.append("   WEB,");
            sql.append("   DIST_STATE,");
            sql.append("   DESCR,");
            sql.append("   PHONE3,");
            sql.append("   PHONE4,");
            sql.append("   SWIFT_CODE,");
            sql.append("   TELEX,");
            sql.append("   ROUTING_NO,");             
            sql.append("   SUBBANK_OF,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   COMPANY_NO)");
            sql.append("   VALUES (:BANK_NO,");
            sql.append("   :BRANCH_NAME,");
            sql.append("   :ALIAS,");
            sql.append("   :BRANCH_ADDR,");
            sql.append("   :PHONE1,");
            sql.append("   :PHONE2,");
            sql.append("   :FAX,");
            sql.append("   :EMAIL,");
            sql.append("   :WEB,");
            sql.append("   :DIST_STATE,");
            sql.append("   :DESCR,");
            sql.append("   :PHONE3,");
            sql.append("   :PHONE4,");
            sql.append("   :SWIFT_CODE,");
            sql.append("   :TELEX,");
            sql.append("   :ROUTING_NO,");         
            sql.append("   :SUBBANK_OF,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), parms);
            bank.SQL_STATE = KEY.SQL_UPDATE;
        } else if (bank.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append(" UPDATE AC_BANK");
            sql.append(" SET BRANCH_NAME = :BRANCH_NAME,");
            sql.append(" ALIAS = :ALIAS,");
            sql.append(" BRANCH_ADDR = :BRANCH_ADDR,");
            sql.append(" PHONE1 = :PHONE1,");
            sql.append(" PHONE2 = :PHONE2,");
            sql.append(" FAX = :FAX,");
            sql.append(" EMAIL = :EMAIL,");
            sql.append(" WEB = :WEB,");
            sql.append(" DIST_STATE = :DIST_STATE,");
            sql.append(" DESCR = :DESCR,");
            sql.append(" PHONE3 = :PHONE3,");
            sql.append(" PHONE4 = :PHONE4,");
            sql.append(" SWIFT_CODE = :SWIFT_CODE,");
            sql.append(" TELEX = :TELEX,");
            sql.append(" ROUTING_NO = :ROUTING_NO,");            
            sql.append(" SUBBANK_OF = :SUBBANK_OF,");
            sql.append(" SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
          //  sql.append(" COMPANY_NO = :COMPANY_NO");
            sql.append(" WHERE BANK_NO = :BANK_NO");
            db.update(sql.toString(), parms);

        } else if (bank.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_BANK  WHERE BANK_NO=:BANK_NO");
            db.update(sql.toString(), parms);
        }

        // db.update(sql.toString(), parms);
        // bank.SQL_STATE = KEY.SQL_UPDATE;
        // insert statement
        bank.BANK_NUMBER = bank.BANK_NO;
        return bank;
    }

    @Override
    public BankDtl saveBankDtls(BankDtl bankDtls) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("BANKDTL_NO", bankDtls.BANKDTL_NO);
        parms.put("BANK_ACC_NO", bankDtls.BANK_ACC_NO);
        parms.put("BANK_NO", bankDtls.BANK_NO);
        parms.put("BANK_OPEN_BALANCE", bankDtls.BANK_OPEN_BALANCE);
        parms.put("ACC_NO", bankDtls.ACC_NO);
        parms.put("SALES_ACC_NO", bankDtls.SALES_ACC_NO);
        parms.put("CHECK_BOOK", bankDtls.CHECK_BOOK);
        parms.put("LC_ADVISING", bankDtls.LC_ADVISING);
        parms.put("GL_ACCOUNT", bankDtls.GL_ACCOUNT);
        parms.put("SALES_ACCOUNT", bankDtls.SALES_ACCOUNT);

        parms.put("IMPORT_GROUP_COST_NO", bankDtls.IMPORT_GROUP_COST_NO);
        parms.put("EXPORT_GROUP_COST_NO", bankDtls.EXPORT_GROUP_COST_NO);

        parms.put("IMPORT_GROUP_COST_NAME", bankDtls.IMPORT_GROUP_COST_NAME);
        parms.put("EXPORT_GROUP_COST_NAME", bankDtls.EXPORT_GROUP_COST_NAME);
       parms.put("PS_NODE_ID", bankDtls.PS_NODE_ID);
        parms.put("BANK_ACC_TYPE", bankDtls.BANK_ACC_TYPE);
        parms.put("SS_CREATOR", bankDtls.SS_CREATOR);
        parms.put("SS_OG_NO", bankDtls.SS_OG_NO);
        parms.put("COMPANY_NO", bankDtls.COMPANY_NO);
        parms.put("AC_COMPANY_NO", bankDtls.AC_COMPANY_NO);
        parms.put("SS_MODIFIER", bankDtls.SS_MODIFIER);

        StringBuilder sql1 = new StringBuilder();
        sql1.append("   SELECT COUNT(*) VALID  FROM AC_BANKDTL");
        sql1.append("   WHERE ACC_NO=:ACC_NO");
        Map<String, Object> parms3 = new HashMap<String, Object>();
        parms3.put("ACC_NO", bankDtls.ACC_NO);
        Map result = db.queryForMap(sql1.toString(), parms3);
        parms3.putAll(result);
        bankDtls.Valid_ACC_NO = ParserUtils.getLong(result, "VALID").intValue();

        if (bankDtls.SQL_STATE == KEY.SQL_INSERT) {
           // Map<String, Object> params1 = new HashMap<>();
            // bankDtls.BANKDTL_NO = db.queryForObject(" SELECT S_AC_BANKDTL.NEXTVAL  FROM DUAL ", params1, String.class);

            bankDtls.BANKDTL_NO = String.valueOf(keyDao.getPk("AC_BANKDTL"));
            parms.put("BANKDTL_NO", bankDtls.BANKDTL_NO);

            if (bankDtls.Valid_ACC_NO.equals(0)) {

                sql.append("  INSERT INTO AC_BANKDTL (BANKDTL_NO,");
                sql.append("  BANK_ACC_NO,");
                sql.append("  BANK_OPEN_BALANCE,");
                sql.append("  ACC_NO,");
                sql.append("  SALES_ACC_NO,");
                sql.append("  BANK_NO,");
                sql.append("  CHECK_BOOK,");
                sql.append("  LC_ADVISING,");
                sql.append("  BANK_ACC_TYPE,");
                sql.append("  IMPORT_GROUP_COST_NO,");
                sql.append("  EXPORT_GROUP_COST_NO,");
                sql.append("  SS_CREATOR,");
                sql.append("   SS_CREATED_ON,");
                sql.append("  SS_OG_NO,");
                sql.append("  COMPANY_NO,");
                sql.append("  AC_COMPANY_NO)");
                sql.append("  VALUES (:BANKDTL_NO,");
                sql.append("  :BANK_ACC_NO,");
                sql.append("  :BANK_OPEN_BALANCE,");
                sql.append("  :ACC_NO,");
                sql.append("  :SALES_ACC_NO,");
                sql.append("  :BANK_NO,");
                sql.append("  :CHECK_BOOK,");
                sql.append("  :LC_ADVISING,");
                sql.append("  :BANK_ACC_TYPE,");
                sql.append("  :IMPORT_GROUP_COST_NO,");
                sql.append("  :EXPORT_GROUP_COST_NO,");
                sql.append("  :SS_CREATOR,");
                sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append("  :SS_OG_NO,");
                sql.append("  :COMPANY_NO,");
                sql.append("  :AC_COMPANY_NO)");

                db.update(sql.toString(), parms);
                bankDtls.SQL_STATE = KEY.SQL_UPDATE;
            } else {

                bankDtls.MSG = "ACC NO is already exists ";

            }

        } else if (bankDtls.SQL_STATE == KEY.SQL_UPDATE) {

            if (bankDtls.Valid_ACC_NO.equals(0)) {
                sql.append("    UPDATE AC_BANKDTL");
                sql.append("    SET BANK_ACC_NO = :BANK_ACC_NO,");
                sql.append("    BANK_OPEN_BALANCE = :BANK_OPEN_BALANCE,");
                sql.append("    ACC_NO = :ACC_NO,");
                sql.append("    SALES_ACC_NO = :SALES_ACC_NO,");
                sql.append("    BANK_NO = :BANK_NO,");
                sql.append("    CHECK_BOOK = :CHECK_BOOK,");
                sql.append("    LC_ADVISING = :LC_ADVISING,");
                sql.append("  BANK_ACC_TYPE = :BANK_ACC_TYPE,");
                sql.append("  IMPORT_GROUP_COST_NO = :IMPORT_GROUP_COST_NO,");
                sql.append("  EXPORT_GROUP_COST_NO = :EXPORT_GROUP_COST_NO,");
                sql.append("    SS_MODIFIER = :SS_MODIFIER,");
                sql.append("    SS_OG_NO = :SS_OG_NO,");
                sql.append("    COMPANY_NO = :COMPANY_NO,");
                sql.append("    AC_COMPANY_NO = :AC_COMPANY_NO");
                sql.append("    WHERE BANKDTL_NO = :BANKDTL_NO");

                db.update(sql.toString(), parms);
            } else if (bankDtls.Valid_ACC_NO > (0)) {

                sql.append("    UPDATE AC_BANKDTL");
                sql.append("    SET BANK_ACC_NO = :BANK_ACC_NO,");
                sql.append("    BANK_OPEN_BALANCE = :BANK_OPEN_BALANCE,");
                //   sql.append("    ACC_NO = :ACC_NO,");
                sql.append("    SALES_ACC_NO = :SALES_ACC_NO,");
                sql.append("    BANK_NO = :BANK_NO,");
                sql.append("    CHECK_BOOK = :CHECK_BOOK,");
                sql.append("    LC_ADVISING = :LC_ADVISING,");
                sql.append("  BANK_ACC_TYPE = :BANK_ACC_TYPE,");
                sql.append("  IMPORT_GROUP_COST_NO = :IMPORT_GROUP_COST_NO,");
                sql.append("  EXPORT_GROUP_COST_NO = :EXPORT_GROUP_COST_NO,");

                sql.append("    SS_MODIFIER = :SS_MODIFIER,");
                sql.append("    AC_COMPANY_NO = :AC_COMPANY_NO,");
                sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
               // sql.append("    SS_OG_NO = :SS_OG_NO,");
               // sql.append("    COMPANY_NO = :COMPANY_NO");
                sql.append("    WHERE BANKDTL_NO = :BANKDTL_NO");
                db.update(sql.toString(), parms);
            }

        } else if (bankDtls.SQL_STATE == KEY.SQL_DELETE) {
            sql.append(" DELETE FROM AC_BANKDTL WHERE BANKDTL_NO=:BANKDTL_NO");
            db.update(sql.toString(), parms);
        }

        return bankDtls;
    }

    @Override
    @Transactional
    public String bankDelete(String BANK_NO) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_BANKDTL  WHERE BANK_NO=:BANK_NO");
        parms.put("BANK_NO", BANK_NO);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_BANK  WHERE BANK_NO=:BANK_NO");
        parms.put("BANK_NO", BANK_NO);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }

}
