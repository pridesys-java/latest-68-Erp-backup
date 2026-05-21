/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.dao;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.pridesyserp.bi.constants.Keys;
import com.pridesyserp.bi.utils.AppUtils;

import java.sql.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author khirul
 */
public class ReportDAO {

	private static ReportDAO instance = new ReportDAO();
	private static final String ACTIVE_REPORT_TEMPLATE = "1";
	private static final String INACTIVE_REPORT_TEMPLATE = "0";
	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	protected ReportDAO() {
	}

	public static ReportDAO getInstance() {
		return instance;
	}

	public JSONArray getUserWiseSourcesInfo(String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" SELECT USER_GRANTOBJ_NO SOURCE_ID, VIEW_NAME SOURCE_NAME, SOURCE_TYPE");
			sql.append(" FROM BI_USER_GRANTOBJ");
			sql.append(" WHERE SS_IS_DELETED = 0 ");
			sql.append("     AND SS_CREATOR = " + userNo + " ");
			sql.append("     OR SHARE_TYPE = 'E'");
			sql.append("     OR (SHARE_TYPE = 'S' AND SELECTED_USERS LIKE '%##" + userNo + "##%') ");

			Map result = jdbcTemplate.queryForMap(sql.toString());
			JSONArray row = new JSONArray(result);
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public String getSourceDetails(Connection connection, String templateNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" select (case");
			sql.append(" when LOWER(g.SOURCE_TYPE)='q' then g.sql_txt");
			sql.append(" else to_clob(g.VIEW_NAME)");
			sql.append(" end) source_name");
			sql.append(" from BI_REPORT_TEMPLATE t,");
			sql.append(" BI_USER_GRANTOBJ g");
			sql.append(" where t.USER_GRANTOBJ_NO = g.USER_GRANTOBJ_NO");
			sql.append(" and t.REPORT_TEMPLATE_NO =" + templateNo);

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			String result = "";

			while (rs.next()) {
				result = rs.getString(1);
			}

			rs.close();
			return result;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getSourceInfo(Connection connection, String sourceId, String sessionNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" select F_BI_SQL_METADATA(");
			sql.append(sourceId + ", " + sessionNo);
			sql.append(" ) columns_info from dual");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void addReportTemplate(Connection connection, String userNo, String templateName, String templateSql,
			String shareFlag, String shareType, String shareToUser, String reportProperty, String sourceName,
			String companyNo, String sourceId) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" INSERT INTO BI_REPORT_TEMPLATE (");
			sql.append(" REPORT_TEMPLATE_NO, USER_NO, TEMPLATE_NAME, ");
			sql.append(" TEMPLATE_SQL, SHARE_FLAG, SHARE_TYPE, ");
			sql.append(
					" SHARE_TO_USER, REPORT_PROPERTY,SOURCE_NAME,SS_CREATOR,SS_CREATED_ON,SS_OG_NO,COMPANY_NO, USER_GRANTOBJ_NO ) ");
			sql.append(
					" VALUES ( S_BI_REPORT_TEMPLATE.nextval, ? , ? , ? , ? , ? , ? ,? , ? , ? , to_char(SYSDATE,'DD-MON-YY HH24:MI:SS'), ? , ? , ?)");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setString(1, userNo);
			preparedStatement.setString(2, templateName);
			preparedStatement.setString(3, templateSql);
			preparedStatement.setString(4, shareFlag);
			preparedStatement.setString(5, shareType);
			preparedStatement.setString(6, shareToUser);
			preparedStatement.setString(7, reportProperty);
			preparedStatement.setString(8, sourceName);
			preparedStatement.setString(9, userNo);
			preparedStatement.setString(10, companyNo);
			preparedStatement.setString(11, companyNo);
			preparedStatement.setString(12, sourceId);
			preparedStatement.execute();
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void updateReportTemplate(Connection connection, String templateName, String templateSql, String shareFlag,
			String shareType, String shareToUser, String reportProperty, String reportTemplateNo, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" UPDATE BI_REPORT_TEMPLATE");
			sql.append(" SET ");
			sql.append(" TEMPLATE_NAME = ?,");
			sql.append(" TEMPLATE_SQL = ?,");
			sql.append(" SHARE_FLAG = ?,");
			sql.append(" SHARE_TYPE = ?,");
			sql.append(" SHARE_TO_USER = ? ,");
			sql.append(" REPORT_PROPERTY = ?,");
			sql.append(" SS_MODIFIER = ?,");
			sql.append(" SS_MODIFIED_ON =  to_char(SYSDATE,'DD-MON-YY HH24:MI:SS')");
			sql.append(" WHERE REPORT_TEMPLATE_NO = ?");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setString(1, templateName);
			preparedStatement.setString(2, templateSql);
			preparedStatement.setString(3, shareFlag);
			preparedStatement.setString(4, shareType);
			preparedStatement.setString(5, shareToUser);
			preparedStatement.setString(6, reportProperty);
			preparedStatement.setString(7, userNo);
			preparedStatement.setString(8, reportTemplateNo);
			preparedStatement.execute();
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getReportTemplateByUser(String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" SELECT   ");
			sql.append(" T.REPORT_TEMPLATE_NO, T.USER_NO, T.TEMPLATE_NAME, decode(T.USER_NO," + userNo
					+ ",'yes','no') IS_OWENER ,  ");
			sql.append(" T.SHARE_FLAG, T.SHARE_TYPE, T.USER_GRANTOBJ_NO SOURCE_NO,   ");
			sql.append(
					" T.SHARE_TO_USER, T.ACTIVE_STAT, T.SOURCE_NAME ,T.SS_CREATED_ON , T.SS_MODIFIED_ON, NVL(T.SS_MODIFIED_ON, T.SS_CREATED_ON) LAST_MODIFIED , H.EMP_NAME_ID CREATED_BY  ");
			sql.append(" FROM BI_REPORT_TEMPLATE T left join HR_EMP_V H  ON T.SS_CREATOR = H.USER_NO  ");
			sql.append(" WHERE T.ACTIVE_STAT=1  ");
			sql.append(" AND ( ( T.SHARE_TYPE = 1 AND T.USER_NO= " + userNo + ")  ");
			sql.append(" OR ( T.SHARE_TYPE = 3 AND T.SHARE_TO_USER like '%##" + userNo + "##%')  ");
			sql.append(" OR T.SHARE_TYPE = 2 )  ");

			Map result = jdbcTemplate.queryForMap(sql.toString());
			JSONArray row = new JSONArray(result);
			return row;

		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getReportTemplate(Connection connection, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" SELECT ");
			sql.append(" REPORT_TEMPLATE_NO , TEMPLATE_NAME, decode(USER_NO," + userNo + ",'yes','no') IS_OWENER ,");
			sql.append(" SHARE_FLAG, SHARE_TYPE, REPORT_PROPERTY, USER_GRANTOBJ_NO SOURCE_ID ");
			sql.append(" FROM BI_REPORT_TEMPLATE");
			sql.append(" WHERE ACTIVE_STAT=" + ACTIVE_REPORT_TEMPLATE);
			sql.append(" AND ( ( SHARE_TYPE = 1 AND USER_NO='" + userNo + "' )");
			sql.append(" OR ( SHARE_TYPE = 3 AND SHARE_TO_USER like '%##" + userNo + "##%')");
			sql.append(" OR SHARE_TYPE = 2 )");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray row = AppUtils.toJsonArray(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getReportTemplate(Connection connection, String userNo, String templateNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" SELECT ");
			sql.append(" REPORT_TEMPLATE_NO, USER_NO, TEMPLATE_NAME, ");
			sql.append(" SHARE_FLAG,TEMPLATE_SQL ,SHARE_TYPE, ");
			sql.append(" SHARE_TO_USER, REPORT_PROPERTY, ACTIVE_STAT, USER_GRANTOBJ_NO SOURCE_ID");
			sql.append(" FROM BI_REPORT_TEMPLATE");
			sql.append(" WHERE ACTIVE_STAT=" + ACTIVE_REPORT_TEMPLATE);
			sql.append(" AND (USER_NO='" + userNo + "'");
			sql.append(" OR SHARE_TYPE = 2");
			sql.append(" OR SHARE_TO_USER like '%##" + userNo + "##%')");
			sql.append(" AND REPORT_TEMPLATE_NO='" + templateNo + "'");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getReportTemplateForEdit(String userNo, String templateNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" SELECT ");
			sql.append(" REPORT_TEMPLATE_NO, USER_NO, TEMPLATE_NAME, ");
			sql.append(" SHARE_FLAG,TEMPLATE_SQL ,SHARE_TYPE, ");
			sql.append(" SHARE_TO_USER, REPORT_PROPERTY, ACTIVE_STAT, USER_GRANTOBJ_NO SOURCE_ID");
			sql.append(" FROM BI_REPORT_TEMPLATE");
			sql.append(" WHERE ACTIVE_STAT=" + ACTIVE_REPORT_TEMPLATE);
			sql.append(" AND USER_NO='" + userNo + "'");
			sql.append(" AND REPORT_TEMPLATE_NO='" + templateNo + "'");

			Map result = jdbcTemplate.queryForMap(sql.toString());
			JSONObject row = new JSONObject(result);
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void deactivateReportTemplate(Connection connection, String reportTemplateNo, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			sql.append(" UPDATE BI_REPORT_TEMPLATE");
			sql.append(" SET ");
			sql.append(" ACTIVE_STAT=?,");
			sql.append(" SS_MODIFIER =?,");
			sql.append(" SS_MODIFIED_ON =  to_char(SYSDATE,'DD-MON-YY HH24:MI:SS')");
			sql.append(" WHERE REPORT_TEMPLATE_NO =?");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setString(1, INACTIVE_REPORT_TEMPLATE);
			preparedStatement.setString(2, userNo);
			preparedStatement.setString(3, reportTemplateNo);
			preparedStatement.executeQuery();

		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getReport(String reportTemplateNo, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		String queryString = null;
		String reportProperty = null;
		JSONObject finalResult = new JSONObject();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT  TEMPLATE_NAME, ");
			sql.append(" TEMPLATE_SQL,REPORT_PROPERTY ");
			sql.append(" FROM BI_REPORT_TEMPLATE ");
			sql.append(" WHERE REPORT_TEMPLATE_NO = " + reportTemplateNo);
			sql.append(" AND USER_NO = " + userNo + " AND ACTIVE_STAT = " + ACTIVE_REPORT_TEMPLATE);

			Map data = jdbcTemplate.queryForMap(sql.toString());

			try {
				finalResult.put(Keys.DATA, data);
				finalResult.put(Keys.REPORT_TEMPLATE_NO, reportTemplateNo);
				finalResult.put(Keys.REPORT_PROPERTY, data.get("REPORT_PROPERTY"));
			} catch (JSONException e) {
				throw new IllegalArgumentException("Exception ", e);
			}
			return finalResult;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getTemplateViewsInfo(String userNo, String templateNo) {
		Long startTime = AppUtils.getCurrentTime();
		String REPORT_PROPERTY = "";
		StringBuilder sql = new StringBuilder();
		StringBuilder queryString = new StringBuilder();
		try {
			sql.append(" SELECT ");
			sql.append(" REPORT_PROPERTY ");
			sql.append(" FROM BI_REPORT_TEMPLATE ");
			sql.append(" WHERE REPORT_TEMPLATE_NO =  '" + templateNo + "'");
			sql.append(" AND USER_NO='" + userNo + "'");

			Map result = jdbcTemplate.queryForMap(sql.toString());
			JSONObject row = new JSONObject(result.get("REPORT_PROPERTY"));

			String viewName = row.getString("sourceName");

			queryString.append(" SELECT mt.table_name,");
			queryString.append(
					" wm_concat ( mt.column_name || '##' || NVL (mt.data_type, 'VARCHAR2') || '##' || NVL (mt.data_length, -1)");
			queryString.append(" ) column_info");
			queryString.append(" FROM user_tab_columns mt JOIN BI_USER_GRANTOBJ ut");
			queryString.append(" ON mt.table_name = ut.view_name");
			queryString.append(" WHERE ut.user_no = '" + userNo + "'");
			queryString.append(" AND UPPER(ut.view_name) = UPPER('" + viewName + "')");
			queryString.append(" GROUP BY mt.table_name");
			queryString.append(" ORDER BY mt.table_name ASC");

			Map queryStringResult = jdbcTemplate.queryForMap(queryString.toString());
			JSONObject data = new JSONObject(queryStringResult);
			return data;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getTemplateViewDetailInfo(long reportTemplateNo, long userNo) {
		Long startTime = AppUtils.getCurrentTime();
		JSONArray finalResult = new JSONArray();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					"select rt.REPORT_TEMPLATE_NO, od.USER_GRANTOBJ_DETAIL_NO, od.USER_GRANTOBJ_NO, od.C_NAME, od.C_TITLE, od.C_TYPE, od.C_DEFAULT, dbms_lob.substr(od.SQL_TXT) SQL_TXT, od.SL_ORDER ");
			sql.append("from BI_USER_GRANTOBJ_DETAIL od ");
			sql.append("inner join BI_REPORT_TEMPLATE rt on od.USER_GRANTOBJ_NO=rt.USER_GRANTOBJ_NO ");
			sql.append("where rt.REPORT_TEMPLATE_NO='" + reportTemplateNo + "' ");
			sql.append(" AND ( ( rt.SHARE_TYPE = 1 AND rt.USER_NO='" + userNo + "' )");
			sql.append(" OR ( rt.SHARE_TYPE = 3 AND rt.SHARE_TO_USER like '%##" + userNo + "##%')");
			sql.append(" OR rt.SHARE_TYPE = 2 )");
			sql.append("ORDER BY od.SL_ORDER ASC ");

			System.err.println(sql.toString());

			Map result = jdbcTemplate.queryForMap(sql.toString());
			JSONArray row = new JSONArray(result);
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getSysContextLov(long detailNo) {
		Long startTime = AppUtils.getCurrentTime();
		JSONArray finalResult = new JSONArray();
		StringBuilder sql = new StringBuilder();

		try {
			// append SQL query here
			sql.append("select od.USER_GRANTOBJ_DETAIL_NO, dbms_lob.substr(od.SQL_TXT) SQL_TXT ");
			sql.append("from BI_USER_GRANTOBJ_DETAIL od ");
			sql.append("where od.USER_GRANTOBJ_DETAIL_NO=" + detailNo);

			System.err.println(sql.toString());

			Map result = jdbcTemplate.queryForMap(sql.toString());

			JSONObject obj = new JSONObject(result);

			String qry = obj.get("SQL_TXT").toString();
			Map finalResultMap = jdbcTemplate.queryForMap(qry.toString());
			finalResult = new JSONArray(finalResultMap);

			return finalResult;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getCompanyInfo(Connection connection, String companyNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(
					" SELECT COMPANY_NAME,COMPANY_ADDR1,COMPANY_ADDR2, NVL(COMPANY_LOGO_LINUX, COMPANY_LOGO) COMPANY_LOGO, ");
			sql.append(" COMPANY_LOGO_LINUX,REP_FOOTER1,REP_FOOTER2,COMPANY_LOGO_WEBURL,");
			sql.append(
					" REP_FOOTER_DEV, NLS_REP_FOOTER1, NLS_REP_FOOTER2 FROM SA_COMPANY WHERE COMPANY_NO=" + companyNo);

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject object = AppUtils.toJsonObject(rs);
			rs.close();
			return object;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void saveDynamicReportParams(Connection connection, String tableName, String PK_COL, String REF_COL,
			List<String> columns, List<Map<String, Object>> dataList) {

		StringBuilder sql = new StringBuilder();

		StringBuilder columnStr = new StringBuilder();
		int idx = 0;
		for (String key : columns) {
			if (idx > 0)
				columnStr.append(",");
			columnStr.append(key);
			idx++;
		}

		try {

			String REF_VAL = dataList.get(0).get(REF_COL).toString();
			sql.append(" DELETE FROM " + tableName.toUpperCase() + " WHERE " + REF_COL + "='" + REF_VAL + "'");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.execute();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}

		try {
			for (Map<String, Object> map : dataList) {
				sql = new StringBuilder();
				idx = 0;

				long pkVal = Long.parseLong(map.get(PK_COL).toString());

				if (AppUtils.toLong(map.get(PK_COL)) > 0) {

					StringBuilder values = new StringBuilder();
					for (String key : columns) {
						if (!PK_COL.equalsIgnoreCase(key)) {

							try {
								if (idx > 0)
									values.append(",");
								values.append(key + "='" + map.get(key).toString() + "'");
								idx++;
							} catch (Exception e) {
								values.append(key + "=''");
							}

						}
					}
					sql.append(" UPDATE " + tableName.toUpperCase() + " SET " + values.toString() + " WHERE " + PK_COL
							+ "=" + pkVal);

				} else {

					StringBuilder values = new StringBuilder();
					for (String key : columns) {
						if (!PK_COL.equalsIgnoreCase(key)) {
							if (idx > 0)
								values.append(",");
							try {
								values.append("'" + map.get(key).toString() + "'");
							} catch (Exception e) {
								values.append("NULL");
							}
							idx++;
						}
					}
					sql.append(" INSERT INTO " + tableName.toUpperCase() + " ( " + columnStr + " ) VALUES ( S_"
							+ tableName.toUpperCase() + ".nextval, " + values + ")");

				}

				PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
				preparedStatement.execute();
			}

		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getReportDynamicParameters(Connection connection, long sourceId) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(
					" SELECT USER_GRANTOBJ_DETAIL_NO, USER_GRANTOBJ_NO, C_NAME, C_TITLE, C_TYPE, C_DEFAULT, dbms_lob.substr(SQL_TXT) SQL_TXT, SS_OG_NO, COMPANY_NO, SS_CREATOR, SS_MODIFIER, SS_CREATED_ON, SS_MODIFIED_ON,SL_ORDER ");
			sql.append(" FROM BI_USER_GRANTOBJ_DETAIL ");
			sql.append(" WHERE USER_GRANTOBJ_NO = ?");
			sql.append(" ORDER BY SL_ORDER ASC");

			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setLong(1, sourceId);
			ResultSet rs = preparedStatement.executeQuery();// close
			JSONArray rows = AppUtils.toJsonArray(rs);
			rs.close();
			return rows;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void addUserFilter(String userNo, String companyNo, String templateNo, String whereClause) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {

			sql.append(" INSERT INTO BI_USER_WHERE (");
			sql.append(" USER_WHERE_NO, REPORT_TEMPLATE_NO, USER_NO, ");
			sql.append(" WHERE_PROPERTY, SS_CREATOR, SS_CREATED_ON, ");
			sql.append(" SS_OG_NO, ");
			sql.append(" COMPANY_NO )");
			sql.append(" VALUES ( S_BI_USER_WHERE.nextval, ");
			sql.append(templateNo + " ,");
			sql.append(userNo + " ,");
			sql.append(" '" + whereClause + "',");
			sql.append("'" + userNo + "',");
			sql.append(" sysdate,");
			sql.append(companyNo + " ,");
			sql.append(companyNo);
			sql.append(" )");

			jdbcTemplate.update(sql.toString());
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public void updateUserFilter(String userNo, String userWhereNo, String whereClause) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {

			sql.append(" UPDATE ");
			sql.append(" BI_USER_WHERE");
			sql.append(" SET WHERE_PROPERTY='" + whereClause + "',");
			sql.append(" SS_MODIFIER='" + userNo + "',");
			sql.append(" SS_MODIFIED_ON=sysdate");
			sql.append(" WHERE USER_WHERE_NO=" + userWhereNo);

			System.out.println("SQL: " + sql.toString());

			jdbcTemplate.update(sql.toString());
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getUserFilter(String userNo, String templateNo, String companyNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append(" SELECT user_where_no, WHERE_PROPERTY");
			sql.append(" FROM bi_user_where");
			sql.append(" WHERE");
			sql.append(" report_template_no =  " + templateNo);
			sql.append(" AND user_no = " + userNo);
			sql.append(" and company_no = " + companyNo);

			System.out.println("SQL: " + sql.toString());

			Map result = jdbcTemplate.queryForMap(sql.toString());
			JSONObject row = new JSONObject(result);
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getSourcInfoPrivilege(String userNo) {
		long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		sql.append("SELECT ");
		sql.append("  USER_GRANTOBJ_NO AS SOURCE_NO, USER_NO, ");
		sql.append("  VIEW_NAME AS SOURCE_NAME, SELECTED_USERS, SHARE_TYPE, SQL_TXT, SOURCE_TYPE, ");
		sql.append("  SS_CREATOR, SS_CREATED_ON, COMPANY_NO ");
		sql.append("FROM BI_USER_GRANTOBJ ");
		sql.append("WHERE SS_CREATOR = :userNo AND SS_IS_DELETED = 0");

		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("userNo", userNo);

		try {
			List<Map<String, Object>> resultList = namedParameterJdbcTemplate.queryForList(sql.toString(), paramMap);

			JSONArray jsonArray = new JSONArray();
			for (Map<String, Object> row : resultList) {
				jsonArray.put(new JSONObject(row));
			}

			return jsonArray;
		} catch (Exception e) {
			throw new IllegalArgumentException("Error fetching source info privilege", e);
		}
	}

	public JSONObject getSourcInfoPrivilegeAdd(Connection connection, String sourceName, String sourceType,
			String sqlTxt, String shareType, String selectedUsers, String userNo, String companyNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("	INSERT INTO BI_USER_GRANTOBJ (  USER_GRANTOBJ_NO , VIEW_NAME , SOURCE_TYPE ,");
			sql.append(
					"	SQL_TXT , SHARE_TYPE , SELECTED_USERS , SS_CREATOR , COMPANY_NO , SS_OG_NO , SS_CREATED_ON ) VALUES (S_BI_USER_GRANTOBJ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE)");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
			preparedStatement.setString(1, sourceName);
			preparedStatement.setString(2, sourceType);
			preparedStatement.setString(3, sqlTxt);
			preparedStatement.setString(4, shareType);
			preparedStatement.setString(5, selectedUsers);
			preparedStatement.setString(6, userNo);
			preparedStatement.setString(7, companyNo);
			preparedStatement.setString(8, companyNo);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONObject getSourcInfoPrivilegeUpdate(Connection connection, String sourceNo, String sourceName,
			String sourceType, String sqlTxt, String shareType, String selectedUsers, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("  UPDATE BI_USER_GRANTOBJ");
			sql.append("  SET    VIEW_NAME    = ?,");
			sql.append("         SOURCE_TYPE    = ?,");
			sql.append("         SQL_TXT        = ?,");
			sql.append("         SHARE_TYPE     = ?,");
			sql.append("         SELECTED_USERS = ?,");
			sql.append("         SS_MODIFIER    = ?,");
			sql.append("         SS_MODIFIED_ON = SYSDATE");
			sql.append("  WHERE USER_GRANTOBJ_NO = ?");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());

			preparedStatement.setString(1, sourceName);
			preparedStatement.setString(2, sourceType);
			preparedStatement.setString(3, sqlTxt);
			preparedStatement.setString(4, shareType);
			preparedStatement.setString(5, selectedUsers);
			preparedStatement.setString(6, userNo);
			preparedStatement.setString(7, sourceNo);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

	public JSONArray getTemplateListBySource(String sourceId) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();
		try {
			// append SQL query here
			sql.append("	SELECT ");
			sql.append("	B.USER_NO, B.TEMPLATE_NAME, ");
			sql.append("	   B.SOURCE_NAME, B.SS_CREATOR, B.SS_CREATED_ON, ");
			sql.append("	   B.SS_MODIFIER, B.SS_MODIFIED_ON, H.EMP_NAME_ID, H.JOBTITLE, H.BU_NAME");
			sql.append("	FROM BI_REPORT_TEMPLATE B");
			sql.append("	LEFT OUTER JOIN HR_EMP_V H");
			sql.append("	ON H.USER_NO = B.USER_NO ");
			sql.append("	WHERE B.ACTIVE_STAT = 1 AND B.USER_GRANTOBJ_NO= :sourceId");

			Map<String, Object> paramMap = new HashMap<>();
			paramMap.put("sourceId", sourceId);

			List<Map<String, Object>> resultList = namedParameterJdbcTemplate.queryForList(sql.toString(), paramMap);

			JSONArray jsonArray = new JSONArray();
			for (Map<String, Object> row : resultList) {
				jsonArray.put(new JSONObject(row));
			}

			return jsonArray;
		} catch (Exception e) {
			throw new IllegalArgumentException(e.getMessage());
		}
	}

	public JSONObject removeSourceById(String sourceNo, String userNo) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append("  UPDATE BI_USER_GRANTOBJ");
			sql.append("  SET    SS_IS_DELETED    = 1,");
			sql.append("         SS_MODIFIER    = :userNo,");
			sql.append("         SS_MODIFIED_ON = SYSDATE");
			sql.append("  WHERE USER_GRANTOBJ_NO = :sourceNo");

			Map<String, Object> paramMap = new HashMap<>();
			paramMap.put("userNo", userNo);
			paramMap.put("sourceNo", sourceNo);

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
			throw new IllegalArgumentException("Error fetching source info privilege", e);
		}
	}

	public boolean setSysContext(Connection connection, Map<String, Object> sysContext) {

		try {
			for (String mKey : sysContext.keySet()) {
				StringBuilder sql = new StringBuilder();

				sql.append("{ call K_VPD_CONTEXT.SET_CONTEXT(?,?) } ");

				CallableStatement cstmt = connection.prepareCall(sql.toString());
				cstmt.setString(1, mKey);
				cstmt.setObject(2, sysContext.get(mKey));
				cstmt.execute();

				cstmt.close();
			}
			System.err.println("SYS_CONTEXT SUCCESS");
			return true;
		} catch (Exception ex) {
			System.err.println("SYS_CONTEXT ERR: " + ex.getMessage());
		}

		return false;
	}

	public JSONObject getSysContextValue(Connection connection, String contextKey) {
		Long startTime = AppUtils.getCurrentTime();
		StringBuilder sql = new StringBuilder();

		try {
			sql.append(" SELECT SYS_CONTEXT ('COMPANY_CONTEXT', ?) FROM DUAL");
			PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());

			preparedStatement.setString(1, contextKey);
			ResultSet rs = preparedStatement.executeQuery();
			JSONObject row = AppUtils.toJsonObject(rs);
			rs.close();
			return row;
		} catch (Exception e) {
			throw new IllegalArgumentException("Exception ", e);
		}
	}

}
