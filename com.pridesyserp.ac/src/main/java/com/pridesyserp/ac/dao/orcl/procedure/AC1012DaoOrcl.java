/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1012Dao;
import com.pridesyserp.ac.model.Nature;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.utils.ParserUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class AC1012DaoOrcl implements AC1012Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;
        @Autowired
    private KeyDao keyDao;

    @Autowired
    public AC1012DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

  
    @Override
    public Nature saveNature(Nature nature) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("NATURE_NO", nature.NATURE_NO);
        parms.put("NATURE_NAME", nature.NATURE_NAME);
        parms.put("NATURE_CODE", nature.NATURE_CODE);
        parms.put("NATURE_TYPE", nature.NATURE_TYPE);
        parms.put("SL_NO", nature.SL_NO);
        parms.put("SS_CREATOR", nature.SS_CREATOR);
        parms.put("SS_CREATED_ON", nature.SS_CREATED_ON);
        parms.put("SS_MODIFIER", nature.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", nature.SS_MODIFIED_ON);
        parms.put("SS_OG_NO", nature.SS_OG_NO);
        parms.put("COMPANY_NO", nature.COMPANY_NO);

        if (nature.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
            nature.NATURE_NO = String.valueOf(keyDao.getPk("AC_NATURE"));
            parms.put("NATURE_NO", nature.NATURE_NO);
            sql.append("INSERT INTO AC_NATURE (NATURE_NO,");
            sql.append("NATURE_NAME,");
            sql.append("NATURE_CODE,");
            sql.append("NATURE_TYPE,");
            sql.append("SL_NO,");
            sql.append("SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("SS_OG_NO,");
            sql.append("COMPANY_NO)");
            sql.append("VALUES (:NATURE_NO,");
            sql.append(":NATURE_NAME,");
            sql.append(":NATURE_CODE,");
            sql.append(":NATURE_TYPE,");
            sql.append(":SL_NO,");
            sql.append(":SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(":SS_OG_NO,");
            sql.append(":COMPANY_NO)");
            db.update(sql.toString(), parms);
        } else if (nature.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("  UPDATE AC_NATURE");
          //  sql.append("  SET NATURE_NO = :NATURE_NO,");
            sql.append(" SET NATURE_NAME = :NATURE_NAME,");
            sql.append("  NATURE_CODE = :NATURE_CODE,");
            sql.append("  NATURE_TYPE = :NATURE_TYPE,");
            sql.append("  SL_NO = :SL_NO,");
            sql.append("  SS_MODIFIER= :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("  SS_OG_NO = :SS_OG_NO,");
            //sql.append("  COMPANY_NO = :COMPANY_NO");
            sql.append("  WHERE NATURE_NO = :NATURE_NO");
            db.update(sql.toString(), parms);
        } else if (nature.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM  AC_NATURE  WHERE NATURE_NO=:NATURE_NO");
            db.update(sql.toString(), parms);
        }

        return nature;
    }

    @Override
    public Integer saveNatures(Map<String, Object> categotys, Long USER_NO, Long COMPANY_NO) {
        List categotyslist = (List<Map<String, Object>>) categotys.get("accountCategories");
        Map<String, Object> params;
        StringBuilder sql;
        for (Iterator it = categotyslist.iterator(); it.hasNext();) {
            sql = new StringBuilder();
            Map<String, Object> object = (Map<String, Object>) it.next();
            params = ParserUtils.mapCheckedNull(object);
            if (ParserUtils.getLong(params, "SQL_STATE") == KEY.SQL_INSERT) {
                sql.append("INSERT INTO AC_NATURE (NATURE_NO,");
                sql.append("NATURE_NAME,");
                sql.append("NATURE_CODE,");
                sql.append("NATURE_TYPE,");
                sql.append("SL_NO,");
                sql.append("SS_CREATOR,");
                sql.append("   SS_CREATED_ON,");
                sql.append("SS_OG_NO,");
                sql.append("COMPANY_NO)");
                sql.append("VALUES (S_AC_NATURE.NEXTVAL,");
                sql.append(":NATURE_NAME,");
                sql.append(":NATURE_CODE,");
                sql.append(":NATURE_TYPE,");
                sql.append(":SL_NO,");
                sql.append(":SS_CREATOR,");
                sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append(":SS_OG_NO,");
                sql.append(":COMPANY_NO)");

                params.put("SS_CREATOR", USER_NO);
                params.put("SS_OG_NO", COMPANY_NO);
                params.put("COMPANY_NO", COMPANY_NO);

                db.update(sql.toString(), params);

            } else if (ParserUtils.getLong(params, "SQL_STATE") == KEY.SQL_UPDATE) {
                sql.append("  UPDATE AC_NATURE");
                sql.append("  SET ");
                sql.append("  NATURE_NAME = :NATURE_NAME,");
                sql.append("  NATURE_CODE = :NATURE_CODE,");
                sql.append("  NATURE_TYPE = :NATURE_TYPE,");
                sql.append("  SL_NO = :SL_NO,");
                sql.append("  SS_MODIFIER= :SS_MODIFIER,");
               sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
               // sql.append("  SS_OG_NO = :SS_OG_NO,");
              //  sql.append("  COMPANY_NO = :COMPANY_NO");
                sql.append("  WHERE NATURE_NO = :NATURE_NO");

                params.put("SS_MODIFIER", USER_NO);
                params.put("SS_OG_NO", COMPANY_NO);
                params.put("COMPANY_NO", COMPANY_NO);
                params.put("NATURE_NO", ParserUtils.getString(params, "NATURE_NO"));
                db.update(sql.toString(), params);

            } else if (ParserUtils.getLong(params, "SQL_STATE") == KEY.SQL_DELETE) {
                sql.append(" DELETE FROM AC_NATURE WHERE NATURE_NO=:NATURE_NO");
                params.put("NATURE_NO", ParserUtils.getString(params, "NATURE_NO"));
                db.update(sql.toString(), params);
            }

        }
        return 1;
    }

    @Override
     @Transactional
    public Integer naturesDelete(String natureNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_NATURE  WHERE NATURE_NO=:NATURE_NO");
        parms.put("NATURE_NO", natureNo);
        db.update(sql.toString(), parms);
        // return db.queryForList(sql.toString(), parms);
        return 1;
    }
}
