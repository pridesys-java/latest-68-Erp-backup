/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1156Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import lombok.RequiredArgsConstructor;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
@RequiredArgsConstructor
public class HR1156DaoOrcl implements HR1156Dao {

	private final NamedParameterJdbcTemplate db;

	private final SpRepo spRepo;

	private final AuthService auth;

	@Override
	public Map processGetCurrectionData(HrAttendance data) {
		Map<String, Object> param = new LinkedHashMap();

		param.put("P_ST_DATE", data.START_DATE);
		param.put("P_END_DATE", data.END_DATE);
		param.put("P_JOIN_ST_DATE", data.JOIN_ST_DATE);
		param.put("P_JOIN_END_DATE", data.JOIN_END_DATE);
		param.put("P_EMP_NO", data.EMP_NO);
		param.put("P_MULTI_EMP", data.MULTI_EMP);
		param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
		param.put("P_JOBLOC_NO", data.JOBLOC_NO);
		param.put("P_LINE_NO", data.LINE_NO);
		param.put("P_FLOOR_NO", data.FLOOR_NO);
		param.put("P_BU_NO_ALL", data.BU_NO_ALL);
		param.put("P_BU_CHK_ALL", data.CHK_BU_ALL);
		param.put("P_SHIFT_NO", data.SHIFT_NO);
		param.put("P_JOB_TYPE", data.JOB_TYPE);
		param.put("P_HR_TYPE", data.HR_TYPE);
		param.put("P_MULTI_SHIFT", data.MULTI_SHIFT);
		param.put("P_MULTI_LOC", data.MULTI_LOC);

		param.put("P_STATUS", data.STATUS);
		param.put("P_COMPANY_NO", data.COMPANY_NO);

		Map result = spRepo.callProcedure(null, "PG_HR1156_CURRECTION_DATA", param);
		return result;

	}

	@Override
	public Map processDelete(String attndNoList, String reason) {
		Map<String, Object> param = new HashMap();
		param.put("P_ATND_NO_LIST", attndNoList);
		param.put("P_REASON_FOR_ABSENT", reason);
		Map result = spRepo.callProcedure(null, "PS_HR1156_ATTENDANCE_DELETE", param);
		return result;

	}

	@Override
	@Transactional
	public HrAttendance processGeAdjustTime(HrAttendance data) {

		Map<String, Object> param = new HashMap();
		param.put("P_ADJUSTED_HR", data.ADJUSTED_HR);
		param.put("P_IN_TIME", data.IN_TIME_ST);
		param.put("P_OUT_TIME", data.OUT_TIME_ST);
		param.put("P_SHIFT_IN_TIME", data.SHIFT_IN_TIME_ST);

		param.put("P_SHIFT_OUT_TIME", data.SHIFT_OUT_TIME_ST);
		param.put("P_ADJUSTED_WITH", data.ADJUSTED_WITH);
		param.put("P_ADJUSTED_TYPE", data.ADJUSTED_TYPE);
		param.put("P_CHK_SELECT", data.CHK_SELECT);
		Map result = spRepo.callProcedure(null, "PG_HR1156_TIME_ADJUST", param);

		data.ADJUST_IN_TIME = ParserUtils.getString(result, "P_ADJUST_IN_TIME");
		data.ADJUST_OUT_TIME = ParserUtils.getString(result, "P_ADJUST_OUT_TIME");

//        String ADJUSTED_WITH1=  '"'+ data.ADJUSTED_WITH+ '"';
//        
//        String ADJUSTED_WITH_INTIME= "O";
//         String ADJUSTED_WITH_OUT_TIME= "O";
//        
//        if (data.ADJUSTED_WITH == "I") {
//
//            data.ADJUST_IN_TIME = ParserUtils.getString(result, "P_ADJUST_IN_TIME");
//             data.ADJUST_OUT_TIME=data.OUT_TIME_ST;
//
//        } else if ( data.ADJUSTED_WITH == ADJUSTED_WITH_OUT_TIME) {
//
//            data.ADJUST_OUT_TIME = ParserUtils.getString(result, "P_ADJUST_OUT_TIME");
//            data.ADJUST_IN_TIME=data.IN_TIME_ST;
//
//        }

		return data;

	}

	@Override
	public Map processCurrectionData(HrAttendance data) {

		Map<String, Object> param = new HashMap();
		param.put("P_EMP_NO", data.EMP_NO);
		param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
		param.put("P_BU_NO", data.BU_NO);
		param.put("P_SHIFT_NO", data.SHIFT_NO);
		param.put("P_LINE_NO", data.LINE_NO);
		param.put("P_FLOOR_NO", data.FLOOR_NO);
		param.put("P_JOBTYPE_NO", data.JOBTYPE_NO);
		param.put("P_HR_TYPE", data.HR_TYPE);
		param.put("P_JOIN_ST_DATE", data.JOIN_ST_DATE);
		param.put("P_JOIN_END_DATE", data.JOIN_END_DATE);
		param.put("P_ST_DATE", data.START_DT);
		param.put("P_END_DATE", data.END_DATE);

		param.put("P_ADJUSTED_HR", data.ADJUSTED_HR);
		param.put("P_ADJUSTED_WITH", data.ADJUSTED_WITH);
		param.put("P_ADJUSTED_TYPE", data.ADJUSTED_TYPE);
		param.put("P_ABSENT_ENTRY", data.ABSENT_ENTRY);
		param.put("P_JOBLOC_NO", data.JOBLOC_NO);
		param.put("P_GRANTSEARCHPRIV", null);
		Map result = spRepo.callProcedure(null, "PS_HR1156_ATTN_CORRECTION", param);
		return result;

	}

	@Override
	public Map processCurrectionEmp(HrAttendance data) {
		Map<String, Object> param = new HashMap();
		param.put("P_EMP_NO", data.EMP_NO);
		param.put("P_SCH_DATE", data.SCH_DATE);
		param.put("P_SELECT", data.CHK_SELECT);
		param.put("P_SESSION_NO", data.P_SESSION_NO);
		Map result = spRepo.callProcedure(null, "PS_HR1156_CORRECTION_EMP", param);
		return result;
	}

	@Override
	public Map processAbsentCurrection(Long adjustedHr, String adjustedWith, String adjustedType, Long sessionNo,
			Date schdDate) {
		Map<String, Object> param = new HashMap();
		param.put("P_SCHD_DATE", schdDate);
		param.put("P_ADJUSTED_HR", adjustedHr);
		param.put("P_ADJUSTED_WITH", adjustedWith);
		param.put("P_ADJUSTED_TYPE", adjustedType);
		param.put("P_SESSION_NO", sessionNo);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());
		Map result = spRepo.callProcedure(null, "PS_HR1156_ABSENT_CORRECTION", param);
		return result;
	}

	@Override
	public List<Map<String, Object>> checkAttendanceLock(List<HrAttendance> masterList) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			mapper.setDateFormat(dateFormat);
			String jsonString = mapper.writeValueAsString(masterList);

			Map<String, Object> param = new HashMap<>();
			param.put("P_JSON_DATA", jsonString);

			List<Map<String, Object>> result = spRepo.callFunctionForList("FG_HR1156_ATTNLOCK_CHK", param);

			return result;

		} catch (Exception e) {
			throw new RuntimeException("Error converting master list to JSON", e);
		}
	}

	@Override
	public Map<String, Object> checkValidation(List<HrAttendance> masterList) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			mapper.setDateFormat(dateFormat);
			String jsonString = mapper.writeValueAsString(masterList);

			Map<String, Object> param = new HashMap<>();
			param.put("P_JSON_DATA", jsonString);
			param.put("P_OUT_CODE", null);
			param.put("P_OUT_MSG", null);
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());

			Map<String, Object> result = spRepo.callProcedure("PG_HR1156_VALIDATION", param);

			if ("000".equals(result.get("P_OUT_CODE"))) {
				throw new RuntimeException("Validation failed: " + result.get("P_OUT_MSG"));
			}

			return result;

		} catch (Exception e) {
			throw new RuntimeException("Error executing validation procedure", e);
		}
	}

}
