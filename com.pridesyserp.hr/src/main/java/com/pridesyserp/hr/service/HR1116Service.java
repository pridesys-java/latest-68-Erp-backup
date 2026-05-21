package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.json.JSONArray;
import org.json.JSONObject;
import javax.transaction.Transactional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pridesyserp.hr.dao.HR1116Dao;
import com.pridesyserp.hr.jpa.entity.HrEditorTemplate;
import com.pridesyserp.hr.jpa.repo.HrEditorTemplateRepo;
import com.pridesyserp.hr.report.utils.AppUtils;
import com.pridesyserp.hr.report.utils.SourceHashMap;
import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 20 October 2025
 */

@Service
@RequiredArgsConstructor
public class HR1116Service {

	private final ModelService modelService;
	private final HrEditorTemplateRepo masterRepo;
	private final HR1116Dao dao;
	private final JdbcTemplate jdbcTemplate;

	@Transactional
	public HrEditorTemplate saveTemplate(HrEditorTemplate master) {
		if (master.SQL_STATE == Model.SQL_STATE_INSERT || master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return master;

	}

	public List<Map<String, Object>> getCompanyInfo() {
		List<Map<String, Object>> companyInfo = dao.getCompanyInfo();
		return companyInfo;
	}

	public Map<String, Object> getTemplateProps(Long templateNo) {
		Map<String, Object> companyInfo = dao.getTemplateProps(templateNo);
		return companyInfo;
	}

	public Map<String, Object> getUserId(Long userNo) {
		Map<String, Object> userId = dao.getUserId(userNo);
		return userId;
	}

	public Map<String, Object> getSourcInfo(String sourceNo) {
		Map<String, Object> sourcInfo = dao.getSourcInfo(sourceNo);
		return sourcInfo;
	}

//	public JSONArray getTemplateParams(String sourceName, Long empNo) {
//		Map<String, Object> templateParams = dao.getTemplateParams(sourceName, empNo);
//
//		JSONArray jsonArray = new JSONArray();
//		if (templateParams != null && !templateParams.isEmpty()) {
//			JSONObject jsonObject = new JSONObject(templateParams);
//			jsonArray.put(jsonObject);
//		}
//		return jsonArray;
//	}

	public List<Map<String, Object>> getTemplateParams(String companyNo, String sourceName, String empNo,
			String businessUnitNo, String gradeNo, String shiftNo, String employeeTypeNo, String hrTypeNo,
			String jobTypeNo, String lineNo, String jobTitleNo, String jobLocationNo, String joinStartDate,
			String joinEndDate, String trnStartDate, String trnEndDate, String durationOperator, String durationYear,
			String durationMonth, String durationDay, String durationDate) throws Exception {

		StringBuilder sql = new StringBuilder();

		try {
			sql.append("SELECT * FROM ");
			sql.append(sourceName);
			sql.append(" WHERE COMPANY_NO=" + companyNo);

			if (!businessUnitNo.equals("")) {
				sql.append(" AND BU_NO=" + businessUnitNo);
			}

			if (!gradeNo.equals("")) {
				sql.append(" AND GRADE_NO=" + gradeNo);
			}

			if (!shiftNo.equals("")) {
				sql.append(" AND SHIFT_NO=" + shiftNo);
			}

			if (!employeeTypeNo.equals("")) {
				sql.append(" AND EMP_TYPE_NO=" + employeeTypeNo);
			}

			if (!hrTypeNo.equals("")) {
				sql.append(" AND HR_TYPE_NO=" + hrTypeNo);
			}

			if (!jobTypeNo.equals("")) {
				sql.append(" AND JOB_TYPE_NO=" + jobTypeNo);
			}

			if (!lineNo.equals("")) {
				sql.append(" AND LINE_NO=" + lineNo);
			}

			if (!jobTitleNo.equals("")) {
				sql.append(" AND JOBTITLE_NO=" + jobTitleNo);
			}

			if (!jobLocationNo.equals("")) {
				sql.append(" AND JOBLOC_NO=" + jobLocationNo);
			}

			if (!empNo.equals("")) {
				sql.append(" AND EMP_NO=" + empNo + "");
			}

			if (!joinStartDate.equals("")) {
				sql.append(" AND JOIN_DATE BETWEEN NVL('" + joinStartDate + "',JOIN_DATE) AND NVL('" + joinEndDate
						+ "',JOIN_DATE)");
			}

			if (!trnStartDate.equals("")) {
				sql.append(" AND TRN_DATE BETWEEN NVL('" + trnStartDate + "',TRN_DATE) AND NVL('" + trnEndDate
						+ "',TRN_DATE)");
			}

			if (!durationDate.equals("") && !durationOperator.equals("")
					&& (!durationYear.equals("") || !durationMonth.equals("") || !durationDay.equals(""))) {
				sql.append(" AND nvl(trunc(nvl('" + durationDate + "',sysdate)-JOIN_DATE),0) " + durationOperator
						+ " ((nvl('" + durationYear + "',0)*365)+(nvl('" + durationMonth + "',0)*30)+nvl('"
						+ durationDay + "',0))");
			}

			List<Map<String, Object>> templateParams = jdbcTemplate.queryForList(sql.toString());

			return templateParams;

		} catch (Exception e) {
			throw new Exception("SQL Exception ", e);
		}
	}

	List<Map<String, Object>> getEmpData(String sourceName, Map<String, Object> param) {
		return dao.getEmpData(sourceName, param);
	}

	public HashMap<String, String> hrEditorSourceInfoType(String sourceNo, Long userNo) {
		Object result = dao.hrEditorSourceInfoType(sourceNo, userNo);
		String sourceInfoType = null;

		try {
			if (result instanceof Clob) {
				Clob clob = (Clob) result;
				sourceInfoType = clob.getSubString(1, (int) clob.length());
			} else if (result instanceof String) {
				sourceInfoType = (String) result;
			} else if (result != null) {
				sourceInfoType = result.toString();
			}
		} catch (SQLException e) {
			throw new RuntimeException("Failed to convert CLOB to String", e);
		}

		HashMap<String, String> map = new HashMap<>();

		if (sourceInfoType != null && !sourceInfoType.trim().isEmpty()) {
			// Example: EMP_NO##NUMBER##22,TRN_DATE##DATE##7,...
			String[] entries = sourceInfoType.split(",");
			for (String entry : entries) {
				String[] parts = entry.split("##");
				if (parts.length >= 2) {
					String columnName = parts[0].trim();
					String dataType = parts[1].trim();
					map.put(columnName, dataType);
				}
			}
		}

		return map;
	}

}
