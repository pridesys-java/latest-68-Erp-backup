/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1040Dao;
import com.pridesyserp.ac.model.RefCompany;
import com.pridesyserp.ac.model.Reference;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
//import org.springframework.transaction.annotation.Transactional;

@Repository
public class AC1040DaoOrcl implements AC1040Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    public AC1040DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

  

    @Override
    public Reference saveReference(Reference reference) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("REF_NO", reference.REF_NO);
        // parms.put("REF_NAME", reference.REF_NAME);
        parms.put("REF_NAME", reference.REF_NAME);
        parms.put("DESCR", reference.DESCR);

        parms.put("REF_NO_PARENT", reference.REF_NO_PARENT);
        parms.put("REF_PI_NO", reference.REF_PI_NO);
        parms.put("REF_INVOICE_NO", reference.REF_INVOICE_NO);
        parms.put("INACTIVE_STAT", reference.INACTIVE_STAT);

        parms.put("SS_CREATOR", reference.SS_CREATOR);
        parms.put("SS_CREATED_ON", reference.SS_CREATED_ON);
        parms.put("SS_MODIFIER", reference.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", reference.SS_MODIFIED_ON);
        parms.put("SS_OG_NO", reference.SS_OG_NO);
        parms.put("COMPANY_NO", reference.COMPANY_NO);
        parms.put("SS_UPLOADED_ONBYTE", reference.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", reference.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", reference.SS_IS_UPLOADED);

        if (reference.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
           // Map<String, Object> params1 = new HashMap<>();
           // reference.REF_NO = db.queryForObject(" SELECT S_AC_REFCENTER_REF_NO.NEXTVAL  FROM DUAL ", params1, String.class);
           reference.REF_NO = String.valueOf(keyDao.getPk("AC_REFCENTER"));
            parms.put("REF_NO", reference.REF_NO);
            sql.append("     INSERT INTO AC_REFCENTER (");
            sql.append("     REF_NO,");
            sql.append("     REF_NAME,");
            sql.append("     DESCR,");
            sql.append("     REF_NO_PARENT,");
            sql.append("     REF_PI_NO,");
            sql.append("     REF_INVOICE_NO,");
            sql.append("     INACTIVE_STAT,");
            sql.append("     SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("     SS_OG_NO,");
            sql.append("     COMPANY_NO )");
            sql.append("     VALUES ( :REF_NO,");
            sql.append("     :REF_NAME,");
            sql.append("     :DESCR,");
            sql.append("     :REF_NO_PARENT,");
            // sql.append("     :REF_NO,");
            sql.append("     :REF_PI_NO,");
            sql.append("     :REF_INVOICE_NO,");
            sql.append("     :INACTIVE_STAT,");
            sql.append("     :SS_CREATOR,");
             sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("     :SS_OG_NO,");
            sql.append("     :COMPANY_NO )");
            db.update(sql.toString(), parms);
            reference.SQL_STATE = KEY.SQL_UPDATE;

            //   db.update(sql.toString(), parms);
        } else if (reference.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("    UPDATE AC_REFCENTER SET ");
            sql.append("    REF_NAME = :REF_NAME,");
            sql.append("    DESCR = :DESCR,");
            sql.append("    REF_NO_PARENT = :REF_NO_PARENT,");
            sql.append("    REF_PI_NO = :REF_PI_NO,");
            sql.append("    REF_INVOICE_NO = :REF_INVOICE_NO,");
            sql.append("    INACTIVE_STAT = :INACTIVE_STAT,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
           sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            //sql.append("    SS_OG_NO = :SS_OG_NO,");
           // sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE REF_NO = :REF_NO");
            db.update(sql.toString(), parms);

        } else if (reference.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_REFCENTER WHERE REF_NO =:REF_NO ");
            db.update(sql.toString(), parms);
        }

        //reference.REF_NUMBER=ParserUtils.getString(parms, "REF_NO").toString();
        reference.REF_NUMBER = reference.REF_NO;
        // insert statement
        // reference.SQL_STATE = KEY.SQL_UPDATE;
        return reference;
    }

    @Override
    public RefCompany saveRefCompany(RefCompany refCompany) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("ACC_REF_NO", refCompany.ACC_REF_NO);
        parms.put("REF_NO", refCompany.REF_NO);
        // parms.put("REF_NO", Reference.REF_NO);
        //=reference.REF_NO1
        //refCompany.REF_NO = ParserUtils.getString(params1, "REF_NO").toString();
        parms.put("SS_CREATOR", refCompany.SS_CREATOR);
        parms.put("SS_OG_NO", refCompany.SS_OG_NO);
        parms.put("COMPANY_NO", refCompany.COMPANY_NO);
        parms.put("SS_MODIFIER", refCompany.SS_MODIFIER);

        if (refCompany.SQL_STATE == KEY.SQL_INSERT) {
           // Map<String, Object> params2 = new HashMap<>();
            //refCompany.ACC_REF_NO = db.queryForObject(" SELECT  S_AC_REF_COMPANY.NEXTVAL  FROM DUAL ", params2, String.class);
           refCompany.ACC_REF_NO = String.valueOf(keyDao.getPk("AC_REF_COMPANY"));
            parms.put("ACC_REF_NO", refCompany.ACC_REF_NO);
            sql.append("    INSERT INTO AC_REF_COMPANY (");
            sql.append("    ACC_REF_NO,");
            sql.append("    REF_NO,");
            sql.append("    SS_CREATOR,");
             sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO )");
            sql.append("    VALUES ( :ACC_REF_NO,");
            sql.append("    :REF_NO,");
            sql.append("    :SS_CREATOR,");
             sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO )");

            db.update(sql.toString(), parms);
            refCompany.SQL_STATE = KEY.SQL_UPDATE;

        } else if (refCompany.SQL_STATE == KEY.SQL_UPDATE) {
            sql.append("    UPDATE AC_REF_COMPANY SET ");
            //  sql.append("    REF_NO = :REF_NO,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("    SS_OG_NO = :SS_OG_NO,");
           // sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE ACC_REF_NO = :ACC_REF_NO");
            db.update(sql.toString(), parms);

        } else if (refCompany.SQL_STATE == KEY.SQL_DELETE) {
            sql.append(" DELETE FROM AC_REF_COMPANY  WHERE ACC_REF_NO =:ACC_REF_NO");
            db.update(sql.toString(), parms);
        }
        // refCompany.SQL_STATE = KEY.SQL_UPDATE;
        return refCompany;
    }
    
    @Override
    @Transactional
    public String referenceDelete(String refNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_REF_COMPANY  WHERE REF_NO=:REF_NO");
        parms.put("REF_NO", refNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_REFCENTER  WHERE REF_NO=:REF_NO");
        parms.put("REF_NO", refNo);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }

}
