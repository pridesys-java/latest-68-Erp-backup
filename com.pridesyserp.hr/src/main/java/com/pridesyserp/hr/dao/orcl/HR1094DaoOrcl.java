/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.hr.dao.HR1094Dao;
import com.pridesyserp.hr.dto.HRlineDto;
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
public class HR1094DaoOrcl implements HR1094Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public HR1094DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public HRlineDto save(HRlineDto faultManagement) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("LINE_NO", faultManagement.LINE_NO);
        params.put("LINE_ID", faultManagement.LINE_ID);
        params.put("BU_TYPE_NO", faultManagement.BU_TYPE_NO);
        params.put("LINE_NAME", faultManagement.LINE_NAME);
        params.put("UNIT_ID", faultManagement.UNIT_ID);
        params.put("FLOOR_NO", faultManagement.FLOOR_NO);
        params.put("SS_CREATED_ON", faultManagement.SS_CREATED_ON);
        params.put("SS_OG_NO", faultManagement.SS_OG_NO);
        params.put("SS_MODIFIER", faultManagement.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", faultManagement.SS_MODIFIED_ON);
        params.put("REMARKS", faultManagement.REMARKS);
        params.put("POSITION", faultManagement.POSITION);
        params.put("OPERATOR", faultManagement.OPERATOR);
        params.put("HELPER", faultManagement.HELPER);
        params.put("SS_CREATOR", faultManagement.SS_CREATOR);
        params.put("PS_NODE_ID", faultManagement.PS_NODE_ID);
        //params.put("SETTLEMENT_BY_NAME", faultManagement.SETTLEMENT_BY_NAME);
        params.put("COMPANY_NO", faultManagement.COMPANY_NO);

        params.put("IRONMAN", faultManagement.IRONMAN);
        params.put("OTHERS", faultManagement.OTHERS);
        params.put("UNIT_GROUP", faultManagement.UNIT_GROUP);

        params.put("NLS_LINE_NAME", faultManagement.NLS_LINE_NAME);
        params.put("LINE_SL", faultManagement.LINE_SL);
        params.put("LINE_ALIAS", faultManagement.LINE_ALIAS);

        params.put("LINE_TYPE", faultManagement.LINE_TYPE);
        params.put("FLOOR_NAME", faultManagement.FLOOR_NAME);
        params.put("COMPANY_NAME", faultManagement.COMPANY_NAME);
        params.put("COMPANY_ALIAS", faultManagement.COMPANY_ALIAS);
        

        if (faultManagement.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
           // faultManagement.LINE_NO = db.queryForObject(" SELECT S_HR_LINE.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("LINE_NO", faultManagement.LINE_NO);
            sql.append("  INSERT INTO HR_LINE (LINE_NO,");
            sql.append("  LINE_ID,");
            sql.append("  BU_TYPE_NO,");
            sql.append("  LINE_NAME,");
            sql.append("  UNIT_ID,");
            sql.append("  FLOOR_NO,");
            sql.append("  REMARKS,");
            sql.append("  POSITION,");
            sql.append("  OPERATOR,");
            sql.append("  HELPER,");
            sql.append("  IRONMAN,");
            sql.append("  OTHERS,");
            sql.append("  UNIT_GROUP,");
            sql.append("  NLS_LINE_NAME,");
            sql.append("  LINE_SL,");
            sql.append("  LINE_ALIAS,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:LINE_NO,");
            sql.append("  :LINE_ID,");
           sql.append("  :BU_TYPE_NO,");
            sql.append("  :LINE_NAME,");
            sql.append("  :UNIT_ID,");
            sql.append("  :FLOOR_NO,");
            sql.append("  :REMARKS,");
            sql.append("  :POSITION,");
            sql.append("  :OPERATOR,");
            sql.append("  :HELPER,");
            sql.append("  :IRONMAN,");
            sql.append("  :OTHERS,");
            sql.append("  :UNIT_GROUP,");
            sql.append("  :NLS_LINE_NAME,");
            sql.append("  :LINE_SL,");
            sql.append("  :LINE_ALIAS,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            faultManagement.SQL_STATE = KEY.SQL_UPDATE;

        } else if (faultManagement.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE HR_LINE");
            sql.append(" SET BU_TYPE_NO = :BU_TYPE_NO,");
            sql.append(" LINE_NAME = :LINE_NAME,");
            sql.append(" UNIT_ID = :UNIT_ID,");
            sql.append(" FLOOR_NO = :FLOOR_NO,");
            sql.append(" REMARKS  = :REMARKS ,");
            sql.append(" POSITION = :POSITION,");
            sql.append(" OPERATOR  = :OPERATOR ,");
            sql.append(" HELPER= :HELPER,");
            sql.append(" IRONMAN  = :IRONMAN,");
            sql.append("  UNIT_GROUP=:UNIT_GROUP,");
            sql.append(" NLS_LINE_NAME= :NLS_LINE_NAME,");
            sql.append("  LINE_SL=:LINE_SL,");
            sql.append(" LINE_ALIAS= :LINE_ALIAS,");          

            sql.append(" SS_OG_NO = :SS_OG_NO,");
               sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            //   sql.append(" SS_COMPANY_NO = :SS_COMPANY_NO");
            sql.append(" WHERE LINE_NO = :LINE_NO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        } else if (faultManagement.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM HR_LINE WHERE LINE_NO = :LINE_NO");
            db.update(sql.toString(), params);
        }

        return faultManagement;

    }
}
