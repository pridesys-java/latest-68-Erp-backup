/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1160Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import lombok.RequiredArgsConstructor;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author LENOVO
 */

@Service
@RequiredArgsConstructor
public class HR1160Service {

	private final AuthService auth;

	private final HrAttendanceRepo masterRepo;

	private final ModelService modelService;

	private final HR1160Dao dao;

	private final HrEmpRepo hrEmpRepo;

	private final HrAttendanceRepo hrAttendanceRepo;

	@Transactional
	public List<HrAttendance> saveAttendance(List<HrAttendance> masterList) {

		for (HrAttendance master : masterList) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			if (master.SQL_STATE == master.SQL_STATE_UPDATE) {
				master = modelService.save(masterRepo, master);
			} else if (master.SQL_STATE == master.SQL_STATE_DELETE) {
				masterRepo.deleteById(master.pickNo());
			}

		}

		return masterList;
	}

	@Transactional
	public Map processGetAttendance(HrAttendance data) {

		Map result = dao.processGetAttendence(data);

		return result;
	}

	public Map<String, Object> approveEmpAttendanceByExcelUpload(List<Map<String, Object>> jsonData) throws Exception {
		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<HrAttendance> empList = new ArrayList<HrAttendance>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Emp Id");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());

			if (empFromDB != null && empFromDB.EMP_NO != null) {

				HrAttendance entity = new HrAttendance();

				entity.EMP_NO = empFromDB.EMP_NO;
				entity.EMP_NAME_ID = empFromDB.EMP_NAME_ID;
				Object attnDate = data.get("Attn Date");

				if (attnDate != null) {
					if (attnDate instanceof Date) {
						entity.ATTN_DATE = ((Date) attnDate);
					} else if (attnDate instanceof String) {
						try {
							SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy", Locale.ENGLISH);
							java.util.Date parsedDate = formatter.parse((String) attnDate);
							Date sqlDate = new Date(parsedDate.getTime());
							entity.ATTN_DATE = sqlDate;
						} catch (ParseException e) {
							System.err.println("Error parsing Attn Date: " + attnDate);
						}
					}
				}

				HrAttendance attendanceFromDB = hrAttendanceRepo.getAttendanceByEmpNoAndAttnDate(entity.EMP_NO,
						entity.ATTN_DATE);

				if (attendanceFromDB != null) {

					String earlyExitReasonKey = "Early Exit Reason".trim().replaceAll("\\s+", " ");
					String lateEntryReasonKey = "Late Entry Reason".trim().replaceAll("\\s+", " ");
					String gatePassReasonKey = "Gate Pass Reason".trim().replaceAll("\\s+", " ");

					Object earlyExitReason = null;
					Object lateEntryReason = null;
					Object gatePassReason = null;

					for (String key : data.keySet()) {
						String normalizedKey = key.trim().replaceAll("\\s+", " ");
						if (normalizedKey.equalsIgnoreCase(earlyExitReasonKey)) {
							earlyExitReason = data.get(key);
						} else if (normalizedKey.equalsIgnoreCase(lateEntryReasonKey)) {
							lateEntryReason = data.get(key);
						} else if (normalizedKey.equalsIgnoreCase(gatePassReasonKey)) {
							gatePassReason = data.get(key);
						}
					}

					/* When earlyExitReason is present */
					String earlyExitReasonValue = (earlyExitReason == null || earlyExitReason.equals("")
							|| earlyExitReason == "") ? null : earlyExitReason.toString();

					if (earlyExitReasonValue != null) {
						attendanceFromDB.EARLYEXIT_REASON = earlyExitReasonValue.toString();
						attendanceFromDB.EARLYEXIT_APPROVED = 1L;
						attendanceFromDB.APPROVED_BY_EARLY = auth.getUserNo();
					}

					/* When lateEntryReason is present */
					String lateEntryReasonValue = (lateEntryReason == null || lateEntryReason.equals("")
							|| lateEntryReason == "") ? null : lateEntryReason.toString();

					if (lateEntryReasonValue != null) {
						attendanceFromDB.LATEENTRY_REASON = lateEntryReasonValue;
						attendanceFromDB.LATEENTRY_APPROVED = 1L;
						attendanceFromDB.APPROVED_BY = auth.getUserNo();
					}

					/* When gatePassReason is present */
					String gatePassReasonValue = (gatePassReason == null || gatePassReason.equals("")
							|| gatePassReason == "") ? null : gatePassReason.toString();

					if (gatePassReasonValue != null) {
						attendanceFromDB.GATEPASS_REASON = gatePassReasonValue;
						attendanceFromDB.GATEPASS_APPROVED = 1D;
						attendanceFromDB.APPROVED_BY_GATEPASS = auth.getUserNo();
					}

					/* Update Attendance */
					entity = modelService.save(hrAttendanceRepo, attendanceFromDB);

					empList.add(entity);

				} else {
					empNotfoundIdList.add(empId.toString());
				}

			} else {
				empNotfoundIdList.add(empId.toString());
			}
		}

		if (empNotfoundIdList.size() > 0) {
			String failedIds = String.join(",", empNotfoundIdList);
			empMap.put("EmpNotfoundIds", failedIds);
		} else {
			empMap.put("EmpNotfoundIds", "");
		}

		empMap.put("Data", empList);

		return empMap;

	}


}
