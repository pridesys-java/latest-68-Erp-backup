/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1322Dao;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class GR1322DaoOrcl implements GR1322Dao {

    private static Logger logger = LoggerFactory.getLogger(GR1322DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public GR1322DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getSampleRegisterForMerchandiser(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append(" SELECT * FROM (SELECT t.ID, t.BUYER, t.STYLE, t.ITEM_NAME, ");
            sql.append(" t.SAMPLE_TYPE, t.INITIATOR, t.SMP_ID, t.PRIORITY_LEVEL, TO_CHAR(t.SUBMIT_DATE) SUBMIT_DATE, ");
            sql.append(" TO_CHAR(t.REQUEST_DATE) REQUEST_DATE, t.SAMPLE_STATUS, ROWNUM AS rn FROM GR_SMP_V t,");
            sql.append(" gr_user u WHERE 1=1 AND t.INITIATOR = u.USER_NAME ");
            sql.append(" AND ( UPPER(INITIATOR) = :USER_NO OR :USER_TYPE ='A' ");
            sql.append(" OR (u.SS_CREATOR IN(SELECT SS_CREATOR FROM gr_user_superiors ");
            sql.append(" WHERE SUPERIOR_ID = :USER_NO UNION ALL");
            sql.append(" SELECT SS_CREATOR FROM gr_user_allows WHERE ALLOW_USER_ID = :USER_NO )) ) ");
            sql.append(" ORDER BY SUBMIT_DATE DESC )");

            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

}
