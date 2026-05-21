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
import com.pridesyserp.gr.dao.GR1404Dao;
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
public class GR1404DaoOrcl implements GR1404Dao {

    private static Logger logger = LoggerFactory.getLogger(GR1404DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public GR1404DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getSampleRegister(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append(" SELECT BUYER_NAME BUYER, STYLE, ITEM_NAME, SAMPLE_TYPE, INITIATOR, SMP_ID, SMP_NO ID,PRIORITY_LEVEL, SUBMIT_DATE, REQUEST_DATE, SAMPLE_STATUS FROM (SELECT t.*,ROWNUM AS rn FROM GR_SMP_V t WHERE 1=1 AND SUBMIT_DATE ");
            sql.append(" BETWEEN to_date(:START_DATE,'dd/mm/rrrr') AND to_date(:END_DATE,'dd/mm/rrrr') ");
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
