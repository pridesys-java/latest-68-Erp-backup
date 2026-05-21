/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.hr.dto.Hr1040Dto;
import com.pridesyserp.hr.dao.HR1042Dao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * Increment Held-HR_1041 HR_1042 Suspension
 */
@Repository
public class HR1042DaoOrcl implements HR1042Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public HR1042DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Hr1040Dto saveFaultManagement(Hr1040Dto faultManagement) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("FAULTMANAGEMENT_NO", faultManagement.FAULTMANAGEMENT_NO);
        params.put("EMP_NO", faultManagement.EMP_NO);
        params.put("FROM_DATE", faultManagement.FROM_DATE);
        params.put("TO_DATE", faultManagement.TO_DATE);
        params.put("TRAN_DATE", faultManagement.TRAN_DATE);
        params.put("REASON", faultManagement.REASON);
        params.put("SS_CREATED_ON", faultManagement.SS_CREATED_ON);
        params.put("SS_OG_NO", faultManagement.SS_OG_NO);
        params.put("SS_MODIFIER", faultManagement.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", faultManagement.SS_MODIFIED_ON);
        params.put("FAULT_TYPE", faultManagement.FAULT_TYPE);
        params.put("ISSUED_BY", faultManagement.EMP_NO);
        params.put("BU_NO", faultManagement.BU_NO);
        params.put("REF_SHOWCAUSE_NO", faultManagement.REF_SHOWCAUSE_NO);
        params.put("SS_CREATOR", faultManagement.SS_CREATOR);
        params.put("PS_NODE_ID", faultManagement.PS_NODE_ID);
        //params.put("SETTLEMENT_BY_NAME", faultManagement.SETTLEMENT_BY_NAME);
        params.put("COMPANY_NO", faultManagement.COMPANY_NO);

        params.put("EMP_NAME_ID", faultManagement.EMP_NAME_ID);
        params.put("JOBTITLE_NO", faultManagement.JOBTITLE_NO);
        params.put("JOBTITLE", faultManagement.JOBTITLE);

        params.put("LETTER_ISSUED_BY_NAME", faultManagement.EMP_NAME_ID);
        params.put("LETTER_RCV_BY_NAME", faultManagement.LETTER_RCV_BY_NAME);
        params.put("LETTER_DESC", faultManagement.LETTER_DESC);

        params.put("LETTER_TYPE_NO", faultManagement.LETTER_TYPE_NO);
        params.put("LETTER_SEND_DATE", faultManagement.LETTER_SEND_DATE);
        params.put("REF_SHOWCAUSE_NO", faultManagement.REF_SHOWCAUSE_NO);
        params.put("LETTER_RCV_DATE", faultManagement.LETTER_RCV_DATE);
        params.put("LETTER_RCV_BY", faultManagement.LETTER_RCV_BY);

        params.put("ALLOCATE_MANPOWER", faultManagement.ALLOCATE_MANPOWER);
        params.put("LETTER_NO", faultManagement.LETTER_NO);
        params.put("EMP_ID", faultManagement.EMP_ID);

        if (faultManagement.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            faultManagement.FAULTMANAGEMENT_NO = db.queryForObject(" SELECT S_HR_FAULTMANAGEMENT.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("FAULTMANAGEMENT_NO", faultManagement.FAULTMANAGEMENT_NO);
            sql.append("  INSERT INTO HR_FAULTMANAGEMENT (FAULTMANAGEMENT_NO,");
            sql.append("  EMP_NO,");
            sql.append("  FROM_DATE,");
            sql.append("  TO_DATE,");
            sql.append("  TRAN_DATE,");
            sql.append("  REASON,");
            sql.append("  FAULT_TYPE,");
            sql.append("  ISSUED_BY,");
            sql.append("  BU_NO,");
            sql.append("  LETTER_NO,");
            sql.append("  LETTER_RCV_DATE,");
            sql.append("  LETTER_RCV_BY,");
            sql.append("  LETTER_TYPE_NO,");
            sql.append("  LETTER_SEND_DATE,");
            sql.append("  REF_SHOWCAUSE_NO,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:FAULTMANAGEMENT_NO,");
            sql.append("  :EMP_NO,");
            sql.append("  :FROM_DATE,");
            sql.append("  :TO_DATE,");
            sql.append("  :TRAN_DATE,");
            sql.append("  :REASON,");
            sql.append("  :FAULT_TYPE,");
            sql.append("  :ISSUED_BY,");
            sql.append("  :BU_NO,");
            sql.append("  :LETTER_NO,");
            sql.append("  :LETTER_RCV_DATE,");
            sql.append("  :LETTER_RCV_BY,");
            sql.append("  :LETTER_TYPE_NO,");
            sql.append("  :LETTER_SEND_DATE,");
            sql.append("  :REF_SHOWCAUSE_NO,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            faultManagement.SQL_STATE = KEY.SQL_UPDATE;

        } else if (faultManagement.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE HR_FAULTMANAGEMENT");
            sql.append(" SET EMP_NO = :EMP_NO,");
            sql.append(" FROM_DATE = :FROM_DATE,");
            sql.append(" TO_DATE = :TO_DATE,");
            sql.append(" TRAN_DATE = :TRAN_DATE,");
            sql.append(" REASON  = :REASON ,");
            sql.append(" FAULT_TYPE = :FAULT_TYPE,");
            sql.append(" ISSUED_BY  = :ISSUED_BY ,");
            sql.append(" LETTER_NO= :LETTER_NO,");
            sql.append(" BU_NO  = :BU_NO,");
            sql.append("  LETTER_RCV_DATE=:LETTER_RCV_DATE,");
            sql.append(" LETTER_RCV_BY= :LETTER_RCV_BY,");
            sql.append("  LETTER_TYPE_NO=:LETTER_TYPE_NO,");
            sql.append(" LETTER_SEND_DATE= :LETTER_SEND_DATE,");
            sql.append(" REF_SHOWCAUSE_NO= :REF_SHOWCAUSE_NO,");

            sql.append(" SS_OG_NO = :SS_OG_NO,");
                sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            //   sql.append(" SS_COMPANY_NO = :SS_COMPANY_NO");
            sql.append(" WHERE FAULTMANAGEMENT_NO = :FAULTMANAGEMENT_NO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        } else if (faultManagement.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM HR_FAULTMANAGEMENT WHERE FAULTMANAGEMENT_NO = :FAULTMANAGEMENT_NO");
            db.update(sql.toString(), params);
        }

        return faultManagement;

    }
}
