/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1066Dao;
import com.pridesyserp.ac.model.Particular;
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
 * @author LENOVO
 */
@Repository
public class AC1066DaoOrcl implements AC1066Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1066DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

      @Override
    public Particular saveParticular(Particular data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("PARTICULAR_NO", data.PARTICULAR_NO);
        params.put("PARTICULAR", data.PARTICULAR);
        params.put("DESCR", data.DESCR);
        params.put("IF_SUPPLIER_REQUIRED", data.IF_SUPPLIER_REQUIRED);
        params.put("CONDITIONS", data.CONDITIONS);        

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.PARTICULAR_NO = db.queryForObject(" SELECT S_AC_PARTICULAR.NEXTVAL  FROM DUAL ", params1, Long.class);

            params.put("PARTICULAR_NO", data.PARTICULAR_NO);
            sql.append("    INSERT INTO AC_PARTICULAR (");
            sql.append("    PARTICULAR_NO,");
            sql.append("    PARTICULAR,");
            sql.append("    DESCR,");
            sql.append("    IF_SUPPLIER_REQUIRED,");
            sql.append("    CONDITIONS,");                
            sql.append("    COMPANY_NO,");            
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :PARTICULAR_NO,");
            sql.append("    :PARTICULAR,");
            sql.append("    :DESCR,");
            sql.append("    :IF_SUPPLIER_REQUIRED,");
            sql.append("    :CONDITIONS,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

              sql.append("    UPDATE AC_PARTICULAR SET ");
              sql.append("    PARTICULAR = :PARTICULAR,");
              sql.append("    DESCR = :DESCR,");
              sql.append("    IF_SUPPLIER_REQUIRED = :IF_SUPPLIER_REQUIRED,");
              sql.append("    CONDITIONS = :CONDITIONS,");

              sql.append("    SS_MODIFIER = :SS_MODIFIER,");
              sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

              sql.append("    WHERE PARTICULAR_NO = :PARTICULAR_NO");
              db.update(sql.toString(), params);

          } else if (data.SQL_STATE == KEY.SQL_DELETE) {

              sql.append(" DELETE FROM AC_PARTICULAR WHERE PARTICULAR_NO = :PARTICULAR_NO");
              db.update(sql.toString(), params);
          }
          return data;
    }

}
