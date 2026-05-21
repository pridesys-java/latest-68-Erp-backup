/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR2701Dao;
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
public class GR2701DaoOrcl implements GR2701Dao {

    private static Logger logger = LoggerFactory.getLogger(GR2701DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public GR2701DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getProductionPlan(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append(" SELECT * FROM");
            sql.append(" (SELECT O.BUYER_NAME BUYER, O.OUR_REF, O.STYLE, BT.BATCH_NAME BATCH_NO, BT.BATCH_QTY, TO_CHAR(BT.DEL_DATE) as DEL_DT,");
            sql.append(" TO_CHAR(BT.PCD) as PCD, O.BUYER_NO BUYER_ID, O.ORDER_NO PID_01, BT.PRODBATCH_NO BATCH_ID,");
            sql.append(" CASE");
            sql.append(" WHEN NVL (BT.BATCH_STATUS_NO, 0) <> 1");
            sql.append(" THEN 'CLOSED'");
            sql.append(" WHEN SH.PRODBATCH_NO IS NOT NULL");
            sql.append(" THEN 'SHIPMENT'");
            sql.append(" WHEN SI.PRODBATCH_NO IS NOT NULL");
            sql.append(" THEN 'SEWING'");
            sql.append(" WHEN CT.PRODBATCH_NO IS NOT NULL");
            sql.append(" THEN 'CUTTING'");
            sql.append(" ELSE 'BATCH CREATED'");
            sql.append(" END STATUS_DESC,");
            sql.append(" CASE");
            sql.append(" WHEN NVL (BT.BATCH_STATUS_NO, 0) <> 1");
            sql.append(" THEN 6");
            sql.append(" WHEN SH.PRODBATCH_NO IS NOT NULL");
            sql.append(" THEN 5");
            sql.append(" WHEN SI.PRODBATCH_NO IS NOT NULL");
            sql.append(" THEN 4");
            sql.append(" WHEN CT.PRODBATCH_NO IS NOT NULL");
            sql.append(" THEN 3");
            sql.append(" ELSE 1");
            sql.append(" END STATUS");
            sql.append(" FROM GR_ORDER_V O,");
            sql.append(" GR_PRODBATCH_V BT,");
            sql.append(" (SELECT DISTINCT PC.PRODBATCH_NO");
            sql.append(" FROM GR_CUT PC");
            sql.append(" WHERE PC.PRODBATCH_NO IS NOT NULL) CT,");
            sql.append(" (SELECT DISTINCT PRODBATCH_NO");
            sql.append(" FROM GR_LINEINPUT");
            sql.append(" WHERE PRODBATCH_NO IS NOT NULL) SI,");
            sql.append(" (SELECT DISTINCT D3.PRODBATCH_NO");
            sql.append(" FROM GR_EXFACTDTL E, GR_ORDERSIZEDTL D3");
            sql.append(" WHERE E.ORDERSIZEDTL_NO = D3.ORDERSIZEDTL_NO AND D3.PRODBATCH_NO IS NOT NULL) SH");
            sql.append(" WHERE O.ORDER_NO = BT.ORDER_NO");
            sql.append(" AND BT.PRODBATCH_NO = CT.PRODBATCH_NO(+)");
            sql.append(" AND BT.PRODBATCH_NO = SI.PRODBATCH_NO(+)");
            sql.append(" AND BT.PRODBATCH_NO = SH.PRODBATCH_NO(+)");
            sql.append(" AND O.ACTIVE_FLAG = 1 AND LOWER(O.BUYER_NAME) LIKE LOWER('%'||NVL(:BUYER,LOWER(O.BUYER_NAME))||'%')");
            sql.append(" ORDER BY O.BUYER_NO,BT.DEL_DATE");
            sql.append(" ) WHERE STATUS<>6");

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
