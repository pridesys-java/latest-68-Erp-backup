/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.config.AppConfig;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.DateUtils;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.gr.dao.GR2702Dao;
import java.sql.Types;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import oracle.jdbc.OracleConnection;
import oracle.jdbc.OracleTypes;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class GR2702DaoOrcl implements GR2702Dao {

	private static Logger logger = LoggerFactory.getLogger(GR2702DaoOrcl.class);
	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;

	@Autowired
	AuthService auth;

	@Autowired
	private JdbcTemplate jt;

	@Autowired
	public GR2702DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public List<Map<String, Object>> getProductionPlanRegister(Map<String, Object> params) {

		String startDate = DateUtils.getMinDate(ParserUtils.getString(params, KEY.START_MONTH));
		String endDate = DateUtils.getMaxDate(ParserUtils.getString(params, KEY.END_MONTH));

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query hduere
			sql.append(" SELECT   LINE_NAME, SL_NO, STYLE,BUYER_NAME BUYER, OUR_REF, MERCHANDISER, PLAN_NO,");
			sql.append(" BATCH_NAME BATCH_NO, PP_YDS_REQ, SAM SMV, PPH, ORDER_QTY, PLAN_QTY, TO_CHAR (PCD) PCD,");
			sql.append(
					" DURATION, TO_CHAR (START_DATE) START_DT, TO_CHAR (FINISH_DATE) FINISH_DT, TO_CHAR (DEL_DATE) DEL_DT,");
			sql.append(" EFFICIENCY, MOS, SEWINGPLAN_ID PLAN_ID, SEWINGPLAN_NO PLAN_DTL_ID, LINE_NO LINE_ID");
			sql.append(" FROM GR_SEWINGPLAN_V");
			sql.append(" WHERE FINISH_DATE BETWEEN TO_DATE (:startDate, 'DD/MM/RR')");
			sql.append(" AND TO_DATE (:endDate, 'DD/MM/RR')");
			sql.append(" ORDER BY 1");

			Map<String, Object> param = new HashMap<>();
			param.put("startDate", startDate);
			param.put("endDate", endDate);

			return db.queryForList(sql.toString(), param);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getPoDetails(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					" select  o.BUYER,o.our_ref,o.style,o.SEASON_NAME, d2.PROJECTION_LOT projection_lot,regexp_replace(");
			sql.append(" LISTAGG (d6.item_color, ',') WITHIN GROUP (ORDER BY d3.orderdtl_no)");
			sql.append(" ,'([^,]+)(,\\1)*(,|$)', '\\1\\3'");
			sql.append(" ) item_color,sum(d3.SIZE_TOTAL) order_qty,");
			sql.append(" F_GR_SUGG_BATCH_NAME(d2.PROJECTION_LOT) batch_name,con.DEF_EXTRA_CUT_PCT extra_cut_pct,");
			sql.append(" LISTAGG(d3.ORDERSIZEDTL_NO, ',') WITHIN GROUP (ORDER BY d3.orderdtl_no) pid_03s,");
			sql.append(" d3.orderdtl_no,o.ORDER_NO                ");
			sql.append(
					" from GR_ORDER_V o, GR_ORDERDTL d2,GR_ORDERSIZEDTL d3,GR_ORDERCOLOR d6,(select DEF_EXTRA_CUT_PCT");
			sql.append(" from GR_CONFIG c");
			sql.append(" where rownum=1) con");
			sql.append(" where o.ORDER_NO=d2.order_no");
			sql.append(" and d2.ORDERDTL_NO=d3.orderdtl_no ");
			sql.append(" and d3.ordercolor_no=d6.pid ");
			sql.append(" and INSTR(','||?||',',','||D3.ORDERSIZEDTL_NO||',')>0");
			sql.append(
					" group by o.BUYER,o.our_ref,o.style,d2.PROJECTION_LOT ,d3.orderdtl_no,con.DEF_EXTRA_CUT_PCT,o.SEASON_NAME,o.ORDER_NO");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getCapacityUtilization() {
		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query hduere
			sql.append(" SELECT   buyer, buyer_id, t1.buyer_month, year_month, month_no, week_no_01,");
			sql.append(" week_no, qty, req_line_hr, t2.reserve_qty, 5200 capacity_line_hr");
			sql.append(" FROM (SELECT   ' ' || b.buyer_alias buyer, d1.buyer_no buyer_id,");
			sql.append(" d1.buyer_no");
			sql.append(" || '-'");
			sql.append(" || TO_CHAR (d2.del_date, 'YYMM') buyer_month,");
			sql.append(" TO_CHAR (d2.del_date, 'YYMM') year_month,");
			sql.append(" TO_CHAR (d2.del_date, 'MON-YY') month_no,");
			sql.append(" TO_CHAR (d2.del_date, 'YY/WW') week_no_01,");
			sql.append(" TO_CHAR (d2.del_date, 'WW') week_no, SUM (d2.po_qty) qty,");
			sql.append(" ROUND (SUM (d2.po_qty / NVL (d1.hourly_prod, 150))");
			sql.append(" ) req_line_hr");
			sql.append(" FROM GR_ORDERDTL d2, GR_ORDER d1, gr_buyer_v b, GR_OUR_REF o");
			sql.append(" WHERE d2.order_no = d1.ORDER_NO");
			sql.append(" AND d1.buyer_no = b.buyer_no");
			sql.append(" AND d1.our_ref_no = o.our_ref_no      ");
			sql.append(" AND d2.del_date BETWEEN SYSDATE AND SYSDATE + 180");
			sql.append(" GROUP BY b.buyer_alias,");
			sql.append(" d1.buyer_no,");
			sql.append(" TO_CHAR (d2.del_date, 'YYMM'),");
			sql.append(" TO_CHAR (d2.del_date, 'MON-YY'),");
			sql.append(" TO_CHAR (d2.del_date, 'YY/WW'),");
			sql.append(" TO_CHAR (d2.del_date, 'WW')) t1,");
			sql.append(" (SELECT      r.buyer_no");
			sql.append(" || '-'");
			sql.append(" || SUBSTR (r.YEAR, LENGTH (r.YEAR) - 1, 2)");
			sql.append(" || r.MONTH buyer_month,");
			sql.append(" SUM (NVL (r.casual_qty, 0) + NVL (r.formal_qty, 0)");
			sql.append(" ) reserve_qty");
			sql.append(" FROM GR_QTNRESERVATION r");
			sql.append(" GROUP BY    r.buyer_no");
			sql.append(" || '-'");
			sql.append(" || SUBSTR (r.YEAR, LENGTH (r.YEAR) - 1, 2)");
			sql.append(" || r.MONTH) t2");
			sql.append(" WHERE t1.buyer_month = t2.buyer_month(+)");
			sql.append(" ORDER BY year_month, week_no, buyer");

			Map<String, Object> params = new HashMap<>();

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getCapacityUtilizationSummery() {
		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query hduere
			sql.append(" SELECT   *");
			sql.append(" FROM (SELECT   month_no, SUM (qty) qty, SUM (req_line_hr) req_line_hr,");
			sql.append(" year_month, 5200 capacity_line_hr");
			sql.append(" FROM (SELECT      d1.buyer_no");
			sql.append(" || '-'");
			sql.append(" || TO_CHAR (d2.del_date, 'YYMM') buyer_month,");
			sql.append(" TO_CHAR (d2.del_date, 'YYMM') year_month,");
			sql.append(" TO_CHAR (d2.del_date, 'MON-YY') month_no,");
			sql.append(" SUM (d2.po_qty) qty,");
			sql.append(" ROUND (SUM (d2.po_qty / NVL (d1.hourly_prod, 150))");
			sql.append(" ) req_line_hr");
			sql.append(" FROM GR_ORDERDTL d2,");
			sql.append(" GR_ORDER d1,");
			sql.append(" gr_buyer_v b,");
			sql.append(" GR_OUR_REF o");
			sql.append(" WHERE d2.order_no = d1.ORDER_NO");
			sql.append(" AND d1.buyer_no = b.buyer_no");
			sql.append(" AND d1.our_ref_no = o.our_ref_no   ");
			sql.append(" AND d2.del_date BETWEEN SYSDATE AND SYSDATE + 180");
			sql.append(" GROUP BY b.buyer_alias,");
			sql.append(" d1.buyer_no,");
			sql.append(" TO_CHAR (d2.del_date, 'YYMM'),");
			sql.append(" TO_CHAR (d2.del_date, 'MON-YY'),");
			sql.append(" TO_CHAR (d2.del_date, 'YY/WW'),");
			sql.append(" TO_CHAR (d2.del_date, 'WW')) t3");
			sql.append(" GROUP BY month_no, year_month) t4,");
			sql.append(" (SELECT      SUBSTR (r.YEAR, LENGTH (r.YEAR) - 1, 2)");
			sql.append(" || r.MONTH year_month,");
			sql.append(" SUM (NVL (r.casual_qty, 0) + NVL (r.formal_qty, 0)");
			sql.append(" ) reserve_qty");
			sql.append(" FROM GR_QTNRESERVATION r");
			sql.append(" GROUP BY SUBSTR (r.YEAR, LENGTH (r.YEAR) - 1, 2) || r.MONTH) t5");
			sql.append(" WHERE t4.year_month = t5.year_month(+)");
			sql.append(" ORDER BY t4.year_month");

			Map<String, Object> params = new HashMap<>();

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getProductionCalendar(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					" SELECT TO_CHAR(CAL_DATE) CAL_DATE , TRIM(TO_CHAR(CAL_DATE,'DAY')) CAL_DAY,DD_STATUS,CAL_NO,WORKING_HOUR,CLOSURE_REASON");
			sql.append(" from GR_CALENDAR C");
			sql.append(" where COMPANY_NO= :COMPANY_NO");
			sql.append(" and   CAL_DATE between :START_DATE and :END_DATE ORDER BY C.CAL_DATE ASC");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> updateProductionCalendar(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> result = new HashMap<>();
		try {
			sql.append(" update GR_CALENDAR");
			sql.append(" set CHANGE_FLAG=1, DD_STATUS= :DD_STATUS");
			sql.append(" ,CLOSURE_REASON = :CLOSURE_REASON");
			sql.append(" ,WORKING_HOUR = :WORKING_HOUR");
			sql.append(" where CAL_NO= :CAL_NO");

			db.update(sql.toString(), params);

			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "UPDATED SUCCESSFULLY");
			return result;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());

			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "Update Failed");
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getCapacityUtilizationByClockHour(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query hduere

			sql.append("	SELECT   *");
			sql.append("	    FROM (SELECT   month_no, SUM (qty) qty, SUM (projected_qty) projected_qty,");
			sql.append("	                   ROUND (AVG (NVL (sam, 18)), 2) smv,");
			sql.append("	                   SUM (req_line_hr) req_line_hr, year_month,");
			sql.append("	                   5200 capacity_line_hr");
			sql.append("	              FROM (SELECT      o.buyer_no");
			sql.append("	                             || '-'");
			sql.append("	                             || TO_CHAR (d2.del_date, 'YYMM') buyer_month,");
			sql.append("	                             TO_CHAR (d2.del_date, 'YYMM') year_month,");
			sql.append("	                             TO_CHAR (d2.del_date, 'MON-YY') month_no,");
			sql.append("	                             SUM (d2.po_qty) qty, 0 projected_qty,");
			sql.append("	                             ROUND (SUM (d2.po_qty / NVL (d1.hourly_prod, 150))");
			sql.append("	                                   ) req_line_hr,");
			sql.append("	                             ROUND (AVG (NVL (o.sam, 18)), 2) sam");
			sql.append("	                        FROM gr_orderdtl d2, gr_order d1, gr_order_v o");
			sql.append("	                       WHERE d2.order_no = d1.order_no");
			sql.append("	                         AND d1.order_no = o.order_no");
			sql.append("	                         AND TO_DATE (d2.del_date, 'DD/MM/RR')");
			sql.append("	                                BETWEEN TO_DATE (?, 'DD/MM/RR')");
			sql.append("	                                    AND TO_DATE (?, 'DD/MM/RR')");
			sql.append("	                    GROUP BY o.buyer_no,");
			sql.append("	                             TO_CHAR (d2.del_date, 'YYMM'),");
			sql.append("	                             TO_CHAR (d2.del_date, 'MON-YY'),");
			sql.append("	                             TO_CHAR (d2.del_date, 'YY/WW'),");
			sql.append("	                             TO_CHAR (d2.del_date, 'WW')");
			sql.append("	                    UNION ALL");
			sql.append("	                    SELECT      q.buyer_no");
			sql.append("	                             || '-'");
			sql.append("	                             || TO_CHAR (qd.del_date, 'YYMM') buyer_month,");
			sql.append("	                             TO_CHAR (qd.del_date, 'YYMM') year_month,");
			sql.append("	                             TO_CHAR (qd.del_date, 'MON-YY') month_no,");
			sql.append("	                             0 confirm_qty,");
			sql.append("	                             SUM (qd.projection_qty) projected_qty,");
			sql.append("	                             ROUND (SUM (qd.projection_qty / NVL (q.pph, 150))");
			sql.append("	                                   ) req_line_hr,");
			sql.append("	                             ROUND (AVG (NVL (q.sam, 18)), 2) sam");
			sql.append("	                        FROM gr_projection q, gr_projectiondtl qd");
			sql.append("	                       WHERE q.projection_no = qd.projection_no");
			sql.append("	                         AND NOT EXISTS (");
			sql.append("	                                      SELECT 1");
			sql.append("	                                        FROM gr_order d1");
			sql.append("	                                       WHERE q.buyerstyle_no =");
			sql.append("	                                                              d1.buyerstyle_no)");
			sql.append("	                         AND TO_DATE (qd.del_date, 'DD/MM/RR')");
			sql.append("	                                BETWEEN TO_DATE (?, 'DD/MM/RR')");
			sql.append("	                                    AND TO_DATE (?, 'DD/MM/RR')");
			sql.append("	                    GROUP BY q.buyer_no || '-'");
			sql.append("	                             || TO_CHAR (qd.del_date, 'YYMM'),");
			sql.append("	                             TO_CHAR (qd.del_date, 'YYMM'),");
			sql.append("	                             TO_CHAR (qd.del_date, 'MON-YY')) t3");
			sql.append("	          GROUP BY month_no, year_month) t4,");
			sql.append("	         (SELECT      SUBSTR (r.YEAR, LENGTH (r.YEAR) - 1, 2)");
			sql.append("	                   || r.MONTH year_month,");
			sql.append("	                   SUM (NVL (r.casual_qty, 0) + NVL (r.formal_qty, 0)");
			sql.append("	                       ) reserve_qty");
			sql.append("	              FROM gr_qtnreservation r");
			sql.append("	          GROUP BY SUBSTR (r.YEAR, LENGTH (r.YEAR) - 1, 2) || r.MONTH) t5");
			sql.append("	   WHERE t4.year_month = t5.year_month(+)");
			sql.append("	ORDER BY t4.year_month");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getLineIdNames(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();

		String queueProcedure = "";
		try {
			queueProcedure = "{call ?:=K_GR_PLAN_DASHBOard.Fg_lineidnames(:COMPANY_NO, :USER_NO, :ACTIVE_FLAG, :P_FLOOR_LIST, :G_COMPANY_NO, :G_USER_NO)}";

			return db.queryForList(queueProcedure, params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", queueProcedure);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getCuttingQty(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String queueProcedure = "";
		try {
			queueProcedure = "{call ?:=K_GR_PLAN_DASHBOard.FG_PO_COLOR_WISE_CUT_QTY(:ORDERSIZEDTL_NO,:COMPANY_NO, :USER_NO, :G_COMPANY_NO, :G_USER_NO)}";

			return db.queryForList(queueProcedure, params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", queueProcedure);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getAchieveQty(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String queueProcedure = "";
		try {
			queueProcedure = "{call ?:=K_GR_PLAN_DASHBOard.F_GET_PO_COLOR_WISE_ACHIVE_QTY( :ORDERSIZEDTL_NO , :COMPANY_NO, :USER_NO)}";

			return db.queryForList(queueProcedure, params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", queueProcedure);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getPlansByLine(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("  SELECT P.LINE_NO, P.BUYER, P.STYLE, P.OUR_REF, P.BATCH_NAME BATCH_NO, P.PLAN_ID,");
			sql.append("         P.SEWINGPLAN_NO, P.PLAN_QTY,");
			sql.append("         CASE");
			sql.append("            WHEN P.START_DATE < TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("               THEN TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("            ELSE P.START_DATE");
			sql.append("         END AS START_DATE,");
			sql.append("         CASE");
			sql.append("            WHEN P.FINISH_DATE > TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append("               THEN TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append("            ELSE P.FINISH_DATE");
			sql.append("         END AS FINISH_DATE,");
			sql.append("         CASE");
			sql.append("            WHEN P.START_DATE < TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("               THEN '....'");
			sql.append("            ELSE ' '");
			sql.append("         END AS CONTINUITY,");
			sql.append("         P.DURATION, P.STATUS_DESC, P.START_HOUR_NO, P.FINISH_HOUR_NO, P.STATUS,");
			sql.append(
					"         P.SEWING_QTY, P.CUT_QTY, P.INPUT_QTY, P.FINISH_QTY, P.EXPORT_QTY, PLAN_GROUP, PLAN_GROUP_NAME, PLAN_GROUP_COLOR");
			sql.append("    FROM BMS.GR_PLAN_DASHBOARD_V P");
			sql.append(" WHERE     (   TO_DATE (:START_DATE, 'DD/MM/RR') BETWEEN P.start_date");
			sql.append(" AND P.finish_date");
			sql.append(" OR TO_DATE (:END_DATE, 'DD/MM/RR') BETWEEN P.start_date");
			sql.append(" AND P.finish_date");
			sql.append(" OR P.start_date BETWEEN TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append(" AND TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append(" OR P.finish_date BETWEEN TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append(" AND TO_DATE (:END_DATE, 'DD/MM/RR'))");
			sql.append(" AND P.line_no =:LINE_NO");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getAllPlansByCompany(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					"        SELECT P.LINE_NO, P.BUYER, P.STYLE, P.OUR_REF, P.BATCH_NAME BATCH_NO, P.SEWINGPLAN_NO,");
			sql.append("                     P.SEWINGPLAN_NO, P.PLAN_QTY,");
			sql.append("                     CASE");
			sql.append("                        WHEN P.START_DATE < TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("                           THEN TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("                        ELSE P.START_DATE");
			sql.append("                     END AS START_DATE,");
			sql.append("                     CASE");
			sql.append("                        WHEN P.FINISH_DATE > TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append("                           THEN TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append("                        ELSE P.FINISH_DATE");
			sql.append("                     END AS FINISH_DATE,");
			sql.append("                     CASE");
			sql.append("                        WHEN P.START_DATE < TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("                           THEN '....'");
			sql.append("                        ELSE ' '");
			sql.append("                     END AS CONTINUITY,");
			sql.append("                     P.DURATION, P.STATUS_DESC, P.FINISH_HOUR_NO, P.STATUS,");
			sql.append("                    CASE");
			sql.append("                        WHEN P.START_DATE < TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("                           THEN 1");
			sql.append("                        ELSE P.START_HOUR_NO");
			sql.append("                     END AS START_HOUR_NO,                       ");
			sql.append(
					"                    P.ORDER_NO, P.SEWING_QTY, P.CUT_QTY, P.INPUT_QTY, P.FINISH_QTY, P.EXPORT_QTY, PLAN_GROUP, PLAN_GROUP_NAME, PLAN_GROUP_COLOR");
			sql.append("                FROM BMS.GR_PLAN_DASHBOARD_V P");
			sql.append(
					"               WHERE (   TO_DATE (:START_DATE, 'DD/MM/RR') BETWEEN P.START_DATE AND P.FINISH_DATE");
			sql.append(
					"                      OR TO_DATE (:END_DATE, 'DD/MM/RR') BETWEEN P.START_DATE AND P.FINISH_DATE");
			sql.append("                      OR P.START_DATE BETWEEN TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("                                        AND TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append("                      OR P.FINISH_DATE BETWEEN TO_DATE (:START_DATE, 'DD/MM/RR')");
			sql.append("                                         AND TO_DATE (:END_DATE, 'DD/MM/RR')");
			sql.append("                     )");
			sql.append("                 AND INSTR (',' || :COMPANY_NO || ',', ',' || COMPANY_NO || ',') > 0");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getMachineRequirements(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT   BUYERSTYLE_NO, PLACE, MACHINE_NAME, MACHINE_QTY");
			sql.append(" FROM (SELECT BUYERSTYLE_NO, SMV_ID, PLACE, MACHINE_NAME, MACHINE_QTY,");
			sql.append(" RANK () OVER (PARTITION BY BUYERSTYLE_NO ORDER BY SMV_ID DESC)");
			sql.append(" RN");
			sql.append(" FROM (SELECT   S.BUYERSTYLE_NO, S.ID SMV_ID, M.MACHINE_NAME MACHINE_NAME,");
			sql.append(" P.PLACE_NAME PLACE, SUM (SM.ALLOTED_O) MACHINE_QTY");
			sql.append(" FROM GR_BULLETIN S,");
			sql.append(" GR_BULLETINDTL SM,");
			sql.append(" GR_MACHINE M,");
			sql.append(" GR_PLACE P");
			sql.append(" WHERE SM.MACHINE_NO = M.MACHINE_NO");
			sql.append(" AND SM.PLACE_NO = P.PLACE_NO");
			sql.append(" AND S.ID = SM.BULLETIN_ID");
			sql.append(" AND S.BUYERSTYLE_NO IS NOT NULL");
			sql.append(" GROUP BY S.BUYERSTYLE_NO, S.ID, M.MACHINE_NAME, P.PLACE_NAME))");
			sql.append(" WHERE RN = 1 AND BUYERSTYLE_NO = :BUYERSTYLE_NO AND MACHINE_QTY > 0");
			sql.append(" ORDER BY BUYERSTYLE_NO, PLACE, MACHINE_NAME");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getTrimStatus(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("  SELECT BUYER_NAME BUYER,");
			sql.append("         STYLE,");
			sql.append("         ORDER_NO,");
			sql.append("         OUR_REF,");
			sql.append("         ITEM_TYPE,");
			sql.append("         ITEM_NO,");
			sql.append("         ITEM_NAME,");
			sql.append("         UOM_NAME,");
			sql.append("         REQ_QTY,");
			sql.append("         RCV_PCT,");
			sql.append("         BOOK_QTY,");
			sql.append("         RCV_QTY,");
			sql.append("         RCV_BALANCE,");
			sql.append("         ISU_QTY,");
			sql.append("         STOCK_QTY,");
			sql.append("         STATUS");
			sql.append("    FROM GR_ORDER_ITEM_RCVSTATUS_V");
			sql.append("   WHERE ORDER_NO = :ORDER_NO");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> getVirtualLineStatus() {
		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("  SELECT IF_VIRTUAL_SEWING_LINE_EXISTS ");
			sql.append("  FROM GR_CONFIG ");
			sql.append("  WHERE ROWNUM = 1  ");

			Map<String, Object> params = new HashMap<>();

			return db.queryForMap(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getBatchPlanStatus(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call ?:=K_GR_PLAN_DASHBOard.FG_BATCHPLANSTATUS( :COMPANY_NO, :ACTIVE_FLAG, :PO_STATUS, :PREV_DATE, :PLAN_ACTIVE_STATUS, :DATE_OPTION, :START_DATE, :END_DATE, :G_COMPANY_NO, :G_USER_NO)}";

			return db.queryForList(sql, params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int lineRearrangeProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String queueProcedure = null;

		try {
			queueProcedure = "{call K_GR_PLAN_DASHBOard.p_plan_rearrange( :USER_NO, :PLAN_DETAIL_ID)}";

			db.update(queueProcedure, params);

			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", queueProcedure);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getAllPendingBatch(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("	SELECT   BUYER_NAME, STYLE STYLE, OUR_REF, YEAR, SEASON, PRODUCT_CATEGORY,");
			sql.append("	                 BATCH_NO, LOT, BATCH_QTY, ROUND (EXTRA_CUT_PCT, 2) EXTRA_CUT_PCT,");
			sql.append("	                 TO_CHAR (DEL_DATE, 'YYYY/MM/DD') DEL_DATE,");
			sql.append("	                 TO_CHAR (PCD, 'YYYY/MM/DD') PCD,");
			sql.append("	                 TO_CHAR (PO_ENTRY_DATE, 'YYYY/MM/DD') PO_ENTRY_DATE,");
			sql.append("	                 ROUND (SAM, 2) SAM, PPH, PLAN_EFF, ALLOTED_MP, PRODBATCH_NO, PLAN_QTY,");
			sql.append("	                 SEASON, MERCHAN_NAME,c.IF_CENTRAL_PLAN,V.ORDER_NO");
			sql.append("	            FROM GR_SEWINGPLAN_PENDING_BATCH_V v,");
			sql.append(
					"	       (select K_GR_PLAN_DASHBOard.F_CENTRAL_PLANNER(:USER_NO) is_central_planner from dual) cp,");
			sql.append("	            (select IF_CENTRAL_PLAN");
			sql.append("	             from GR_CONFIG");
			sql.append("	             where rownum=1");
			sql.append("	             ) c");
			sql.append("	           WHERE  (CASE");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'DEL_DT'");
			sql.append("	                     AND DEL_DATE BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'PCD_DT'");
			sql.append("	                     AND PCD BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'ENT_DT'");
			sql.append("	                     AND PO_ENTRY_DATE BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1                 ");
			sql.append("	            AND (CASE");
			sql.append("	                     WHEN :ACTIVE_FLAG = 1  AND BATCH_STATUS_NO=1");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN :ACTIVE_FLAG = 0  AND BATCH_STATUS_NO<>1                     ");
			sql.append("	                        THEN 1                     ");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1");
			sql.append("	         and (case when nvl(IF_CENTRAL_PLAN,0)=0 then 1");
			sql.append("	                  when nvl(IF_CENTRAL_PLAN,0)=1 and cp.is_central_planner=1 then 1");
			sql.append("	                  when nvl(IF_CENTRAL_PLAN,0)=1 and cp.is_central_planner=0 and ");
			sql.append("	                        exists (select 1 from gr_planner p");
			sql.append(
					"	                                                            where PLAN_USER_NO= :USER_NO  ");
			sql.append(
					"	                                                            and p.PLAN_COMPANY_NO=v.PLAN_COMPANY_NO");
			sql.append("	                                                            ) then 1");
			sql.append("	                  else 0");
			sql.append("	              end) =1");
			sql.append("	        ORDER BY PCD, DEL_DATE, BUYER_NAME, STYLE, OUR_REF ");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getAllPendingColorList(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					"	SELECT   BATCH_NAME BATCH_NO, BUYER_NAME, STYLE STYLE, OUR_REF, YEAR, SEASON, PRODUCT_CATEGORY,");
			sql.append("	                  LOT,COLOR, BATCH_QTY, ROUND (EXTRA_CUT_PCT, 2) EXTRA_CUT_PCT,");
			sql.append("	                 TO_CHAR (DEL_DATE, 'YYYY/MM/DD') DEL_DATE,");
			sql.append("	                 TO_CHAR (PCD, 'YYYY/MM/DD') PCD,");
			sql.append("	                 TO_CHAR (PO_ENTRY_DATE, 'YYYY/MM/DD') PO_ENTRY_DATE,");
			sql.append("	                 ROUND (SAM, 2) SAM, PPH, PLAN_EFF, ALLOTED_MP, PRODBATCH_NO, PLAN_QTY,");
			sql.append("	                 SEASON, MERCHAN_NAME,c.IF_CENTRAL_PLAN,V.ORDERSIZEDTL_NO");
			sql.append("	            FROM GR_SEWINGPLAN_PENDING_COLOR_V v,");
			sql.append(
					"	       (select K_GR_PLAN_DASHBOard.F_CENTRAL_PLANNER(:USER_NO) is_central_planner from dual) cp,");
			sql.append("	            (select IF_CENTRAL_PLAN");
			sql.append("	             from GR_CONFIG");
			sql.append("	             where rownum=1");
			sql.append("	             ) c");
			sql.append("	           WHERE  (CASE");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'DEL_DT'");
			sql.append("	                     AND DEL_DATE BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'PCD_DT'");
			sql.append("	                     AND PCD BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'ENT_DT'");
			sql.append("	                     AND PO_ENTRY_DATE BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1                 ");
			sql.append("	            AND (CASE");
			sql.append("	                     WHEN :ACTIVE_FLAG = 1  AND BATCH_STATUS_NO=1");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN :ACTIVE_FLAG = 0  AND BATCH_STATUS_NO<>1                     ");
			sql.append("	                        THEN 1                     ");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1");
			sql.append("	         and (case when nvl(IF_CENTRAL_PLAN,0)=0 then 1");
			sql.append("	                  when nvl(IF_CENTRAL_PLAN,0)=1 and cp.is_central_planner=1 then 1");
			sql.append("	                  when nvl(IF_CENTRAL_PLAN,0)=1 and cp.is_central_planner=0 and ");
			sql.append("	                        exists (select 1 from gr_planner p");
			sql.append(
					"	                                                            where PLAN_USER_NO= :USER_NO  ");
			sql.append(
					"	                                                            and p.PLAN_COMPANY_NO=v.PLAN_COMPANY_NO");
			sql.append("	                                                            ) then 1");
			sql.append("	                  else 0");
			sql.append("	              end) =1");
			sql.append("	        ORDER BY PCD, DEL_DATE, BUYER_NAME, STYLE, OUR_REF  ");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> allPendingBatchCentral(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					"	SELECT   PLAN_COMPANY,BUYER_NAME, STYLE STYLE, OUR_REF, YEAR, SEASON, PRODUCT_CATEGORY, ORDERDTL_NO,");
			sql.append("	                 BATCH_NO, LOT, BATCH_QTY, ROUND (EXTRA_CUT_PCT, 2) EXTRA_CUT_PCT,");
			sql.append("	                 TO_CHAR (DEL_DATE, 'YYYY/MM/DD') DEL_DATE,PLAN_MONTH,");
			sql.append("	                 TO_CHAR (PCD, 'YYYY/MM/DD') PCD,");
			sql.append("	                 TO_CHAR (PO_ENTRY_DATE, 'YYYY/MM/DD') PO_ENTRY_DATE,");
			sql.append(
					"	                 ROUND (SAM, 2) SAM,REQUIRED_MINUTE, PPH, PLAN_EFF, ALLOTED_MP, PRODBATCH_NO, PLAN_QTY,");
			sql.append("	                 SEASON, MERCHAN_NAME,PLAN_COMPANY_NO,ORDER_NO");
			sql.append("	            FROM GR_SEWINGPLAN_PENDING_BATCH_V");
			sql.append("	           WHERE  (CASE");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'DEL_DT'");
			sql.append("	                     AND DEL_DATE BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'PCD_DT'");
			sql.append("	                     AND PCD BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN UPPER (:DD_STATUS) = 'ENT_DT'");
			sql.append("	                     AND PO_ENTRY_DATE BETWEEN :START_DATE AND :END_DATE");
			sql.append("	                        THEN 1");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1                 ");
			sql.append("	            AND (CASE");
			sql.append("	                     WHEN :ACTIVE_FLAG = 1  AND BATCH_STATUS_NO=1");
			sql.append("	                        THEN 1");
			sql.append("	                     WHEN :ACTIVE_FLAG = 0  AND BATCH_STATUS_NO<>1                     ");
			sql.append("	                        THEN 1                     ");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1");
			sql.append("	              AND (CASE");
			sql.append("	                     WHEN :IS_CENTER_PLANNED = 1  AND plan_company_no is not null");
			sql.append("	                        THEN 1");
			sql.append(
					"	                     WHEN :IS_CENTER_PLANNED = 0  AND  plan_company_no is  null                 ");
			sql.append("	                        THEN 1                     ");
			sql.append("	                     ELSE 0");
			sql.append("	                  END");
			sql.append("	                 ) = 1                 ");
			sql.append("	        ORDER BY PCD, DEL_DATE, BUYER_NAME, STYLE, OUR_REF");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> queueProcedure(Map<String, Object> params) {

		Map<String, Object> result = null;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate())

					.withCatalogName("K_GR_PLAN_DASHBOARD").withProcedureName("P_MOVE_TO_QUEUE")
					.declareParameters(new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("PRODBATCH_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("USER_NO"))
					.addValue("P_COMPANY_NO", (Number) params.get("COMPANY_NO"))
					.addValue("P_PRODBATCH_NO", (Number) params.get("PRODBATCH_NO"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		}

		return result;
	}

	@Override
	public Map<String, Object> colorMoveProcedure(Map<String, Object> params) {

		Map<String, Object> result = null;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate())

					.withCatalogName("K_GR_PLAN_DASHBOARD").withProcedureName("P_COLOR_MOVE_TO_QUEUE")
					.declareParameters(new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_ORDERSIZEDTL_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("USER_NO"))
					.addValue("P_COMPANY_NO", (Number) params.get("COMPANY_NO"))
					.addValue("P_ORDERSIZEDTL_NO", (Number) params.get("ORDERSIZEDTL_NO"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		}

		return result;
	}

	@Override
	public int adjustPlanProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;

		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_plan_auto_adjust( :USER_NO,to_date(:ADJUSTMENT_DATE,'dd-mon-rr'), :LINE_NO, :ADJUSTMENT_QTY)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int returnToQueueProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;

		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_return_to_queue(:USER_NO, :PLAN_DETAIL_ID, :COMPANY_NO)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getQueuedBatchList(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {

			sql.append("  SELECT   PLAN_ID, PRODBATCH_NO, BATCH_NAME, BATCH_QTY, BUYER_NAME, COLOR,");
			sql.append("           ORDER_NO, TO_CHAR (DEL_DATE, 'DD-MON-RR') DEL_DATE,");
			sql.append("           DEL_DATE DEL_DT_SORT, DURATION, OUR_REF, SEWINGPLAN_NO,");
			sql.append("           PLAN_EFFICIENCY, NVL (PLAN_QTY, 0) PLAN_QTY, PROD_LEAD_DAY, STYLE,");
			sql.append("           TO_CHAR (PCD, 'DD-MON-RR') PCD, SAM, LOT,");
			sql.append("           TO_CHAR (TGT_SEWING_FIN_DATE, 'RR-MM-DD') TGT_SEWING_FIN_DT, SEASON,");
			sql.append("           PLAN_SL, PLAN_GROUP, PLAN_GROUP_NAME, PLAN_GROUP_COLOR");
			sql.append("      FROM GR_PLAN_QUEUE_V");
			sql.append("     WHERE INSTR (',' || :COMPANY_NO || ',', ',' || COMPANY_NO || ',') > 0");
			sql.append("  ORDER BY DEL_DT_SORT DESC");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
//    public int planSubmitProcedure(Map<String, Object> params) {
	public Map<String, Object> planSubmitProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
//            sql = "{call K_GR_PLAN_DASHBOard.p_update_plan( :USER_NO, :PLAN_DETAIL_ID,:LINE_NO, TO_DATE(:START_DATE, 'DD/MM/RR'), TO_DATE(:FINISH_DATE, 'DD/MM/RR'), :DURATION, NULL ,:FINISH_HOUR_NO, NULL)}";
//            db.update(sql, params);
//            return 1;

//            sql = "{call K_GR_PLAN_DASHBOard.P_PENDING_TO_PO_NO_ADJUST(:P_USER_NO,:P_SEWINGPLAN_NO,:P_COMPANY_NO,:P_NO_OF_COLOR,:P_ORDERSIZEDTL_ADJUST_QTY)} ";
			Map<String, Object> outputResponse = new HashMap<>();
			outputResponse = spRepo.callProcedure("K_GR_PLAN_DASHBOard", "p_update_plan_new", params);
//            db.update(sql, params);
//            return 1;
			return outputResponse;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int planSubmitOnBoardProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_move_to_board(:USER_NO, :PLAN_DETAIL_ID, :LINE_NO, TO_DATE(:START_DATE, 'DD/MM/RR'), TO_DATE(:FINISH_DATE, 'DD/MM/RR'), :DURATION, :START_HOUR_NO, :FINISH_HOUR_NO, NULL)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int planMoveProcedureProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_plan_move_forward( :USER_NO, :PLAN_DETAIL_ID, :START_DATE)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getPlanStatusColors() {
		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("SELECT PLANSTATUS_ID, PLANSTATUS_NAME, PLANSTATUS_COLOR FROM GR_PLANSTATUS");

			Map<String, Object> params = new HashMap<>();

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getPlanDetails(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT G.BUYER_NAME BUYER, G.STYLE, G.OUR_REF, G.BATCH_NAME BATCH_NO, ");
			sql.append(" G.COLOR,G.BATCH_QTY,G.SAM,TO_CHAR(G.PCD,'DD-MON-RR') PCD, ");
			sql.append(
					" G.LINE_NAME, G.PLAN_QTY, TO_CHAR(G.START_DATE,'DD-MON-RR') START_DATE, G.PLAN_ADJUST_QTY, g.PROD_SETTLE_QTY,");
			sql.append(" TO_CHAR(G.FINISH_DATE,'DD-MON-RR') FINISH_DATE, g.START_HOUR_NO,g.FINISH_HOUR_NO, ");
			sql.append(
					" G.DURATION, G.STATUS_DESC, G.SEWING_QTY,G.TOT_SEWING_QTY, G.CUT_QTY, G.INPUT_QTY, G.DEF_WORKING_HOUR, ");
			sql.append(
					" G.FINISH_QTY, G.EXPORT_QTY, G.PROD_LEAD_DAY, G.DEFAULT_LINE_MP, G.DEF_PLAN_EFF, G.LOT, G.PLAN_GROUP, ");
			sql.append(
					" TO_CHAR(G.DEL_DATE,'DD-MON-RR') DEL_DATE, TO_CHAR(G.TGT_SEWING_FIN_DATE,'DD-MON-RR') REQ_fin_date, ");
			sql.append(
					" g.SEWINGPLAN_NO, g.STATUS, g.DAY_TARGET, g.BUYERSTYLE_NO, g.ORDER_NO, G.PLANMETHOD_NO, G.LEARNING_CURVE_NAME, G.MERCHANDISER_NAME, ");
			sql.append(" G.SEASON, G.PEAK_TARGET AS PLANNED_TARGET, G.PLAN_SL FROM GR_PLAN_STATUS_V G ");
			sql.append(" where g.SEWINGPLAN_NO= :PLAN_DETAIL_ID");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int returnToPendingBatchProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_return_to_pending( :USER_NO, :PLAN_DETAIL_ID)}";

			db.update(sql, params);

			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int centralPlanRevoke(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.P_CENTER_PLAN_REVOKE( :USER_NO, :ORDERDTL_NO)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int ladderPlanProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_set_property( :USER_NO, :PLAN_DETAIL_ID, :PLANMETHOD_NO, :PLAN_QTY, :MAN_POWER, :EFFICIENCY, :PROD_PLAN_DAY, :WORKING_HOUR)}";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int updateCuttingSizeProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;

		try {
			spRepo.callProcedure("K_GR_PLAN_DASHBOARD", "P_PRODBATCHSIZE_INSERT_UPDATE", params, true);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int lineInputStaetDayUpdate(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.P_LINEINPUTSTARTDAY_UPDATE( :PLAN_DETAIL_ID, :PROD_PLAN_DAY, :COMPANY_NO, :USER_NO)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int copyCalendarForMultipleCompany(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOARD.P_CAL_MULTI_COMPANY_update(:COMPANY_NO, :COMPANY_NOS, :START_DATE, :END_DATE, :G_COMPANY_NO, G_USER_NO)}";

			db.update(sql, params);

			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int splitEqualProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_split_equal( :USER_NO, :PLAN_DETAIL_ID, :SEWINGPLANDTL_NO, :NUMBER_OF_SPLIT)}";
			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int splitCustomProcedure(String userNo, String planDetailId, String splitNo, String splitValues) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_split_custom(" + userNo + ", " + planDetailId + ", " + splitNo + ", "
					+ splitValues + ")}";

			Map<String, Object> params = new LinkedHashMap<>();
			params.put("userNo", userNo);
			params.put("planDetailId", planDetailId);
			params.put("splitNo", splitNo);
			params.put("splitValues", splitValues);

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getLearningCarve() {
		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" select PLANMETHOD_NO planmethod_no,PLANMETHOD_ID learning_curve_name");
			sql.append(" from GR_PLANMETHOD");
			sql.append(" order by 2");

			Map<String, Object> params = new LinkedHashMap<>();

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public String setUpTemplateMethod(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sqlQuery = null;
		try {
			sqlQuery = "{call K_GR_PLAN_DASHBOARD.P_SETUPTEMPLATEMETHOD (:METHOD_NAME,:PLANMETHOD_ID,:DESCR,:USER_NO,:COMPANY_NO)}";

			db.update(sqlQuery, params);

			return "OK";
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sqlQuery);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public void updateSetUpTemplateMethod(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sqlQuery = null;

		try {
			sqlQuery = "{call K_GR_PLAN_DASHBOARD.P_UPDATESETUPTEMPLATEMETHOD (:METHOD_NAME,:PLANMETHOD_ID,:DESCR,:USER_NO,:COMPANY_NO,:PLANMETHOD_NO)}";

			db.update(sqlQuery, params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sqlQuery);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> setUpTemplateMethodDetails(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			// Initialize SimpleJdbcCall with schema and package
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()) // Specify the
																				// schema name
					.withCatalogName("K_GR_PLAN_DASHBOARD") // Specify the package name
					.withProcedureName("P_SETUPTEMPLATEMETHODDETAILS_NEW") // Specify the procedure name
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_PLANMETHOD_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_DAYS", java.sql.Types.NUMERIC),
							new SqlParameter("P_NO_OF_DAYS", java.sql.Types.NUMERIC),
							new SqlParameter("P_EFFICIENCY", java.sql.Types.NUMERIC),
							new SqlParameter("P_DESCR", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_COMPANY_NO", java.sql.Types.NUMERIC));

			// Prepare the input parameters with explicit casting
			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_PLANMETHOD_NO", (Number) params.get("PLANMETHOD_NO"))
					.addValue("P_DAYS", (Number) params.get("DAYS"))
					.addValue("P_NO_OF_DAYS", (Number) params.get("NO_OF_DAY"))
					.addValue("P_EFFICIENCY", (Number) params.get("EFFICIENCY"))
					.addValue("P_DESCR", (String) params.get("DESCR"))
					.addValue("P_USER_NO", (Number) params.get("USER_NO"))
					.addValue("P_COMPANY_NO", (Number) params.get("COMPANY_NO"));

			System.out.println(paramSource.getValues());
			// Execute the stored procedure
			result = jdbcCall.execute(paramSource);

			return result;

		} catch (Exception e) {
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
	}

	@Override
	public Map<String, Object> updateSetUpTemplateMethodDetails(Map<String, Object> params) {

		Map<String, Object> map = new HashMap<>();
		map.put("P_PLANMETHODDTL_NO", params.get("PLANMETHODDTL_NO"));
		map.put("P_DAYS", params.get("DAYS"));
		map.put("P_NO_OF_DAYS", params.get("NO_OF_DAY"));
		map.put("P_EFFICIENCY", params.get("EFFICIENCY"));
		map.put("P_DESCR", params.get("DESCR"));
		map.put("P_USER_NO", params.get("USER_NO"));
		map.put("P_COMPANY_NO", params.get("COMPANY_NO"));

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			Map<String, Object> outputResponse = new HashMap<>();
			outputResponse = spRepo.callProcedure("K_GR_PLAN_DASHBOARD", "P_UPDATESETUPTEMPMETHODDETAILS_NEW", map);
			return outputResponse;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> deleteMethodForLearningCarve(Map<String, Object> params) {
		Map<String, Object> result = new HashMap<>();
		try {
			// Initialize SimpleJdbcCall
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withSchemaName("BMS")
					.withCatalogName("K_GR_PLAN_DASHBOARD") // name
					.withProcedureName("P_DELETEMETHODFORLEARNINGCARVE_NEW") // Specify the procedure name
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_PLANMETHOD_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource().addValue("P_PLANMETHOD_NO",
					params.get("PLANMETHOD_NO"));

			result = jdbcCall.execute(paramSource);

			return result;

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		}
	}

	@Override
	public Map<String, Object> deleteMethodDetailsForLearningCarve(Map<String, Object> params) {

		Map<String, Object> result = new HashMap<>();
		try {
			// Initialize SimpleJdbcCall
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withSchemaName("BMS")
					.withCatalogName("K_GR_PLAN_DASHBOARD") // name
					.withProcedureName("P_DELMETHODDETAILFORLEARNCARVE_NEW") // Specify the procedure name
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_PLANMETHODDTL_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource().addValue("P_PLANMETHODDTL_NO",
					params.get("PLANMETHODDTL_NO"));

			result = jdbcCall.execute(paramSource);

			return result;

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		}
	}

	@Override
	public List<Map<String, Object>> getPOList(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT BUYER, STYLE, OUR_REF, SAM, ");
			sql.append(" EXTRA_CUT_PCT,HOURLY_PROD, PROJECTION_LOT, PO_QTY, ");
			sql.append(" TO_CHAR(DEL_DATE,'DD-MON-RR') DEL_DATE, TO_CHAR(PCD,'DD-MON-RR') PCD, ");
			sql.append(" ITEM_COLOR, DEST_COUNTRY, COLOR_QTY, BATCH_NO, ORDER_NO, ");
			sql.append(" ORDERDTL_NO, ORDERSIZEDTL_NO, BUYER_NO, ACTIVE_FLAG, PRODBATCH_NO, ORDERCOLOR_NO, ");
			sql.append(
					" EXTRA_CUT_PCT, CUTTABLE_QTY, CUT_ORDER_SL, SEASON_NAME, MERCHANT_NAME, EMP_ID, TO_CHAR(PO_ENTRY_DATE,'DD-MON-RR') PO_ENTRY_DATE, PO_ENTRY_BY FROM GR_REF_COLOR_V  ");
			sql.append(" where active_flag=1 AND PRODBATCH_NO IS NULL ");
			sql.append(
					" AND (CASE WHEN upper(:DD_STATUS) ='DEL_DATE' AND DEL_DATE BETWEEN :START_DATE AND :END_DATE THEN 1");
			sql.append("    WHEN upper(:DD_STATUS) ='PCD_DT' AND PCD BETWEEN :START_DATE AND :END_DATE THEN 1");
			sql.append(
					"    WHEN upper(:DD_STATUS) ='ENTRY_DATE' AND PO_ENTRY_DATE BETWEEN :START_DATE AND :END_DATE THEN 1");
			sql.append("    ELSE 0");
			sql.append(" END");
			sql.append(" ) =1");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public void createBatch(Map<String, Object> params) {

		long userNo = ParserUtils.getLong(params, KEY.USER_NO);
		long companyNo = ParserUtils.getLong(params, KEY.COMPANY_NO);
		String batchName = ParserUtils.getString(params, KEY.BATCH_NAME);
		long pId1 = ParserUtils.getLong(params, KEY.ORDER_NO);
		long extCutPct = ParserUtils.getLong(params, KEY.EXT_CUT_PCT);
		List<String> pId3List = Arrays.asList((String[]) params.get(KEY.ORDERSIZEDTL_NO));

		long startTime = Calendar.getInstance().getTimeInMillis();
		String procedure2 = "call K_GR_PLAN_DASHBOard.p_batch_create(:userNo,:companyNo,:batchName,:pId3ListSize,:pId1,:extCutPct,:pId3List)";

		try {

			Map<String, Object> param = new HashMap<>();

			param.put("userNo", userNo);
			param.put("companyNo", companyNo);
			param.put("batchName", batchName);
			param.put("pId3ListSize", pId3List.size());
			param.put("pId1", pId1);
			param.put("extCutPct", extCutPct);
			param.put("pId3List", pId3List.toArray());

			db.update(procedure2, param);

		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", procedure2);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> calendarChangeProcedure(Map<String, Object> params) {
//
//        long userNo = ParserUtils.getLong(params, KEY.USER_NO);
		List<String> companyList = (List<String>) params.get("COMPANY_LIST");
		long startTime = Calendar.getInstance().getTimeInMillis();
		String procedure2 = "call K_GR_PLAN_DASHBOard.p_calendar_change(:USER_NO, :COMPANY_LIST_SIZE, :COMPANY_LIST)";
		Map<String, Object> result = new HashMap<>();

		try {
			Map<String, Object> inParam = new HashMap<>();
			inParam.put("USER_NO", params.get("USER_NO"));
			try (Connection hikariCon = db.getJdbcTemplate().getDataSource().getConnection()) {
				if (hikariCon.isWrapperFor(OracleConnection.class)) {
					OracleConnection oracleConnection = hikariCon.unwrap(OracleConnection.class);
					ArrayDescriptor O_NUM_ARRAY = ArrayDescriptor.createDescriptor("NUMVARRAY", oracleConnection);
					Object[] abc = companyList.toArray();
					ARRAY ORA_COMPANY_LIST = new ARRAY(O_NUM_ARRAY, oracleConnection, abc);
					inParam.put("COMPANY_LIST_SIZE", companyList.size());
					inParam.put("COMPANY_LIST", ORA_COMPANY_LIST);
				}
			} catch (Exception exceptionArr) {
				logger.info("EXCEPTION QUERY: ", procedure2);
				logger.debug("EXCEPTION : " + exceptionArr.getMessage());
				throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + exceptionArr.getMessage());
			}

			db.update(procedure2, inParam);
			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "PROCESS ENDED SUCCESSFULLY");
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", procedure2);
			logger.debug("EXCEPTION : " + e.getMessage());
			result.put("P_OUT_CODE", "000");
			result.put("P_OUT_MSG", "PROCESS Failed");
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
			return result;
		}
	}

	@Override
	public List<Map<String, Object>> getSuggestedBatchName(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("select f_gr_sugg_batch_name(:PROJECTION_LOT) PROJECTION_LOT from dual");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public void setPlanTarget(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		String procedure2 = "call K_GR_PLAN_DASHBOard.p_set_plan_target(:USER_NO,:PLAN_DTL_NO,:NEW_TARGET,:ACTIVE_FLAG,:PLANMETHOD_NO)";

		try {

			db.update(procedure2, params);

		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", procedure2);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public void splitQuantity(Map<String, Object> params) {
		long userNo = ParserUtils.getLong(params, KEY.USER_NO);
		long planDetailId = ParserUtils.getLong(params, KEY.PLAN_DETAIL_ID);
		long plandtlColorNo = ParserUtils.getLong(params, KEY.SEWINGPLANDTL_NO);
		List<String> values = Arrays.asList((String[]) params.get(KEY.VALUES));
		long startTime = Calendar.getInstance().getTimeInMillis();
		String procedure2 = "call K_GR_PLAN_DASHBOard.p_split_custom(:userNo,:planDetailId,:plandtlColorNo,:valuesSize,:valuesList)";

		try {

			Map<String, Object> param = new HashMap<>();

			param.put("userNo", userNo);
			param.put("planDetailId", planDetailId);
			param.put("plandtlColorNo", plandtlColorNo);
			param.put("valuesSize", values.size());
			param.put("valuesList", values.toArray());

			db.update(procedure2, param);

		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", procedure2);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int setTargetplanHalt(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOARD.P_PLAN_HALT_GRANT (:P_USER_NO, :P_ORDERSIZEDTL_NO)} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int targetplanHaltRevoke(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOARD.P_PLAN_HALT_REVOKE (:P_USER_NO, :P_ORDERSIZEDTL_NO)} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int setChangeExtraPct(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_change_extra_pct(:P_USER_NO, :P_SEWINGPLANDTL_NO , :P_EXT_CUT_PCT , :P_CHANGE_CUTTABLE_QTY, :P_CHANGE_REASON )} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int cutSettledProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_cut_settle(:P_USER_NO, :P_PRODBATCH_NO)} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int saveExtraCutPercent(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		Map<String, Object> outParams = new HashMap<>();

		try {
			sql = "{call K_GR_PLAN_DASHBOARD.P_MULTIPLEPO_EXCUTPCT_UPDATE( :P_SEWINGPLANDTL_NO,:P_EXTRA_CUT_PCT,:G_COMPANY_NO,:G_USER_NO)}";
			outParams = spRepo.callProcedure("K_GR_PLAN_DASHBOARD", "P_MULTIPLEPO_EXCUTPCT_UPDATE", params, true);
//            db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> splitPlanColor(Map<String, Object> params) {

		StringBuilder sql = new StringBuilder();

		sql.append(
				"{call K_GR_PLAN_DASHBOard.P_SPLIT_COLOR_FROM_BOARD(:P_USER_NO, :P_SEWINGPLAN_NO, :P_NO_OF_COLOR, :P_SEWINGPLANDTL_NO,:P_CUT_QTY)} ");
		Map<String, Object> inParams = new HashMap<>();
		Map<String, Object> result = new HashMap<>();
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			inParams.put("P_USER_NO", params.get("P_USER_NO"));
			inParams.put("P_SEWINGPLAN_NO", params.get("P_SEWINGPLAN_NO"));
			inParams.put("P_NO_OF_COLOR", params.get("P_NO_OF_COLOR"));
			List<Long> sewingplandtlNoList = (List<Long>) params.get("P_SEWINGPLANDTL_NO");
			List<Long> cutQtyList = (List<Long>) params.get("P_CUT_QTY");
			try (Connection hikariCon = db.getJdbcTemplate().getDataSource().getConnection()) {
				if (hikariCon.isWrapperFor(OracleConnection.class)) {
					OracleConnection oracleConnection = hikariCon.unwrap(OracleConnection.class);
					ArrayDescriptor O_NUM_ARRAY = ArrayDescriptor.createDescriptor("NUMVARRAY", oracleConnection);
					Object[] arrSPDN = sewingplandtlNoList.toArray();
					ARRAY P_SEWINGPLANDTL_NO = new ARRAY(O_NUM_ARRAY, oracleConnection, arrSPDN);
					Object[] arrCQ = cutQtyList.toArray();
					ARRAY P_CUT_QTY = new ARRAY(O_NUM_ARRAY, oracleConnection, arrCQ);
					inParams.put("P_SEWINGPLANDTL_NO", P_SEWINGPLANDTL_NO);
					inParams.put("P_CUT_QTY", P_CUT_QTY);
				}
			} catch (Exception exceptionArr) {
				logger.info("EXCEPTION QUERY: ", sql.toString());
				logger.debug("EXCEPTION : " + exceptionArr.getMessage());
				result.put("P_OUT_CODE", "000");
				result.put("P_OUT_MSG", "Failed");
				throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + exceptionArr.getMessage());
			}
			int status = db.update(sql.toString(), inParams);
			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "Successfully Splited");
			return result;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			result.put("P_OUT_CODE", "000");
			result.put("P_OUT_MSG", "Failed");
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int prodSettledProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.p_prod_settle(:P_USER_NO, :P_SEWINGPLAN_NO , :P_SETTLE_QTY)} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getCompanies(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("	SELECT   M.COMPANY_NO, M.COMPANY_NAME, M.COMPANY_ALIAS, M.SL_NO");
			sql.append("	    FROM SA_USER U, GR_PLANNER C, GR_COMPANY_V M");
			sql.append("	   WHERE U.USER_NO = C.PLAN_USER_NO");
			sql.append("	     AND C.PLAN_COMPANY_NO = M.COMPANY_NO");
			sql.append("	     AND U.USER_NO = :P_USER_NO");
			sql.append("	ORDER BY M.SL_NO, M.COMPANY_NAME");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getPlanPendingPo(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					" SELECT K_GR_PLAN_DASHBOard.FG_PLAN_PENDING_PO (:P_SEWINGPLAN_NO,:P_ORDER_NO,:P_USER_NO,:P_COMPANY_NO) from dual");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
//    public int pendingToPoNoAdjust(Map<String, Object> params) {
	public Map<String, Object> pendingToPoNoAdjust(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
//            sql = "{call K_GR_PLAN_DASHBOard.P_PENDING_TO_PO_NO_ADJUST(:P_USER_NO,:P_SEWINGPLAN_NO,:P_COMPANY_NO,:P_NO_OF_COLOR,:P_ORDERSIZEDTL_ADJUST_QTY)} ";
			Map<String, Object> outputResponse = new HashMap<>();
			outputResponse = spRepo.callProcedure("K_GR_PLAN_DASHBOard", "P_PENDING_TO_PO_NO_ADJUST_NEW", params);
//            db.update(sql, params);
//            return 1;
			return outputResponse;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> getAutoBatch(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("select DECODE(IF_AUTOBATCH,'Y','PO','Batch') AUTOBATCH_FLAG from GR_CONFIG where rownum=1");

			return db.queryForMap(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> isCentralPlanner(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		params.put("G_COMPANY_NO", auth.getCompanyNo());
		params.put("G_USER_NO", auth.getUserNo());
		String sql = null;
		try {
			sql = "select K_GR_PLAN_DASHBOard.FG_CENTRAL_PLANNER (:P_USER_NO,:G_COMPANY_NO,:G_USER_NO) is_central_planner from dual";

			return db.queryForMap(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> getPlanWitoutProd(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "select TO_CHAR(f_gr_plan_start_date,'DD-MON-RR') LAST_DATE  from dual";

			return db.queryForMap(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> getCalChange(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append("	SELECT COUNT(1) NO_OF_CAL_CHANGE");
			sql.append("	  FROM GR_CALENDAR ");
			sql.append("	 WHERE CHANGE_FLAG = 1");
			sql.append("	   AND INSTR (',' || :P_COMPANY_NO || ',', ',' || COMPANY_NO || ',') > 0");

			return db.queryForMap(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> updatePendingDetail(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> result = new HashMap<>();
		try {
			sql.append(" UPDATE ");
			sql.append(" GR_ORDERSIZEDTL ");
			sql.append(" SET EXTRA_CUT_PCT =:EXT_CUT_PCT,");
			sql.append(" CUT_ORDER_SL =:CUT_ORDER_SL ");
			sql.append(" WHERE ORDERSIZEDTL_NO=:ORDERSIZEDTL_NO ");

			db.update(sql.toString(), params);

			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "UPDATED SUCCESSFULLY");
			return result;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());

			result.put("P_OUT_CODE", "000");
			result.put("P_OUT_MSG", "Failed");
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int batchReloadProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOard.P_BATCH_RELOAD()} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> getLinesWorkingHoursSave(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> paramsForInsert = new HashMap<>();
		Map<String, Object> result = new HashMap<>();
		paramsForInsert.put("companyNo", params.get("COMPANY_NO"));
		paramsForInsert.put("calNo", params.get("CAL_NO"));
		paramsForInsert.put("lineNo", params.get("LINE_NO"));
		paramsForInsert.put("workingHour", params.get("WORKING_HOUR"));
		paramsForInsert.put("userNo", auth.getUserNo());
		paramsForInsert.put("ddStatus", params.get("DD_STATUS"));

		try {
			sql.append("	INSERT INTO BMS.GR_PLANWORKHOUR (");
			sql.append("	   PLANWORKHOUR_NO, CAL_NO, LINE_NO, ");
			sql.append("	   WORKING_HOUR, SS_CREATOR, SS_CREATED_ON, ");
			sql.append("	   COMPANY_NO, DD_STATUS,LINE_CHANGE_FLAG) ");
			sql.append(
					"	VALUES ( F_SEQUENCE('S_GR_PLANWORKHOUR') , :calNo, :lineNo, :workingHour, :userNo, TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :companyNo, :ddStatus,1)");

			db.update(sql.toString(), paramsForInsert);

			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "Inserted SUCCESSFULLY");
			return result;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			result.put("P_OUT_CODE", "000");
			result.put("P_OUT_MSG", "Insertion Failed");
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getLinesWorkingHours(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					"	SELECT   X1.CAL_NO, TO_CHAR(X1.CAL_DATE, 'DD-MON-RRRR') CAL_DATE, X1.LINE_NAME, X1.LINE_SL, X1.LINE_NO,");
			sql.append(
					"	         LP.PLANWORKHOUR_NO,NVL(LP.WORKING_HOUR,10)WORKING_HOUR , 'false' CHECKBOX_ST, NVL(LP.DD_STATUS,X1.DD_STATUS)DD_STATUS");
			sql.append("	    FROM (SELECT C.CAL_NO, C.CAL_DATE,C.DD_STATUS, NVL (L.LINE_ALIAS,");
			sql.append("	                                          L.LINE_NAME) LINE_NAME, L.LINE_NO,");
			sql.append("	                 L.LINE_SL");
			sql.append("	            FROM GR_CALENDAR C, HR_LINE L");
			sql.append("	           WHERE C.COMPANY_NO = :COMPANY_NO");
			sql.append("	             AND TRUNC (C.CAL_DATE) BETWEEN :START_DATE");
			sql.append("	                                      AND :END_DATE ");
			sql.append("	             AND INSTR (',' || :LINE_NO || ',', ',' || L.LINE_NO || ',') > 0) X1,");
			sql.append("	         GR_PLANWORKHOUR LP");
			sql.append("	   WHERE (X1.CAL_NO = LP.CAL_NO(+) AND X1.LINE_NO = LP.LINE_NO(+))");
			sql.append("	ORDER BY X1.CAL_DATE, X1.LINE_SL, X1.LINE_NAME");
			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int cutUnsettledProcedure(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> paramsForInsert = new HashMap<>();

		try {
			sql.append("{call K_GR_PLAN_DASHBOard.p_cut_unsettle(:USER_NO, :PRODBATCH_NO)} ");
			db.update(sql.toString(), params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> pendingToPlanQty(Map<String, Object> params) {

		StringBuilder sql = new StringBuilder();
		sql.append(
				"{call  K_GR_PLAN_DASHBOard.P_Pending_To_Plan_Qty_Adjust(:USER_NO,:SEWINGPLAN_NO,:NO_OF_COLOR,:SEWINGPLANDTL_NO,:ADJUSTMENT_QTY)} ");
		Map<String, Object> inParams = new HashMap<>();
		Map<String, Object> result = new HashMap<>();
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			inParams.put("USER_NO", params.get("USER_NO"));
			inParams.put("SEWINGPLAN_NO", params.get("SEWINGPLAN_NO"));
			inParams.put("NO_OF_COLOR", params.get("NO_OF_COLOR"));
			List<String> sewingplandtlNoList = (List<String>) params.get("SEWINGPLANDTL_NO");
			List<String> cutQtyList = (List<String>) params.get("ADJUSTMENT_QTY");
			try (Connection hikariCon = db.getJdbcTemplate().getDataSource().getConnection()) {
				if (hikariCon.isWrapperFor(OracleConnection.class)) {
					OracleConnection oracleConnection = hikariCon.unwrap(OracleConnection.class);
					ArrayDescriptor O_NUM_ARRAY = ArrayDescriptor.createDescriptor("NUMVARRAY", oracleConnection);
					Object[] arrSPDN = sewingplandtlNoList.toArray();
					ARRAY P_SEWINGPLANDTL_NO = new ARRAY(O_NUM_ARRAY, oracleConnection, arrSPDN);
					Object[] arrCQ = cutQtyList.toArray();
					ARRAY P_CUT_QTY = new ARRAY(O_NUM_ARRAY, oracleConnection, arrCQ);
					inParams.put("SEWINGPLANDTL_NO", P_SEWINGPLANDTL_NO);
					inParams.put("ADJUSTMENT_QTY", P_CUT_QTY);
				}
			} catch (Exception exceptionArr) {
				logger.info("EXCEPTION QUERY: ", sql.toString());
				logger.debug("EXCEPTION : " + exceptionArr.getMessage());
				result.put("P_OUT_CODE", "000");
				result.put("P_OUT_MSG", "Failed");
				throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + exceptionArr.getMessage());
			}
			int status = db.update(sql.toString(), inParams);
			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "Successfully Adjusted");
			return result;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			result.put("P_OUT_CODE", "000");
			result.put("P_OUT_MSG", "Failed");
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public void batchInActive(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		String procedure2 = "{call K_GR_PLAN_DASHBOard.p_batch_do_inactive (:P_USER_NO, :P_COMPANY_NO, :P_PRODBATCH_NO)}";

		try {

			Map<String, Object> param = new HashMap<>();

			param.put("P_USER_NO", ParserUtils.getLong(params, "P_USER_NO"));
			param.put("P_PRODBATCH_NO", ParserUtils.getLong(params, "P_PRODBATCH_NO"));
			param.put("P_COMPANY_NO", ParserUtils.getLong(params, "P_COMPANY_NO"));

			db.update(procedure2, param);

		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", procedure2);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getOrderDetail(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {

			sql.append("  SELECT O.ORDER_NO, O.SEASON SEASON_NAME, O.BUYER_ALIAS BUYER, O.STYLE STYLE, O.OUR_REF,");
			sql.append("         NVL (O.ORDER_QTY, 0) ORDER_QTY, E.USER_FULL_NAME, TO_CHAR(D.MAX_DEL_DT) MAX_DEL_DT,");
			sql.append("         NVL (T.CUT_QTY, 0) CUT_QTY, NVL (T1.OUTPUT_QTY, 0) OUTPUT_QTY,");
			sql.append("         NVL (T2.INPUT_QTY, 0) INPUT_QTY");
			sql.append("    FROM GR_ORDER_V O,");
			sql.append("         GR_USER_V E,");
			sql.append("         (SELECT   ORDER_NO, MAX (DEL_DATE) MAX_DEL_DT");
			sql.append("              FROM GR_ORDERDTL");
			sql.append("          GROUP BY ORDER_NO) D,");
			sql.append("         (SELECT   A.ORDER_NO, SUM (A.GMT_QTY) CUT_QTY");
			sql.append("              FROM GR_CUTDTL_V A");
			sql.append("          GROUP BY A.ORDER_NO) T,");
			sql.append("         (SELECT   PS.ORDER_NO, SUM (PH.PROD_QTY) OUTPUT_QTY");
			sql.append("              FROM GR_SEWING PS, GR_SEWINGDTL PH");
			sql.append("             WHERE PS.SEWING_NO = PH.SEWING_NO");
			sql.append("          GROUP BY PS.ORDER_NO) T1,");
			sql.append("         (SELECT   V.ORDER_NO, SUM (V.INPUT_QTY) INPUT_QTY");
			sql.append("              FROM GR_LINEINPUT_V V");
			sql.append("          GROUP BY V.ORDER_NO) T2");
			sql.append("   WHERE O.ORDER_NO = T.ORDER_NO(+)");
			sql.append("     AND O.ORDER_NO = T1.ORDER_NO(+)");
			sql.append("     AND O.ORDER_NO = T2.ORDER_NO(+)");
			sql.append("     AND O.ORDER_NO = D.ORDER_NO");
			sql.append("     AND O.MERCHAN_USER_NO = E.EMP_NO");
			sql.append("     AND O.ORDER_NO = NVL (:ORDER_NO, O.ORDER_NO)");
			sql.append("     AND O.BUYER_NO = NVL (:BUYER_NO, O.BUYER_NO)");
			sql.append("     AND O.ACTIVE_FLAG = 1");
			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> splitQueuedPlan(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		Map<String, Object> result = new HashMap<>();

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withSchemaName("BMS")
					.withCatalogName("K_GR_PLAN_DASHBOARD").withProcedureName("P_ONE_SPLIT_MULTIPLE_COLOR_NEW")
					.withoutProcedureColumnMetaDataAccess()
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLAN_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_NO_OF_COLOR", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLANDTL_NO", OracleTypes.ARRAY, "NUMVARRAY"),
							new SqlParameter("P_CUT_QTY", OracleTypes.ARRAY, "NUMVARRAY"));

			List<Integer> sewingPlanDtlNo = (List<Integer>) params.get("P_SEWINGPLANDTL_NO");
			List<Integer> cutQty = (List<Integer>) params.get("P_CUT_QTY");

			try (Connection connection = db.getJdbcTemplate().getDataSource().getConnection()
					.unwrap(OracleConnection.class)) {

				ArrayDescriptor sewingPlanDtlDescriptor = ArrayDescriptor.createDescriptor("NUMVARRAY", connection);
				ARRAY sewingPlanDtlArray = new ARRAY(sewingPlanDtlDescriptor, connection, sewingPlanDtlNo.toArray());

				ArrayDescriptor cutQtyDescriptor = ArrayDescriptor.createDescriptor("NUMVARRAY", connection);
				ARRAY cutQtyArray = new ARRAY(cutQtyDescriptor, connection, cutQty.toArray());

				MapSqlParameterSource paramSource = new MapSqlParameterSource()
						.addValue("P_USER_NO", params.get("P_USER_NO"))
						.addValue("P_SEWINGPLAN_NO", params.get("P_SEWINGPLAN_NO"))
						.addValue("P_NO_OF_COLOR", params.get("P_NO_OF_COLOR"))
						.addValue("P_SEWINGPLANDTL_NO", sewingPlanDtlArray).addValue("P_CUT_QTY", cutQtyArray);

				result = jdbcCall.execute(paramSource);

				return result;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage());
		} finally {
			long elapsedTime = Calendar.getInstance().getTimeInMillis() - startTime;
			logger.debug("TERMINATING SQL EXECUTION. TIME REQUIRED: " + elapsedTime + " MS");
		}
	}

	@Override
	public Map<String, Object> planMergeProcedure(Map<String, Object> params) {

		Map<String, Object> result = null;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate())

					.withCatalogName("K_GR_PLAN_DASHBOARD").withProcedureName("P_MERGEPLAN")
					.declareParameters(new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLAN_NOS", java.sql.Types.VARCHAR));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_SEWINGPLAN_NOS", (String) params.get("P_SEWINGPLAN_NOS"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		}

		return result;

	}

	@Override
	public int queueBatchInactive(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> paramsForProcedure = new HashMap<>();
		paramsForProcedure.put("P_USER_NO", ParserUtils.getLong(params, "P_USER_NO"));
		paramsForProcedure.put("P_PLAN_DETAIL_ID", ParserUtils.getLong(params, "P_PLAN_DETAIL_ID"));

		try {
			sql.append("{call K_GR_PLAN_DASHBOARD.P_PLAN_DO_INACTIVE(:P_USER_NO, :P_PLAN_DETAIL_ID)} ");
			db.update(sql.toString(), paramsForProcedure);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int planActiveResponse(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> paramsForProcedure = new HashMap<>();
		paramsForProcedure.put("P_USER_NO", ParserUtils.getLong(params, "P_USER_NO"));
		paramsForProcedure.put("P_PLAN_DETAIL_ID", ParserUtils.getLong(params, "P_PLAN_DETAIL_ID"));

		try {
			sql.append("{call K_GR_PLAN_DASHBOARD.p_plan_do_active(:P_USER_NO, :P_PLAN_DETAIL_ID)} ");
			db.update(sql.toString(), paramsForProcedure);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int batchActive(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();
		Map<String, Object> paramsForProcedure = new HashMap<>();
		paramsForProcedure.put("P_USER_NO", ParserUtils.getLong(params, "P_USER_NO"));
		paramsForProcedure.put("P_COMPANY_NO", ParserUtils.getLong(params, "P_COMPANY_NO"));
		paramsForProcedure.put("P_PRODBATCH_NO", ParserUtils.getLong(params, "P_PRODBATCH_NO"));

		try {
			sql.append("{call K_GR_PLAN_DASHBOARD.P_BATCH_DO_ACTIVE(:P_USER_NO, :P_COMPANY_NO, :P_PRODBATCH_NO)} ");
			db.update(sql.toString(), paramsForProcedure);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> setCentralPlans(Map<String, Object> params) {

		Map<String, Object> outParams = new HashMap<>();
		try {

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("P_USER_NO", params.get("USER_NO"));
			map.put("P_ORDERDTL_NOS", params.get("ORDERDTL_NO"));
			map.put("P_COMPANY_NO", params.get("COMPANY_NO"));

			outParams = spRepo.callProcedure("K_GR_PLAN_DASHBOARD", "P_CENTER_PLAN", map);

			return outParams;

		} catch (Exception e) {
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		}

	}

	@Override
	public Map<String, Object> getLinesWorkingHoursUpdate(Map<String, Object> params) {
		StringBuilder sql = new StringBuilder();

//        params.put("SS_MODIFIER", auth.getUserNo());
		Map<String, Object> result = new HashMap<>();
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			sql.append("	UPDATE GR_PLANWORKHOUR");
			sql.append("	   SET CAL_NO = :CAL_NO,");
			sql.append("	       LINE_NO = :LINE_NO,");
			sql.append("	       WORKING_HOUR = :WORKING_HOUR, ");
			sql.append("	       SS_MODIFIER = :USER_NO,");
			sql.append("	       SS_MODIFIED_ON = TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'),");
			sql.append("	       DD_STATUS = :DD_STATUS,");
			sql.append("	       LINE_CHANGE_FLAG = 1");
			sql.append("	 WHERE PLANWORKHOUR_NO = :PLANWORKHOUR_NO");

			db.update(sql.toString(), params);
			result.put("P_OUT_CODE", "001");
			result.put("P_OUT_MSG", "Data updated successfully!");
			return result;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> accHolderNameList(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT ACC_HOLDER_NO,");
			sql.append(" ACC_HOLDER_NAME,");
			sql.append(" JOBTITLE FROM GR_ACC_HOLDER_V");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> merchandiserList(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT MERCHAN_NAME, MERCHAN_USER_NO");
			sql.append(" FROM GR_MERCHAN_V");
			sql.append(" ORDER BY 1");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> seasonsByBuyer(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT   SEASON_NAME, BUYERSEASON_NO");
			sql.append(" FROM GR_BUYERSEASON");
			sql.append(" WHERE BUYER_NO = :BUYER_NO");
			sql.append(" ORDER BY 1");

			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public List<Map<String, Object>> getAllCompanies(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		StringBuilder sql = new StringBuilder();

		try {

			sql.append("SELECT 'ALL' COMPANY_NAME, -1 COMPANY_NO");
			sql.append(" FROM DUAL");
			sql.append(" UNION ALL");
			sql.append(" SELECT V.COMPANY_NAME, V.COMPANY_NO");
			sql.append(" FROM SA_COMPANY V, SA_GRANTCOMPANY G");
			sql.append(" WHERE V.COMPANY_NO = G.COMPANY_NO AND G.USER_NO = :USER_NO");
			sql.append(" ORDER BY COMPANY_NO ");
			return db.queryForList(sql.toString(), params);
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map<String, Object> getOneColorMultiplePart(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			// Initialize SimpleJdbcCall with schema and package
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()) // Specify the
																				// schema name
					.withCatalogName("K_GR_PLAN_DASHBOARD") // Specify the package name
					.withProcedureName("P_ONE_COLOR_MULTIPLE_SPLIT_NEW") // Specify the procedure name
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLAN_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLANDTL_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_CUT_QTY", java.sql.Types.VARCHAR));

			// Prepare the input parameters with explicit casting
			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_SEWINGPLAN_NO", (Number) params.get("P_SEWINGPLAN_NO"))
					.addValue("P_SEWINGPLANDTL_NO", (Number) params.get("P_SEWINGPLANDTL_NO"))
					.addValue("P_CUT_QTY", (String) params.get("P_CUT_QTY"));

			System.out.println(paramSource.getValues());
			// Execute the stored procedure
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> projectionCenterPlan(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_PROJECTION_CENTER_PLAN")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTIONDTL_NOS", java.sql.Types.VARCHAR),
							new SqlParameter("P_COMPANY_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_PROJECTIONDTL_NOS", (String) params.get("P_PROJECTIONDTL_NOS"))
					.addValue("P_COMPANY_NO", (Number) params.get("P_COMPANY_NO"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> projectionCenterPlanRevoke(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_PROJECTION_CENTER_PLAN_REVOKE")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTIONDTL_NOS", java.sql.Types.VARCHAR));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_PROJECTIONDTL_NOS", (String) params.get("P_PROJECTIONDTL_NOS"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> projectionMoveToQueue(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_PROJECTION_MOVE_TO_QUEUE")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTION_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTIONDTL_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_COMPANY_NO", (Number) params.get("P_COMPANY_NO"))
					.addValue("P_PROJECTION_NO", (Number) params.get("P_PROJECTION_NO"))
					.addValue("P_PROJECTIONDTL_NO", (Number) params.get("P_PROJECTIONDTL_NO"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> pendingToprojectionPoAdjust(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_PENDING_TO_PROJECTION_PO_ADJUST")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLAN_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_NO_OF_COLOR", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTIONDTL_ADJUST_QTY", java.sql.Types.VARCHAR));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_SEWINGPLAN_NO", (Number) params.get("P_SEWINGPLAN_NO"))
					.addValue("P_COMPANY_NO", (Number) params.get("P_COMPANY_NO"))
					.addValue("P_NO_OF_COLOR", (Number) params.get("P_NO_OF_COLOR"))
					.addValue("P_PROJECTIONDTL_ADJUST_QTY", (String) params.get("P_PROJECTIONDTL_ADJUST_QTY"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> setPlanMerge(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_MERGEPLAN_NEW")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_USER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SEWINGPLAN_NOS", java.sql.Types.VARCHAR));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_USER_NO", (Number) params.get("P_USER_NO"))
					.addValue("P_SEWINGPLAN_NOS", (String) params.get("P_SEWINGPLAN_NOS"));

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> projToRegMoveToQueue(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_PROJ_TO_REG_MOVE_TO_QUEUE")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_SEWINGPLAN_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_NO_OF_COLOR", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTIONDTL_SIZEDTL_PLAN_QTY", java.sql.Types.VARCHAR),
							new SqlParameter("G_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("G_USER_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_SEWINGPLAN_NO", (Number) params.get("P_SEWINGPLAN_NO"))
					.addValue("P_NO_OF_COLOR", (Number) params.get("P_NO_OF_COLOR"))
					.addValue("P_PROJECTIONDTL_SIZEDTL_PLAN_QTY",
							(String) params.get("P_PROJECTIONDTL_SIZEDTL_PLAN_QTY"))
					.addValue("G_COMPANY_NO", (Number) auth.getCompanyNo())
					.addValue("G_USER_NO", (Number) auth.getUserNo());

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map<String, Object> projToRegMoveToBoard(Map<String, Object> params) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_GR_PLAN_DASHBOARD")
					.withProcedureName("P_PROJ_TO_REG_MOVE_TO_BOARD")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlParameter("P_SEWINGPLAN_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_NO_OF_COLOR", java.sql.Types.NUMERIC),
							new SqlParameter("P_PROJECTIONDTL_SIZEDTL_PLAN_QTY", java.sql.Types.VARCHAR),
							new SqlParameter("G_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("G_USER_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_SEWINGPLAN_NO", (Number) params.get("P_SEWINGPLAN_NO"))
					.addValue("P_NO_OF_COLOR", (Number) params.get("P_NO_OF_COLOR"))
					.addValue("P_PROJECTIONDTL_SIZEDTL_PLAN_QTY",
							(String) params.get("P_PROJECTIONDTL_SIZEDTL_PLAN_QTY"))
					.addValue("G_COMPANY_NO", (Number) auth.getCompanyNo())
					.addValue("G_USER_NO", (Number) auth.getUserNo());

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public int setHaltProjectionPlan(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOARD.P_PROJECTION_PLAN_HALT_GRANT (:P_USER_NO, :P_PROJECTIONDTL_NO )} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public int setHaltProjectionPlanRevoke(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		String sql = null;
		try {
			sql = "{call K_GR_PLAN_DASHBOARD.P_PROJECTION_PLAN_HALT_REVOKE (:P_USER_NO, :P_PROJECTIONDTL_NO )} ";

			db.update(sql, params);
			return 1;
		} catch (Exception e) {
			logger.info("EXCEPTION QUERY: ", sql);
			logger.debug("EXCEPTION : " + e.getMessage());
			throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
		} finally {
			logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : "
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
		}
	}

	@Override
	public Map planMoveToQueue(Map<String, Object> params) {
		Map<String, Object> restult = spRepo.callProcedure("K_GR_PLAN_DASHBOARD", "P_PLAN_MOVE_TO_QUEUE", params);
		return restult;
	}

	@Override
	public Map planColorMoveToQueue(Map<String, Object> params) {
		Map<String, Object> restult = spRepo.callProcedure("K_GR_PLAN_DASHBOARD", "P_PLAN_COLOR_MOVE_TO_QUEUE", params);
		return restult;
	}

	@Override
	public Map<String, Object> pendingBalToPlanQtyAdjust(Map<String, Object> params) {
		Map<String, Object> result = new HashMap<>();
		String call = "{ call K_GR_PLAN_DASHBOARD.P_PENDING_BAL_TO_PLAN_QTY_ADJUST(?, ?, ?, ?, ?, ?, ?) }";

		try (Connection conn = db.getJdbcTemplate().getDataSource().getConnection()) {
			OracleConnection oracleConn = conn.unwrap(OracleConnection.class);
			CallableStatement stmt = oracleConn.prepareCall(call);

			// OUT parameters
			stmt.registerOutParameter(1, Types.VARCHAR); // P_OUT_CODE
			stmt.registerOutParameter(2, Types.VARCHAR); // P_OUT_MSG

			// IN parameters
			stmt.setLong(3, Long.parseLong(params.get("USER_NO").toString()));
			stmt.setLong(4, Long.parseLong(params.get("SEWINGPLAN_NO").toString()));
			stmt.setLong(5, Long.parseLong(params.get("NO_OF_COLOR").toString()));

			// Convert input lists to Oracle arrays using modern API
			List<String> sewingDtlList = (List<String>) params.get("SEWINGPLANDTL_NO");
			List<String> adjustQtyList = (List<String>) params.get("ADJUST_QTY");

			Object[] sewingDtlArray = sewingDtlList.toArray(new Object[0]);
			Object[] adjustQtyArray = adjustQtyList.toArray(new Object[0]);

			Array oracleSewingDtlArray = oracleConn.createOracleArray("NUMVARRAY", sewingDtlArray);
			Array oracleAdjustQtyArray = oracleConn.createOracleArray("NUMVARRAY", adjustQtyArray);

			stmt.setArray(6, oracleSewingDtlArray);
			stmt.setArray(7, oracleAdjustQtyArray);

			// Execute procedure
			stmt.execute();

			result.put("P_OUT_CODE", stmt.getString(1));
			result.put("P_OUT_MSG", stmt.getString(2));

			stmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			result.put("P_OUT_CODE", "000");
			result.put("P_OUT_MSG", "Error: " + e.getMessage());
		}

		return result;
	}
}
