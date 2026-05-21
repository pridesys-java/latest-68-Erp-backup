package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1710Dao;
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
public class GR1710DaoOrcl implements GR1710Dao {

    private static Logger logger = LoggerFactory.getLogger(GR1710DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public GR1710DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getProductionPlanRegister(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append(" SELECT   LINE_NAME, SL_NO, STYLE,BUYER_NAME BUYER, OUR_REF, MERCHANDISER, PLAN_NO,");
            sql.append(" BATCH_NAME BATCH_NO, PP_YDS_REQ, SAM SMV, PPH, ORDER_QTY, PLAN_QTY, TO_CHAR (PCD) PCD,");
            sql.append(" DURATION, TO_CHAR (START_DATE) START_DT, TO_CHAR (FINISH_DATE) FINISH_DT, TO_CHAR (DEL_DATE) DEL_DT,");
            sql.append(" EFFICIENCY, MOS, SEWINGPLAN_ID PLAN_ID, SEWINGPLAN_NO PLAN_DTL_ID, LINE_NO LINE_ID");
            sql.append(" FROM GR_SEWINGPLAN_V");
            sql.append(" WHERE FINISH_DATE BETWEEN TO_DATE (:START_MONTH, 'DD/MM/RR')");
            sql.append(" AND TO_DATE (:END_MONTH, 'DD/MM/RR')");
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

    @Override
    public List<Map<String, Object>> getPoDetails(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" select  o.BUYER,o.our_ref,o.style,o.SEASON_NAME, d2.PROJECTION_LOT projection_lot,regexp_replace(");
            sql.append(" LISTAGG (d6.item_color, ',') WITHIN GROUP (ORDER BY d3.orderdtl_no)");
            sql.append(" ,'([^,]+)(,\\1)*(,|$)', '\\1\\3'");
            sql.append(" ) item_color,sum(d3.SIZE_TOTAL) order_qty,");
            sql.append(" F_GR_SUGG_BATCH_NAME(d2.PROJECTION_LOT) batch_name,con.DEF_EXTRA_CUT_PCT extra_cut_pct,");
            sql.append(" LISTAGG(d3.ORDERSIZEDTL_NO, ',') WITHIN GROUP (ORDER BY d3.orderdtl_no) pid_03s,");
            sql.append(" d3.orderdtl_no,o.ORDER_NO                ");
            sql.append(" from GR_ORDER_V o, GR_ORDERDTL d2,GR_ORDERSIZEDTL d3,GR_ORDERCOLOR d6,(select DEF_EXTRA_CUT_PCT");
            sql.append(" from GR_CONFIG c");
            sql.append(" where rownum=1) con");
            sql.append(" where o.ORDER_NO=d2.order_no");
            sql.append(" and d2.ORDERDTL_NO=d3.orderdtl_no ");
            sql.append(" and d3.ordercolor_no=d6.pid ");
            sql.append(" and INSTR(','||?||',',','||D3.ORDERSIZEDTL_NO||',')>0");
            sql.append(" group by o.BUYER,o.our_ref,o.style,d2.PROJECTION_LOT ,d3.orderdtl_no,con.DEF_EXTRA_CUT_PCT,o.SEASON_NAME,o.ORDER_NO");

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
