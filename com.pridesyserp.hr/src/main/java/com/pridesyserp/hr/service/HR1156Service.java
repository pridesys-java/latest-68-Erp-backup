/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1156Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;

import java.sql.Date;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1156Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrAttendanceRepo masterRepo;

	@Autowired
	ModelService modelService;
	@Autowired
	HR1156Dao dao;

	@Transactional
	public AppResponse saveAttendance(List<HrAttendance> dataList) {

		/* check lock before save */
		List<Map<String, Object>> lockedData = dao.checkAttendanceLock(dataList);

		if (lockedData.size() > 0) {
			Object EMP_ID = lockedData.get(0).get("EMP_ID");
			Object EMP_NAME = lockedData.get(0).get("EMP_NAME");
			Object ATTN_DATE = lockedData.get(0).get("ATTN_DATE");

			String message = "Attendance Lock found of " + EMP_ID.toString() + ":" + EMP_NAME.toString() + " for "
					+ ATTN_DATE.toString().split(" ")[0];

			return AppResponse.build(HttpStatus.NOT_ACCEPTABLE).body(message);

		} else {
			dataList = modelService.saveDtls(masterRepo, dataList);

			return AppResponse.build(HttpStatus.OK).body(dataList);
		}

	}

	@Transactional
	public Map processGetCurrectionData(HrAttendance data) {

		Map result = dao.processGetCurrectionData(data);

		return result;
	}

	@Transactional
	public AppResponse processDelete(@RequestBody List<HrAttendance> dataList) {
		Map result = new HashMap<>();

		/* check lock before save */
		List<Map<String, Object>> lockedData = dao.checkAttendanceLock(dataList);

		if (lockedData.size() > 0) {
			Object EMP_ID = lockedData.get(0).get("EMP_ID");
			Object EMP_NAME = lockedData.get(0).get("EMP_NAME");
			Object ATTN_DATE = lockedData.get(0).get("ATTN_DATE");

			String message = "Attendance Lock found of " + EMP_ID.toString() + ":" + EMP_NAME.toString() + " for "
					+ ATTN_DATE.toString().split(" ")[0];

			return AppResponse.build(HttpStatus.NOT_ACCEPTABLE).body(message);

		} else {
			for (HrAttendance data : dataList) {
				result = dao.processDelete(data.ATND_NO.toString(), data.REASON_FOR_ABSENT);
			}

		}

		return AppResponse.build(HttpStatus.OK).body(result);
	}

	public List<HrAttendance> processGeAdjustTime(List<HrAttendance> masterList) {

		for (HrAttendance master : masterList) {

			dao.processGeAdjustTime(master);
		}

		return masterList;
	}

	// Correction Entry
	@Transactional
	public Map processCurrectionData(HrAttendance data) {

		Map result = dao.processCurrectionData(data);

		return result;
	}

//    @Transactional
	public AppResponse processAbsentCurrection(List<HrAttendance> masterList) {

		/* check lock before save */
		List<Map<String, Object>> lockedData = dao.checkAttendanceLock(masterList);

		if (lockedData.size() > 0) {
			Object EMP_ID = lockedData.get(0).get("EMP_ID");
			Object EMP_NAME = lockedData.get(0).get("EMP_NAME");
			Object ATTN_DATE = lockedData.get(0).get("ATTN_DATE");

			String message = "Attendance Lock found of " + EMP_ID.toString() + ":" + EMP_NAME.toString() + " for "
					+ ATTN_DATE.toString().split(" ")[0];

			return AppResponse.build(HttpStatus.NOT_ACCEPTABLE).body(message);

		} else {

			Map<String, Object> result = dao.checkValidation(masterList);

			if ("001".equals(result.get("P_OUT_CODE"))) {

				Long adJustedHr = null;
				String adJustedWith = "";
				String adJustedType = "";
				Long sessionNo = 0L;
				Date schDate = null;
//				for (HrAttendance master : masterList) {
//					adJustedHr = master.ADJUSTED_HR;
//					adJustedWith = master.ADJUSTED_WITH;
//					adJustedType = master.ADJUSTED_TYPE;
//					sessionNo = master.P_SESSION_NO;
//					schDate = master.SCH_DATE;
//					dao.processCurrectionEmp(master);
//				}
//				for (HrAttendance master : masterList) {
//					dao.processAbsentCurrection(adJustedHr, adJustedWith, adJustedType, sessionNo, schDate);
//				}

				for (HrAttendance master : masterList) {
					adJustedHr = master.ADJUSTED_HR;
					adJustedWith = master.ADJUSTED_WITH;
					adJustedType = master.ADJUSTED_TYPE;

					if (master.ATTND_NO == null || master.ATTND_NO == 0) {
						modelService.bindAccessInfoWithNoWhenInsert(master);
					}

					master.SHIFT_NO = master.SCH_SHIFT_NO;
					master.SHIFT_IN_TIME = master.SCH_IN_TIME;

					master.SS_CREATOR = auth.getUserNo() != null || auth.getUserNo() != 0 ? auth.getUserNo()
							: auth.getEmpNo();
					master.SS_CREATED_ON = LocalDateTime.now()
							.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss")).toUpperCase();

					LocalDateTime inTime = master.IN_TIME.toLocalDateTime();
					if ("I".equals(adJustedType)) {
						inTime = inTime.plusMinutes(adJustedHr);
					} else if ("D".equals(adJustedType)) {
						inTime = inTime.minusMinutes(adJustedHr);
					}
					master.IN_TIME = Timestamp.valueOf(inTime);

					LocalDateTime outTime = master.OUT_TIME.toLocalDateTime();
					if ("I".equals(adJustedType)) {
						outTime = outTime.plusMinutes(adJustedHr);
					} else if ("D".equals(adJustedType)) {
						outTime = outTime.minusMinutes(adJustedHr);
					}
					master.OUT_TIME = Timestamp.valueOf(outTime);

					master.SHIFT_OUT_TIME = master.SCH_OUT_TIME;
					master = modelService.save(masterRepo, master);

				}

			} else {
				Object EMP_ID = lockedData.get(0).get("EMP_ID");
				Object EMP_NAME = lockedData.get(0).get("EMP_NAME");

				throw new IllegalArgumentException("Attendance Lock found of " + EMP_ID.toString() + ":"
						+ EMP_NAME.toString() + " for " + result.get("P_OUT_MSG"));
			}
		}
		return AppResponse.build(HttpStatus.OK).body(masterList);
	}

	private String extractUserMessage(String fullMessage) {
		if (fullMessage.contains("ORA-20900")) {
			int startIndex = fullMessage.indexOf("ORA-20900:");
			int endIndex = fullMessage.indexOf("\n", startIndex);
			if (startIndex != -1 && endIndex != -1) {
				return fullMessage.substring(startIndex + "ORA-20900:".length(), endIndex).trim();
			}
		}
		return "An error occurred while processing the increment data.";
	}
}
