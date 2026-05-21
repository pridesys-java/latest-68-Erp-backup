/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GRCommonDao;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Shahad Al Alam
 */
@Repository
public class GRCommonDaoOrcl implements GRCommonDao {

    private static Logger logger = LoggerFactory.getLogger(GR1196DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    private KeyDao keyDao;

    @Autowired
    public GRCommonDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getOurRefByBuyer(Map<String, Object> params) {


        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query here 
            sql.append(" SELECT o.OUR_REF,o.STYLE,o.ORDER_NO,o.BUYERSTYLE_NO,o.OUR_REF_NO");
            sql.append(" FROM GR_ORDER_V o");
            sql.append(" where o.BUYER_NO=nvl(:P_BUYER_NO");
            sql.append(" ,o.BUYER_NO)");
            sql.append(" ORDER BY 1");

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
