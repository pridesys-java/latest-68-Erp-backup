/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.dao.AC1028Dao;
import com.pridesyserp.ac.model.RepSetupDtl;
import com.pridesyserp.ac.model.RepSetup;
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

@Repository
public class AC1028DaoOrcl implements AC1028Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
        @Lazy
    private KeyDao keyDao;

    @Autowired
    public AC1028DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public RepSetup saveRepositorySetup(RepSetup repositorySetup) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("RP_NO", repositorySetup.RP_NO);
        parms.put("REP_TYPE", repositorySetup.REP_TYPE);
        parms.put("RP_NAME", repositorySetup.RP_NAME);
        parms.put("DESCR", repositorySetup.DESCR);

        parms.put("SS_CREATOR", repositorySetup.SS_CREATOR);
        parms.put("SS_CREATED_ON", repositorySetup.SS_CREATED_ON);
        parms.put("SS_MODIFIER", repositorySetup.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", repositorySetup.SS_MODIFIED_ON);
        parms.put("COMPANY_NO", repositorySetup.COMPANY_NO);
        parms.put("SS_OG_NO", repositorySetup.SS_OG_NO);
        parms.put("SS_UPLOADED_ONBYTE", repositorySetup.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", repositorySetup.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", repositorySetup.SS_IS_UPLOADED);

        if (repositorySetup.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
            // Map<String, Object> params1 = new HashMap<>();
            //repositorySetup.RP_NO = db.queryForObject(" SELECT S_AC_REPSETUP.NEXTVAL  FROM DUAL ", params1, String.class);
            repositorySetup.RP_NO = String.valueOf(keyDao.getPk("AC_REPSETUP"));
            parms.put("RP_NO", repositorySetup.RP_NO);
            sql.append("    INSERT INTO AC_REPSETUP (");
            sql.append("    RP_NO,");
            sql.append("    REP_TYPE,");
            sql.append("    RP_NAME,");
            sql.append("    DESCR,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO )");
            sql.append("    VALUES ( :RP_NO,");
            sql.append("    :REP_TYPE,");
            sql.append("    :RP_NAME,");
            sql.append("    :DESCR,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO )");

            db.update(sql.toString(), parms);
            repositorySetup.SQL_STATE = KEY.SQL_UPDATE;
        } else if (repositorySetup.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("    UPDATE AC_REPSETUP SET ");
            //  sql.append("    REP_TYPE = :REP_TYPE,");
            sql.append("    RP_NAME = :RP_NAME,");
            sql.append("    DESCR = :DESCR,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            //sql.append("    SS_OG_NO = :SS_OG_NO,");
            // sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE RP_NO = :RP_NO");
            db.update(sql.toString(), parms);
            // repositorySetup.SQL_STATE = KEY.SQL_UPDATE;

        } else if (repositorySetup.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_REPSETUP WHERE RP_NO = :RP_NO ");
            db.update(sql.toString(), parms);
        }

        // insert statement
        repositorySetup.RP_NUMBER = repositorySetup.RP_NO;
        return repositorySetup;
    }

    @Override
    public RepSetupDtl saveRepositoryDtl(RepSetupDtl repositoryDtl) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("RPDTL_NO", repositoryDtl.RPDTL_NO);
        parms.put("RP_NO", repositoryDtl.RP_NO);
        parms.put("SL_NO", repositoryDtl.SL_NO);
        parms.put("BA_NO", repositoryDtl.BA_NO);

        parms.put("RP_ALIAS", repositoryDtl.RP_ALIAS);
        parms.put("FORMULA", repositoryDtl.FORMULA);

        parms.put("RP_SHOW_FLAG", repositoryDtl.RP_SHOW_FLAG);

        parms.put("SS_CREATOR", repositoryDtl.SS_CREATOR);
        parms.put("SS_OG_NO", repositoryDtl.SS_OG_NO);
        parms.put("COMPANY_NO", repositoryDtl.COMPANY_NO);
        parms.put("SS_MODIFIER", repositoryDtl.SS_MODIFIER);

        if (repositoryDtl.SQL_STATE == KEY.SQL_INSERT) {
            //     Map<String, Object> params1 = new HashMap<>();
            //  Map<String, Object> params2 = new HashMap<>();
            //repositoryDtl.RPDTL_NO = db.queryForObject(" SELECT  S_AC_REPSETUPDTL.NEXTVAL  FROM DUAL ", params1, String.class);
            repositoryDtl.RPDTL_NO = String.valueOf(keyDao.getPk("AC_REPSETUPDTL"));
            parms.put("RPDTL_NO", repositoryDtl.RPDTL_NO);
            // String xx= repositoryDtl.RP_NO;
            StringBuilder sql3 = new StringBuilder();
            sql3.append("    SELECT NVL(MAX(SL_NO),0)+1 SL");
            sql3.append("    FROM AC_REPSETUPDTL");
            sql3.append("    WHERE RP_NO=:RP_NO");
            Map<String, Object> parms3 = new HashMap<String, Object>();
            parms3.put("RP_NO", repositoryDtl.RP_NO);

            Map result = db.queryForMap(sql3.toString(), parms3);
            parms3.putAll(result);
            repositoryDtl.SL_NO = ParserUtils.getLong(result, "SL").longValue();
            parms.put("SL_NO", repositoryDtl.SL_NO);

            sql.append("    INSERT INTO AC_REPSETUPDTL (");
            sql.append("    RPDTL_NO,");
            sql.append("    RP_NO,");
            sql.append("    SL_NO,");
            sql.append("    BA_NO,");
            sql.append("    RP_ALIAS,");
            sql.append("    FORMULA,");
            sql.append("    RP_SHOW_FLAG,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO )");
            sql.append("    VALUES ( :RPDTL_NO,");
            sql.append("    :RP_NO,");
            sql.append("    :SL_NO,");
            sql.append("    :BA_NO,");
            sql.append("    :RP_ALIAS,");
            sql.append("    :FORMULA,");
            sql.append("    :RP_SHOW_FLAG,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO )");

            db.update(sql.toString(), parms);
            repositoryDtl.SQL_STATE = KEY.SQL_UPDATE;

        } else if (repositoryDtl.SQL_STATE == KEY.SQL_UPDATE) {
            sql.append("    UPDATE AC_REPSETUPDTL SET ");
            sql.append("    RP_NO = :RP_NO,");
            sql.append("    SL_NO = :SL_NO,");
            sql.append("    BA_NO = :BA_NO,");
            sql.append("    RP_ALIAS = :RP_ALIAS,");
            sql.append("    FORMULA = :FORMULA,");
            sql.append("    RP_SHOW_FLAG = :RP_SHOW_FLAG,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            //  sql.append("    SS_OG_NO = :SS_OG_NO,");
            //sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE RPDTL_NO = :RPDTL_NO");
            db.update(sql.toString(), parms);

        } else if (repositoryDtl.SQL_STATE == KEY.SQL_DELETE) {
            sql.append(" DELETE FROM AC_REPSETUPDTL WHERE RPDTL_NO = :RPDTL_NO");
            db.update(sql.toString(), parms);
        }

        return repositoryDtl;
    }

    @Override
    @Transactional
    public String RepositoryDelete(String rpNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_REPSETUPDTL WHERE RP_NO=:RP_NO");
        parms.put("RP_NO", rpNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_REPSETUP  WHERE RP_NO=:RP_NO");
        parms.put("RP_NO", rpNo);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }

}
