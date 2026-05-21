/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.bi.constants.Keys;
import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.dao.Bi1001Dao;
import com.pridesyserp.bi.dao.ReportDAO;
import com.pridesyserp.bi.dto.SessionInfo;
import com.pridesyserp.bi.jpa.entity.BiReportTemplate;
import com.pridesyserp.bi.jpa.repo.BiReportTemplateRepo;
import com.pridesyserp.bi.report.DynamicReport;
import com.pridesyserp.bi.utils.DateParser;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 27 October 2025
 */

@Service
@RequiredArgsConstructor
public class BI1001Service {

	private static final Logger logger = LoggerFactory.getLogger(BI1001Service.class);

	private final ModelService modelService;
	private final CommonService commonService;
	private final BiReportTemplateRepo masterRepo;
	private final HttpServletRequest servletRequest;
	private final JdbcTemplate jdbcTemplate;
	private final Bi1001Dao dao;
	private Property property;

	@Transactional
	public Map<String, Object> saveBiReportTemplate(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, BiReportTemplate.class);
		ObjectMapper objectMapper = new ObjectMapper();
		BiReportTemplate master = objectMapper.convertValue(masterData, BiReportTemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(BiReportTemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), BiReportTemplate.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public String saveBiDynamicReportParams(Map<String, Object> request) {
		List<Map<String, Object>> dataArray = (ArrayList) request.get("FORM_DATA");
		List<Map<String, Object>> dataList = new ArrayList<>();

		List<String> columns = new ArrayList<>();
		columns.add("USER_GRANTOBJ_DETAIL_NO");
		columns.add("USER_GRANTOBJ_NO");
		columns.add("C_NAME");
		columns.add("C_TITLE");
		columns.add("C_TYPE");
		columns.add("C_DEFAULT");
		columns.add("SQL_TXT");
		columns.add("SS_OG_NO");
		columns.add("COMPANY_NO");
		columns.add("SS_CREATOR");
		columns.add("SS_MODIFIER");
		columns.add("SS_CREATED_ON");
		columns.add("SS_MODIFIED_ON");
		columns.add("SL_ORDER");

		try {

			for (int i = 0; i < dataArray.size(); i++) {

				Map<String, Object> map = dataArray.get(i);
				map.put("SS_OG_NO", SessionInfo.getSessionCompanyNo(servletRequest));
				map.put("COMPANY_NO", SessionInfo.getSessionCompanyNo(servletRequest));
				map.put("SS_CREATOR", SessionInfo.getSessionUserNo(servletRequest));
				map.put("SS_MODIFIER", SessionInfo.getSessionUserNo(servletRequest));

				map.put("SS_CREATED_ON", DateParser.getCurrentDate("DD-MMM-YYYY"));
				map.put("SS_MODIFIED_ON", DateParser.getCurrentDate("DD-MMM-YYYY"));

				map.put("G_USER_NO", SessionInfo.getSessionUserNo(servletRequest));
				map.put("G_COMPANY_NO", SessionInfo.getSessionCompanyNo(servletRequest));

				dataList.add(map);

			}

		} catch (Exception ex) {
			System.err.println("SAVE DATA LIST: " + ex.getMessage());
		}

		String result = saveDynamicReportParams("BI_USER_GRANTOBJ_DETAIL", "USER_GRANTOBJ_DETAIL_NO",
				"USER_GRANTOBJ_NO", columns, dataList);

		return result;
	}

	public String saveDynamicReportParams(String tableName, String PK_COL, String REF_COL, List<String> columns,
			List<Map<String, Object>> dataList) {
		int result = 0;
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

			result = jdbcTemplate.update(sql.toString());

		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new IllegalArgumentException("SQL Exception " + e.getMessage());
		}

		try {
			for (Map<String, Object> map : dataList) {
				sql = new StringBuilder();
				idx = 0;

				long pkVal = Long.parseLong(map.get(PK_COL).toString());

				if (map.get(PK_COL) != null && Long.parseLong(map.get(PK_COL).toString()) > 0) {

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

				result = jdbcTemplate.update(sql.toString());
			}

		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new IllegalArgumentException("SQL Exception " + e.getMessage());
		}

		if (result > 0) {
			return "Save Success";
		} else {
			return "Save Failed";
		}
	}

	public JSONObject getUserWiseSourcesInfo(String userNo) {
		try {
			JSONArray rows = ReportDAO.getInstance().getUserWiseSourcesInfo(userNo);
			JSONObject result = new JSONObject();
			try {
				result.put(Keys.DATA, rows);
				result.put(Keys.META_DATA, "NULL_VALUE");
			} catch (JSONException ex) {
				throw new IllegalArgumentException("JSON_EXCEPTION", ex);
			}
			return result;
		} catch (Exception ex) {
			throw new IllegalArgumentException("EXCEPTION", ex);
		}
	}

	public JSONObject getReportTemplateByUser(String userNo) {
		JSONArray rows = ReportDAO.getInstance().getReportTemplateByUser(userNo);
		JSONObject result = new JSONObject();
		result.put(Keys.DATA, rows);
		result.put(Keys.META_DATA, dao.getMenuPath("BI_1001"));
		return result;
	}

	public JSONObject getReportTemplateForEdit(String userNo, String reportTemplateNo) {
		JSONObject rows = ReportDAO.getInstance().getReportTemplateForEdit(userNo, reportTemplateNo);
		JSONObject result = new JSONObject();
		result.put(Keys.DATA, rows);
		result.put(Keys.META_DATA, "NULL_VALUE");
		return result;
	}

	public JSONObject getReportResult(String userNo, String reportTemplateNo) {
		JSONObject result = ReportDAO.getInstance().getReport(reportTemplateNo, userNo);
		return result;
	}

	public JSONObject getTemplateViewsInfo(String userNo, String reportTemplateNo) {
		JSONObject rows = ReportDAO.getInstance().getTemplateViewsInfo(userNo, reportTemplateNo);
		JSONObject result = new JSONObject();
		result.put(Keys.DATA, rows);
		result.put(Keys.META_DATA, "NULL_VALUE");
		return result;
	}

	public JSONObject getSysContextLov(Long detailId) {
		JSONArray rows = ReportDAO.getInstance().getSysContextLov(detailId);
		JSONObject result = new JSONObject();
		result.put(Keys.DATA, rows);
		result.put(Keys.META_DATA, "NULL_VALUE");
		return null;
	}

	public String addUserFilter(String userNo, String templateNo, String companyNo, String whereClause) {
		String successMessage = null;
		JSONObject rows = ReportDAO.getInstance().getUserFilter(userNo, templateNo, companyNo);

		if (rows.length() > 0) {
			String userWhereNo = rows.get("USER_WHERE_NO").toString();
			ReportDAO.getInstance().updateUserFilter(userNo, userWhereNo, whereClause);
			successMessage = "REPORT USER FILTER UPDATE SUCCESSFULLY";
		} else {
			ReportDAO.getInstance().addUserFilter(userNo, companyNo, templateNo, whereClause);
			successMessage = "REPORT USER FILTER ADDED SUCCESSFULLY";
		}

		return successMessage;
	}

	public JSONObject getUserFilter(String userNo, String templateNo, String companyNo) {
		JSONObject rows = ReportDAO.getInstance().getUserFilter(userNo, templateNo, companyNo);
		JSONObject result = new JSONObject();
		result.put(Keys.DATA, rows);
		result.put(Keys.META_DATA, "NULL_VALUE");
		return result;
	}

	public String getRawData(String userNo, String companyNo, String reportNo, String whereClause,
			String pageOriantation, String pageType, String reportType) {
		reportType = reportType.toUpperCase();
		JasperReportBuilder report;
		try {
			property = new Property.PropertyBuilder(userNo, companyNo, reportNo).setWhereClause(whereClause).build();
			report = new DynamicReport.DynamicReportBuilder(property).setPageOriantation(pageOriantation)
					.setPageType(pageType).build().getReport();
		} catch (Exception ex) {
			throw new IllegalArgumentException(ex.getMessage());
		}

		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		byte[] byteArray = null;
		try {
			switch (reportType) {
			case "STRING":
				report.toHtml(bos);
				byteArray = bos.toByteArray();
				return new String(byteArray);
			}
		} catch (Exception ex) {
			throw new IllegalArgumentException(ex.getMessage());
		}
		return byteArray.toString();
	}

}
