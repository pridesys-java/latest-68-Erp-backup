/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import com.pridesyserp.bi.constants.Keys;
import com.pridesyserp.bi.dto.SessionInfo;
import com.pridesyserp.bi.utils.AppUtils;

@Component
public class CommonDAO {

	private static CommonDAO instance = new CommonDAO();
	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	protected CommonDAO() {
	}

	public static CommonDAO getInstance() {
		return instance;
	}

	public JSONArray getMenu(Connection connection, String userNo, long companyNo, String menuType) {
		long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" WITH menu AS ");
			sql.append("     (SELECT DISTINCT 'M' || m.menu_no obj_no, m.menu_name obj_name, m.sl_no, ");
			sql.append("                      'M' || m.parent_menu_no parent_obj_no, m.menu_id, ");
			sql.append("                      p.menu_id parent_menu_id ");
			sql.append("                 FROM sa_menu m, sa_menu p ");
			sql.append("                WHERE m.parent_menu_no = p.menu_no(+) ");
			sql.append("                  AND m.active_stat = 1 ");
			sql.append("                  AND NVL (m.php_flag, 0) = 1 ");
			sql.append("           START WITH EXISTS ( ");
			sql.append("                         SELECT 1 ");
			sql.append("                           FROM sa_useraccessctrl_v e ");
			sql.append("                          WHERE m.menu_no = e.menu_no ");
			sql.append("                            AND submenu_type = '" + menuType + "' ");
			sql.append("                            AND NVL (e.php_flag, 0) = 1 ");
			sql.append("                            AND user_no = TO_NUMBER (" + userNo + ") ");
			sql.append("                            AND company_no = TO_NUMBER (" + companyNo + ")) ");
			sql.append("           CONNECT BY m.menu_no = PRIOR m.parent_menu_no) ");
			sql.append(" SELECT * ");
			sql.append("  FROM (SELECT     1 init, LEVEL lvl, obj_name, ");
			sql.append("                   CASE ");
			sql.append("                      WHEN CONNECT_BY_ISLEAF = 0 ");
			sql.append("                         THEN (CASE ");
			sql.append("                                  WHEN LEVEL = 1 ");
			sql.append("                                     THEN 'fa-forward' ");
			sql.append("                                  WHEN LEVEL = 2 ");
			sql.append("                                     THEN 'fa-chevron-right' ");
			sql.append("                                  WHEN LEVEL = 3 ");
			sql.append("                                     THEN 'fa-angle-double-right' ");
			sql.append("                                  ELSE 'fa-caret-right' ");
			sql.append("                               END ");
			sql.append("                              ) ");
			sql.append("                      ELSE (CASE ");
			sql.append("                               WHEN 'G' = '" + menuType + "' ");
			sql.append("                                  THEN 'fa-pie-chart' ");
			sql.append("                               WHEN 'F' = '" + menuType + "' ");
			sql.append("                                  THEN 'fa-file-text' ");
			sql.append("                               WHEN 'P' = '" + menuType + "' ");
			sql.append("                                  THEN 'fa-file-text' ");
			sql.append("                               ELSE 'fa-file-text' ");
			sql.append("                            END ");
			sql.append("                           ) ");
			sql.append("                   END icon, ");
			sql.append("                   obj_no, parent_obj_no, menu_id, ");
			sql.append("                   (CASE ");
			sql.append("                       WHEN SUBSTR (parent_obj_no, 1, 1) = 'M' ");
			sql.append("                          THEN (SELECT menu_id||'_'||parent_obj_no ");
			sql.append("                                  FROM sa_menu ");
			sql.append("                                 WHERE menu_no = SUBSTR (parent_obj_no, 2)) ");
			sql.append("                       ELSE (SELECT submenu_id ");
			sql.append("                               FROM sa_submenu ");
			sql.append("                              WHERE submenu_no = parent_obj_no) ");
			sql.append("                    END ");
			sql.append("                   ) parent_menu_id, ");
			sql.append("                   CONNECT_BY_ISLEAF is_object ");
			sql.append("              FROM (SELECT obj_no, obj_name, sl_no, parent_obj_no, menu_id, ");
			sql.append("                           parent_menu_id ");
			sql.append("                      FROM menu ");
			sql.append("                    UNION ALL ");
			sql.append("                    SELECT TO_CHAR (submenu_no) obj_no, ");
			sql.append("                           submenu_name_user obj_name, sl_no, ");
			sql.append("                           'M' || menu_no parent_obj_no, submenu_id menu_id, ");
			sql.append("                           NULL parent_menu_id ");
			sql.append("                      FROM sa_useraccessctrl_v ");
			sql.append("                     WHERE submenu_type = '" + menuType + "' ");
			sql.append("                       AND NVL(php_flag, 0) = 1 ");
			sql.append("                       AND user_no = TO_NUMBER (" + userNo + ") ");
			sql.append("                       AND company_no = TO_NUMBER (" + companyNo + ") ");
			sql.append("                    UNION ALL ");
			sql.append("                    SELECT TO_CHAR (submenu_no) obj_no, ");
			sql.append("                           submenu_name_user obj_name, sl_no, ");
			sql.append("                           TO_CHAR (para_submenu_no) parent_obj_no, ");
			sql.append("                           submenu_id menu_id, NULL parent_menu_id ");
			sql.append("                      FROM sa_submenu ");
			sql.append("                     WHERE para_submenu_no IN ( ");
			sql.append("                              SELECT submenu_no ");
			sql.append("                                FROM sa_useraccessctrl_v ");
			sql.append("                               WHERE submenu_type = 'G'");
			sql.append("                                 AND NVL (php_flag, 0) = 1 ");
			sql.append("                                 AND user_no = TO_NUMBER (" + userNo + ") ");
			sql.append("                                 AND company_no = TO_NUMBER (" + companyNo + "))) ");
			sql.append("        START WITH parent_obj_no = 'M' ");
			sql.append("        CONNECT BY PRIOR obj_no = parent_obj_no ");
			sql.append("          ORDER SIBLINGS BY sl_no)");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONArray rows = AppUtils.toJsonArray(rs);
			rs.close();
			return rows;
		} catch (SQLException e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getCompanies(Connection connection, String userName) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					" SELECT U.USER_NAME, C.COMPANY_NO, C.COMPANY_NAME, M.COMPANY_WEBSITE FROM SA_USER U, SA_GRANTCOMPANY_V C, SA_COMPANY M WHERE U.USER_NO = C.USER_NO AND C.COMPANY_NO = M.COMPANY_NO AND upper(u.USER_NAME) = upper('"
							+ userName + "') ");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONArray rows = AppUtils.toJsonArray(rs);
			rs.close();
			return rows;
		} catch (Exception exception) {
			throw new IllegalArgumentException("Exception ", exception);
		}
	}

	public JSONObject getUserInfo(Connection connection, String userName, String password, long companyNo) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		long time = Calendar.getInstance().getTimeInMillis();

		try {
			sql.append("SELECT u.user_no, u.user_name,h.emp_id, h.emp_no emp_no, h.emp_name, h.jobtitle, h.bu_name, ");
			sql.append(" f_Password('" + userName + "', '" + Calendar.getInstance().getTimeInMillis()
					+ "') SESSION_KEY, ");
			sql.append(companyNo);
			sql.append(" company_no, (SELECT c.company_name ");
			sql.append("FROM sa_company c ");
			sql.append("WHERE c.company_no =");
			sql.append(companyNo);
			sql.append(") company_name ");
			sql.append("FROM (SELECT user_no, user_name ");
			sql.append("FROM sa_user ");
			sql.append("WHERE UPPER (user_name) = UPPER ('");
			sql.append(userName);
			sql.append("') AND user_pwd = f_password ('");
			sql.append(userName);
			sql.append("', '");
			sql.append(password);
			sql.append("')) u ");
			sql.append("JOIN ");
			sql.append("hr_emp_v h ON u.user_no = h.user_no ");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public SessionInfo getLoginSessionInfo(Connection connection) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		SessionInfo info = new SessionInfo();

		try {
			sql.append(
					" SELECT f_pkno_sequence ('S_SA_SESSION') session_no, SID, serial# SERIAL, username DB_USER_NAME,");
			sql.append(" prev_sql_id PREV_SQL_ID, program, schemaname, server");
			sql.append(" FROM v$session");
			sql.append(" WHERE audsid = (SELECT USERENV ('SESSIONID')");
			sql.append(" FROM DUAL)");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet resultSet = preparedStatement.executeQuery();// close

			while (resultSet.next()) {
				info.SESSION_NO = resultSet.getString("SESSION_NO");
				info.SID = resultSet.getString("SID");
				info.SERIAL = resultSet.getString("SERIAL");
				info.DB_USER_NAME = resultSet.getString("DB_USER_NAME");
				info.PROGRAM = resultSet.getString("PROGRAM");
				info.SCHEMA_NAME = resultSet.getString("SCHEMANAME");
				info.SERVER = resultSet.getString("SERVER");
				info.PREV_SQL_ID = resultSet.getString("PREV_SQL_ID");
			}
			resultSet.close();

			return info;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void insertLoginSuccessLog(Connection connection, SessionInfo info) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" INSERT INTO sa_session");
			sql.append(" (session_no, user_no, company_no, SID,");
			sql.append(" serial#, session_stat, logon_dt, ss_creator, ss_created_on,");
			sql.append(" ss_og_no, ip_addr_curr, os_user_name, logon_pc_name, os_name,");
			sql.append(" os_timezone, os_region, db_username, status, db_prev_sql_id,");
			sql.append(" db_program, db_schemaname, db_connection_server, APP_OS_NAME)");
			sql.append(" VALUES ( '" + info.SESSION_NO + "', '" + info.USER_NO + "', '" + info.COMPANY_NO + "', '"
					+ info.SID + "',");
			sql.append(" '" + info.SERIAL + "', 1, SYSDATE, '" + info.USER_NO + "', SYSDATE,");
			sql.append(" '" + info.COMPANY_NO + "', '" + info.CLIENT_IP + "', '" + info.PC_USER_NAME + "', '"
					+ info.PC_NAME + "', '" + info.OS + "',");
			sql.append(" '" + info.TIME_ZONE + "', '" + info.REGION + "', '" + info.DB_USER_NAME + "', '" + info.STATUS
					+ "', '" + info.PREV_SQL_ID + "',");
			sql.append(" '" + info.PROGRAM + "', '" + info.SCHEMA_NAME + "', '" + info.SERVER + "', '"
					+ info.APP_OS_NAME + "'");
			sql.append(" )");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			rs.close();
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void insertLoginFailureLog(Connection connection, SessionInfo info) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append("{ call p_session_login_faliure (");
			sql.append("'" + info.LOGIN_USER_NAME + "',");
			sql.append("'" + info.LOGIN_PASSWORD + "',");
			sql.append("" + info.SESSION_NO + ",");
			sql.append("'" + info.SID + "',");
			sql.append("'" + info.SERIAL + "',");
			sql.append("'" + info.PC_USER_NAME + "',");
			sql.append("'" + info.OS + "',");
			sql.append("'" + info.TIME_ZONE + "',");
			sql.append("'" + info.REGION + "',");
			sql.append("'" + info.CLIENT_IP + "',");
			sql.append("'" + info.CLIENT_IP + "',");
			sql.append("'" + info.PC_NAME + "',");
			sql.append("'" + info.DB_USER_NAME + "',");
			sql.append("'" + info.SERVER + "',");
			sql.append("'" + info.SCHEMA_NAME + "',");
			sql.append("'" + info.PROGRAM + "',");
			sql.append("'" + info.PREV_SQL_ID + "',");
			sql.append("" + info.COMPANY_NO + "");
			sql.append(")}");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			rs.close();
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void insertLogoutLog(Connection connection, String userNo, String sessionNo) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here

			sql.append(" UPDATE sa_session");
			sql.append(" SET session_stat = '0',");
			sql.append(" logout_type = 'Normal',");
			sql.append(" logout_dt = SYSDATE");
			sql.append(" WHERE user_no = " + userNo);
			sql.append(" AND session_no = " + sessionNo);

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			rs.close();
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getFavourite(Connection connection, Long userNo, String subMenuId) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" SELECT G.GRAPH_NO, DTL_NAME GRAPH_NAME, SHORT_NAME,");
			sql.append(" (CASE");
			sql.append(" WHEN S.DEFAULT_GRAPH_NO = G.GRAPH_NO");
			sql.append(" THEN 1");
			sql.append(" ELSE NULL");
			sql.append(" END) DEF_GRAPH,");
			sql.append(" (SELECT 1");
			sql.append(" FROM SA_MYMENU");
			sql.append(" WHERE SUBMENU_NO = S.SUBMENU_NO");
			sql.append(" AND GRAPH_NO = G.GRAPH_NO");
			sql.append(" AND USER_NO =");
			sql.append(userNo);
			sql.append(") FAV_GRAPH");
			sql.append(" FROM SA_SUBMENUGRAPH G,");
			sql.append(" SA_SUBMENU S,");
			sql.append(" (SELECT *");
			sql.append(" FROM SA_LOOKUPDTL");
			sql.append(" WHERE LOOKUP_NO = 5009 AND ACTIVE_STAT = 1) L");
			sql.append(" WHERE G.SUBMENU_NO = S.SUBMENU_NO");
			sql.append(" AND G.GRAPH_NO = L.LOOKUPDTL_NO");
			sql.append(" AND S.SUBMENU_ID ='");
			sql.append(subMenuId + "'");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getFavouriteList(Connection connection, Long userNo, long companyNo, String menuType) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" SELECT p.parent_name, parent_sl, m.submenu_id, e.submenu_type,");
			sql.append(" l.dtl_name graph_name, l.short_name, m.sl_no");
			sql.append(" FROM sa_useraccessctrl_v e,");
			sql.append(" (SELECT NVL (sm.para_submenu_no, sm.submenu_no) para_submenu_no,");
			sql.append(" sm.SUBMENU_ID, mm.submenu_no, mm.sl_no, mm.user_no,");
			sql.append(" mm.graph_no");
			sql.append(" FROM sa_submenu sm, sa_mymenu mm");
			sql.append(" WHERE sm.submenu_no = mm.submenu_no and sm.active_stat = 1) m,");
			sql.append(" (SELECT t1.menu_no, m.menu_name parent_name, m.sl_no parent_sl");
			sql.append(" FROM (SELECT     m.menu_no, m.menu_name, m.parent_menu_no, menu_id,");
			sql.append(" CONNECT_BY_ROOT (m.menu_no) root_parent");
			sql.append(" FROM sa_menu m");
			sql.append(" WHERE m.active_stat = 1 AND NVL (m.php_flag, 0) = 1");
			sql.append(" START WITH parent_menu_no IS NULL");
			sql.append(" CONNECT BY PRIOR menu_no = parent_menu_no) t1,");
			sql.append(" sa_menu m");
			sql.append(" WHERE t1.root_parent = m.menu_no) p,");
			sql.append(" (SELECT *");
			sql.append(" FROM sa_lookupdtl");
			sql.append(" WHERE lookup_no = 5009 AND active_stat = 1) l");
			sql.append(" WHERE e.submenu_no = m.para_submenu_no");
			sql.append(" AND e.menu_no = p.menu_no");
			sql.append(" AND e.user_no = m.user_no");
			sql.append(" AND NVL (m.graph_no, 0) = l.lookupdtl_no(+)");
			sql.append(" AND NVL (e.php_flag, 0) = 1");
			sql.append("   AND E.SUBMENU_TYPE = '" + menuType + "'");
			sql.append(" AND m.user_no = TO_NUMBER (");
			sql.append(userNo);
			sql.append(") AND e.company_no = TO_NUMBER (");
			sql.append(companyNo);
			sql.append(") order by p.parent_sl, m.sl_no");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getBuyers(Connection connection) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append(" SELECT NVL(B.BUYER_ALIAS,B.BUYER_NAME) ");
			sql.append(" BUYER,B.BUYER_NO");
			sql.append(" FROM GR_BUYER_V B");
			sql.append(" ORDER BY 1");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getOurRefByBuyer(Connection connection, Long buyerNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" SELECT o.OUR_REF,o.STYLE,o.ORDER_NO,o.BUYERSTYLE_NO,o.OUR_REF_NO");
			sql.append(" FROM GR_ORDER_V o");
			sql.append(" where o.BUYER_NO=nvl(");
			sql.append(buyerNo);
			sql.append(" ,o.BUYER_NO)");
			sql.append(" ORDER BY 1");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getOrderPI(Connection connection, Long ORDER_NO, Long COMPANY_NO) {
		Long startTime = AppUtils.getCurrentTime();
		ORDER_NO = ORDER_NO != 0 ? ORDER_NO : null;
		StringBuilder sql = new StringBuilder();

		System.out
				.println("ORDER_NO :: :: : ::::::::::::::::::::" + ORDER_NO + " :::::::::::::::::::::: " + COMPANY_NO);

		sql.append(" SELECT DISTINCT OD.ORDERPI_NO,P.PI_ID ORDERPI_ID");
		sql.append(" FROM GR_ORDERDTL OD, SL_PI P");
		sql.append(" WHERE OD.ORDERPI_NO = P.PI_NO(+) AND P.PI_ID IS NOT NULL");
		sql.append(" AND OD.ORDER_NO=NVL(");
		sql.append(ORDER_NO);
		sql.append(",OD.ORDER_NO)");
		sql.append("AND OD.COMPANY_NO =");
		sql.append(COMPANY_NO);

		try {
			PreparedStatement stmt = connection.prepareStatement(sql.toString());
			ResultSet rs = stmt.executeQuery();
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getOurRefByBatch(Connection connection, Long ORDER_NO) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" SELECT bt.BATCH_NO,bt.ID prodbatch_no");
			sql.append(" FROM GR_PRODBATCH bt");
			sql.append(" where bt.ORDER_NO =nvl(");
			sql.append(ORDER_NO);
			sql.append(",bt.ORDER_NO)");
			sql.append(" ORDER BY 1");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getColorByOurRef(Connection connection, Long ORDER_NO) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT d6.ITEM_COLOR,d6.PID ordercolor_no");
			sql.append(" FROM GR_ORDERCOLOR d6");
			sql.append(" where d6.ORDER_NO =nvl(");
			sql.append(ORDER_NO);
			sql.append(",d6.ORDER_NO)");
			sql.append(" ORDER BY 1");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getMenuPath(String subMenuId) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT menu_path, obj_name ");
			sql.append(" FROM ( ");
			sql.append("     SELECT obj_id, ");
			sql.append("            SUBSTR(SYS_CONNECT_BY_PATH(obj_name, '>'), 2) AS menu_path, ");
			sql.append("            obj_name ");
			sql.append("       FROM ( ");
			sql.append("             SELECT 'M' || m.menu_no AS obj_no, ");
			sql.append("                    m.menu_name AS obj_name, ");
			sql.append("                    'M' || m.parent_menu_no AS parent_obj_no, ");
			sql.append("                    menu_id AS obj_id ");
			sql.append("               FROM sa_menu m ");
			sql.append("              WHERE m.active_stat = 1 AND NVL(m.php_flag, 0) = 1 ");
			sql.append("             UNION ALL ");
			sql.append("             SELECT TO_CHAR(s.submenu_no) AS obj_no, ");
			sql.append("                    s.submenu_name_user AS obj_name, ");
			sql.append("                    NVL(TO_CHAR(s.para_submenu_no), 'M' || menu_no) AS parent_obj_no, ");
			sql.append("                    submenu_id AS obj_id ");
			sql.append("               FROM sa_submenu s ");
			sql.append("              WHERE s.active_stat = 1 ");
			sql.append("          ) ");
			sql.append(" START WITH parent_obj_no = 'M' ");
			sql.append(" CONNECT BY PRIOR obj_no = parent_obj_no ");
			sql.append(" ) ");
			sql.append(" WHERE obj_id = NVL(:subMenuId, obj_id) ");

			Map<String, Object> paramMap = new HashMap<>();
			paramMap.put("subMenuId", subMenuId);

			List<Map<String, Object>> resultList = namedParameterJdbcTemplate.queryForList(sql.toString(), paramMap);

			JSONArray dataArray = new JSONArray();
			for (Map<String, Object> row : resultList) {
				dataArray.put(new JSONObject(row));
			}

			JSONObject response = new JSONObject();
			response.put("data", dataArray);
			response.put("status", "success");

			return response;

		} catch (Exception e) {
			throw new IllegalArgumentException("Error fetching menu path for subMenuId: " + subMenuId, e);
		}
	}

	public int getSessionId(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" select userenv('sessionid') from dual ");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONObject row = AppUtils.toJsonObject(rs);
			int sessionId = rs.getInt(1);
			rs.close();
			return sessionId;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getPorts(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT DISTINCT PORT_NAME DISPALY_TEXT, ");
			sql.append(
					" PORT_NO INNER_VALUE FROM GR_PORT P, GR_IMPORT S WHERE P.PORT_NO = S.DISCHARGE_PORT_NO ORDER BY 1");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getItems(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("SELECT * FROM APPS_GROUP_V WHERE SUBITEM_OF IS NULL");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray test(Connection connection, Map<String, String> params) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = null;

		try {
			// append SQL query here
			String subMenuId = params.get(Keys.P_SUB_MENU_ID);

			params.remove(Keys.P_SUB_MENU_ID);
			String baseSql = getSqlText(connection, subMenuId);// close

			sql = new StringBuilder(baseSql);
			Iterator<String> paramsIterator = params.keySet().iterator();

			while (paramsIterator.hasNext()) {
				String key = paramsIterator.next();
				String value = "'" + params.get(key) + "'";
				Pattern p = Pattern.compile(key);
				Matcher m = p.matcher(sql);
				String test = m.replaceAll(value);
				sql = new StringBuilder();
				sql.append(test);
			}
			String finalString = sql.toString();

			String test2 = finalString.replaceAll(":P_(.*) ", " '' ");
			PreparedStatement preparedStatement = connection.prepareStatement(test2);
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	private String getSqlText(Connection connection, String subMenuId) {

		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			String baseSql = "select Q.SQL_TEXT\n" + "from sa_submenusql q, sa_submenu s\n"
					+ "where q.SUBMENU_NO = s.SUBMENU_NO\n" + "and s.SUBMENU_ID = '" + subMenuId + "'";
			PreparedStatement preparedStatement = connection.prepareStatement(baseSql);
			ResultSet rs = preparedStatement.executeQuery();// close

			while (rs.next()) {
				sql.append(rs.getString(1));
			}

			return sql.toString();
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getLines(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					"SELECT LINE_NO INNER_VALUE, LINE_NO, LINE_NAME DISPALY_TEXT, UNIT_GROUP FROM HR_LINE ORDER BY LINE_NAME");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getLinesByCompany(Connection connection, String companyNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("	SELECT NVL(LINE_ALIAS,LINE_NAME) LINE_NAME,LINE_NO");
			sql.append("	FROM HR_LINE");
			sql.append("	WHERE COMPANY_NO = ?");
			sql.append("	AND BU_TYPE_NO IN (1009000011,1009000012) ");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setString(1, companyNo);
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getUnitGroups(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("SELECT DISTINCT UNIT_GROUP FROM HR_LINE ORDER BY UNIT_GROUP");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getUsers(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT USER_NO, INT_EMP_NAME EMP_NAME, INT_JOBTITLE JOBTITLE,");
			sql.append(" INT_BU_NAME BU_NAME, EMP_NAME_ID");
			sql.append(" FROM SA_EMP_INTERNAL_V");
			sql.append(" WHERE ACTIVE_STAT = 1");
			sql.append(" ORDER BY INT_EMP_NAME");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getCompaniesByUserID(Connection connection, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		String sql = "SELECT COMPANY_NO, COMPANY_NAME FROM SA_GRANTCOMPANY_V WHERE USER_NO = " + userNo;
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			ResultSet rs = preparedStatement.executeQuery();
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getUserId(Connection connection, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		String sql = "SELECT INT_EMP_ID FROM SA_EMP_INTERNAL WHERE INT_EMP_NO=" + userNo;
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getBanks(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append(" select a.BANK_NAME, a.BANKDTL_NO");
			sql.append(" from ac_bankdtl_v a");
			sql.append(" where LC_ADVISING = 1");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getAllContractNo(Connection connection, String buyerNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append(" select DOCUMENT_ID,CONTRACT_NO");
			sql.append(" from sl_salescontract S");
			sql.append(" where GR_FLAG =1");
			sql.append(" AND NVL(S.CUSTOMER_NO,0)=nvl('" + buyerNo + "',NVL(S.CUSTOMER_NO,0))");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getAccountHolders(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append(
					" SELECT distinct AC.user_name,AC.USER_NO SS_CREATOR,AC.INT_EMP_NAME USER_FULL_NAME,AC.JOBTITLE  ENTRY_BY_JOBTITLE");
			sql.append(" FROM  GR_BUYER_V b, SA_EMP_INTERNAL_V ac");
			sql.append(" WHERE ac.EMP_NO=b.ACC_HOLDER_NO");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getPaymentTerms(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append(" SELECT REFERENCE_NAME PAYMENT_TERM_NAME ,REFERENCE_CODE PAYMENTTERM_NO");
			sql.append(" FROM GR_REFERENCE");
			sql.append(" WHERE REFERENCE_KEY = 'PAYMODE_NO'");
			sql.append(" ORDER BY 1");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getHrLines(Connection connection, String companyNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append(" SELECT LINE_NAME||'('||FLOOR_NO||')' LINE,LINE_NO");
			sql.append(" FROM HR_LINE L");
			sql.append(" WHERE L.COMPANY_NO = ?");
			sql.append(" AND L.BU_TYPE_NO IN (1009000011,1009000012)");
			sql.append(" ORDER BY LINE_SL,LINE_NAME");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setString(1, companyNo);
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getCuttingBuNo(Connection connection) {
		long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT DISTINCT BU_NO");
			sql.append("  FROM hr_bu");
			sql.append(" WHERE PRODUCTION_ACTIVITY_NO = 1087000001 AND ROWNUM=1");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getSewingBuNo(Connection connection) {
		long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT DISTINCT BU_NO");
			sql.append(" FROM hr_bu");
			sql.append(" WHERE PRODUCTION_ACTIVITY_NO = 1087000002 AND ROWNUM=1");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getFinishingBuNo(Connection connection) {
		long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT BU_NO");
			sql.append("   FROM HR_BU");
			sql.append("  WHERE PRODUCTION_ACTIVITY_NO = 1087000003 AND ROWNUM=1");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject removeProduction(Connection connection, String prodNo) {
		Long startTime = AppUtils.getCurrentTime();
		String sql = "DELETE FROM GR_PROD WHERE PROD_NO = ?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, prodNo);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject checkUserAccess(Connection connection, String userNo, String menuId) {
		Long startTime = AppUtils.getCurrentTime();
		String sql = "SELECT F_MENU_ACCESS(?, ?) USER_ACCESS FROM DUAL";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, menuId);
			preparedStatement.setString(2, userNo);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject TestQuery(Connection connection) {
		Long startTime = AppUtils.getCurrentTime();
		String sql = "SELECT order_sl, DTL_NAME, TO_CHAR (LOOKUPDTL_NO) LOOKUPDTL_NO\n" + "  FROM SA_LOOKUPDTL\n"
				+ " WHERE LOOKUP_NO = 1007 order by order_sl";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}
}
