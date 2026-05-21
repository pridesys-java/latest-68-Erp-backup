/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1134Dao;
import com.pridesyserp.ac.model.Moneyschedule;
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
public class AC1134DaoOrcl implements AC1134Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;

    @Autowired
    SpRepo spRepo;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1134DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public Moneyschedule saveMoneyschedule(Moneyschedule data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("MONEYSCHEDULE_NO", data.MONEYSCHEDULE_NO);
        params.put("MONEYSCHEDULE_ID", data.MONEYSCHEDULE_ID);
        params.put("MONEYREQ_NO", data.MONEYREQ_NO);
        params.put("SCHEDULE_DATE", data.SCHEDULE_DATE);
        params.put("PAYABLE_AMOUNT", data.PAYABLE_AMOUNT);
        params.put("MONEYREQDTL_NO", data.MONEYREQDTL_NO);

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.MONEYSCHEDULE_NO = db.queryForObject(" SELECT S_AC_MONEYSCHEDULE.NEXTVAL  FROM DUAL ", params1, Long.class);

            params.put("MONEYSCHEDULE_NO", data.MONEYSCHEDULE_NO);
           data.MONEYSCHEDULE_ID = keyDao.getId("AC_MONEYSCHEDULE", "MONEYSCHEDULE_ID", data.MONEYSCHEDULE_NO , data.NewDate, "SCI", "Money_Req");
                params.put("MONEYSCHEDULE_ID", data.MONEYSCHEDULE_ID);
            sql.append("    INSERT INTO AC_MONEYSCHEDULE (");
            sql.append("    MONEYSCHEDULE_NO,");
            sql.append("    MONEYSCHEDULE_ID,");
            sql.append("    MONEYREQ_NO,");
            sql.append("    SCHEDULE_DATE,");
            sql.append("    PAYABLE_AMOUNT,");
            sql.append("    MONEYREQDTL_NO,");
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :MONEYSCHEDULE_NO,");
            sql.append("    :MONEYSCHEDULE_ID,");
            sql.append("    :MONEYREQ_NO,");
            sql.append("    :SCHEDULE_DATE,");
            sql.append("    :PAYABLE_AMOUNT,");
            sql.append("    :MONEYREQDTL_NO,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_MONEYSCHEDULE SET ");
            sql.append("    MONEYREQ_NO = :MONEYREQ_NO,");
            sql.append("    SCHEDULE_DATE = :SCHEDULE_DATE,");
            sql.append("    PAYABLE_AMOUNT = :PAYABLE_AMOUNT,");
            sql.append("    MONEYREQDTL_NO = :MONEYREQDTL_NO,");

            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

            sql.append("    WHERE MONEYSCHEDULE_NO = :MONEYSCHEDULE_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_MONEYSCHEDULE WHERE MONEYSCHEDULE_NO = :MONEYSCHEDULE_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }

}