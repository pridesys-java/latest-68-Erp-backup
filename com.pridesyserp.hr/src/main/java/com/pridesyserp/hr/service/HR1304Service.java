/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dao.HR1304Dao;
import com.pridesyserp.hr.dto.HR1304Dto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrTransferRepo;
import lombok.RequiredArgsConstructor;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HR1304Service {
	private final HR1304Dao hr1304Dao;
	private final HrEmpRepo hrEmpRepo;
	private final HrTransferRepo hrTransferRepo;

	@Transactional
	public List<HR1304Dto> createLoanLimitCal(List<HR1304Dto> data) {

		try {
			data.forEach(e -> {
				Map result = hr1304Dao.createLoanLimitCal(e);
				e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
				e.P_OUT_CODE = result.get("P_OUT_MSG").toString();
			});
		} catch (Exception e) {

		}

		return data;

	}

	public Map<String, Object> savePromotion(List<HrTransfer> dataList) {

		return hr1304Dao.savePromotion(dataList);
	}

	public Map<String, Object> getValidEmpFromExcel(List<Map<String, Object>> jsonData) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, Object> empMap = new HashMap<>();
		Map<String, Object> empNotFoundIdMap = new HashMap<>();
		List<Map<String, Object>> empNotfoundIdList = new ArrayList<>();
		List<HrTransfer> empList = new ArrayList<>();

		for (Map<String, Object> data : jsonData) {
			Object empId = data.get("Emp ID");
			if (empId == null || empId.toString().isEmpty()) {
				continue;
			}

			HrEmp empFromDB = null;

			// Fetch Employee Details in a Separate Transaction
			try {
				empFromDB = fetchEmployeeById(empId.toString());
			} catch (Exception e) {
				empNotFoundIdMap.put("EMP_ID", empId.toString());
				empNotFoundIdMap.put("message", "Promotion excel upload error found: " + e.getMessage());
				empNotfoundIdList.add(empNotFoundIdMap);
				continue;
			}

			// Process the Employee Data
			if (empFromDB != null && empFromDB.EMP_NO != null) {
				try {
					HrTransfer entity = createHrTransferEntity(data, empFromDB, formatter);
					empList.add(entity);
				} catch (Exception e) {
					empNotFoundIdMap.put("EMP_ID", empId.toString());
					empNotFoundIdMap.put("message", "Promotion excel upload error found: " + e.getMessage());
					empNotfoundIdList.add(empNotFoundIdMap);
					continue;
				}
			} else {
				empNotFoundIdMap.put("EMP_ID", empId.toString());
				empNotFoundIdMap.put("message", "Employee ID not exists.");
				empNotfoundIdList.add(empNotFoundIdMap);
			}
		}

		empMap.put("EmpNotfoundIds", empNotfoundIdList);
		empMap.put("Data", empList);

		return empMap;
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public HrEmp fetchEmployeeById(String empId) {
		return hrEmpRepo.getEmpByEmpId(empId);
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public HrTransfer createHrTransferEntity(Map<String, Object> data, HrEmp empFromDB, SimpleDateFormat formatter)
			throws Exception {
		HrTransfer entity = new HrTransfer();

		entity.EMP_ID = String.valueOf(data.get("Emp ID"));
		entity.EMP_NO = empFromDB.EMP_NO;

		// Parse Transfer Date
		Object transferDate = data.get("Transfer Date");
		if (transferDate != null) {
			if (transferDate instanceof Date) {
				entity.TRANSFER_DATE = (Date) transferDate;
			} else if (transferDate instanceof String) {
				try {
					java.util.Date parsedDate = (java.util.Date) formatter.parse((String) transferDate);
					Date sqlDate = new Date(parsedDate.getTime());
					entity.TRANSFER_DATE = sqlDate;
				} catch (ParseException e) {
					System.err.println("Error parsing PROMOTION_DATE/TRANSFER_DATE: " + transferDate);
				}
			}
		}
		entity.NEW_JOBTITLE = getValueOrNull(data.get("Jobtitle"));
		entity.NEW_JOB_TYPE = getValueOrNull(data.get("Job Type"));
		entity.NEW_HR_TYPE = getValueOrNull(data.get("HR Type"));

		// Parse Increment On
		String incOn = getValueOrNull(data.get("Inc On"));
		entity.ACTUAL_INCR_ON = (incOn != null && !incOn.isEmpty()) ? String.valueOf(incOn.charAt(0)) : null;

		// Parse Increment Amount
		Object incAmt = data.get("Inc Amt");
		entity.INCR_AMT = (incAmt != null && !incAmt.toString().isEmpty()) ? Double.parseDouble(incAmt.toString())
				: null;

		entity.NEW_COMPANY_NO = empFromDB.COMPANY_NO;
		entity.COMPANY_NO = empFromDB.COMPANY_NO;
		entity.TRANSFER_TYPE = "Promotion";

		// Fetch job title and scale information
		entity.OLD_JOBTITLE_NO = empFromDB.JOBTITLE_NO;
		entity.OLD_JOBTITLE = hrTransferRepo.getJobtitleByJobtitleNo(entity.OLD_JOBTITLE_NO);
		Long jobtitleNo = hrTransferRepo.getJobtitleNoByJobtitle(entity.NEW_JOBTITLE);
		entity.NEWJOBTITLE = (jobtitleNo != null && jobtitleNo != 0) ? jobtitleNo : entity.OLD_JOBTITLE_NO;

		Long scaleNo = hrTransferRepo.getScaleNoByJobtitleNO(entity.NEWJOBTITLE);
		entity.NEW_SCALE_NO = (scaleNo != null && scaleNo != 0) ? scaleNo : empFromDB.SCALE_NO;

		// Fetch job type information
		entity.OLD_JOBTYPE_NO = empFromDB.JOB_TYPE;
		entity.NEW_JOBTYPE_NO = hrTransferRepo.getLookupdtlNoByDtlName(entity.NEW_JOB_TYPE);
		if (entity.NEW_JOBTYPE_NO == null || entity.NEW_JOBTYPE_NO == 0) {
			entity.NEW_JOBTYPE_NO = entity.OLD_JOBTYPE_NO;
		}

		entity.NEW_HR_TYPE_NO = hrTransferRepo.getLookupdtlNoByDtlName(entity.NEW_HR_TYPE);
		if (entity.NEW_HR_TYPE_NO == null || entity.NEW_HR_TYPE_NO == 0) {
			entity.NEW_HR_TYPE_NO = empFromDB.HR_TYPE;
		}
		entity.OLD_JOB_TYPE = hrTransferRepo.getJobTypeByJobTypeNO(entity.OLD_JOBTYPE_NO);

		return entity;
	}

	private String getValueOrNull(Object value) {
		return (value != null && !value.toString().trim().isEmpty()) ? value.toString() : null;
	}

	public AppResponse calcMassPromotion(List<HrTransfer> data) throws Exception {
		AppResponse result = hr1304Dao.calcMassPromotion(data);
		return result;
	}
}
