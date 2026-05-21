/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1303Dao;
import com.pridesyserp.hr.jpa.entity.HrAppInfo;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.repo.HrAppInfoRepo;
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
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on 09-Oct-22
 */
@Service
@RequiredArgsConstructor
public class HR1303Service {

	private final AuthService auth;

	private final HrAppInfoRepo masterRepo;

	private final ModelService modelService;

	private final HrEmpRepo hrEmpRepo;

	private final HrTransferRepo hrTransferRepo;

	private final HR1303Dao hr1303Dao;

	@Transactional
	public List<HrAppInfo> saveMobileAllowance(List<HrAppInfo> masterList) {

		return modelService.saveDtlsWithId(masterRepo, masterList);
	}

	@Transactional
	public AppResponse saveTransfer(List<HrTransfer> data) {

		return hr1303Dao.saveTransfer(data);
	}

	@Transactional
	public Map<String, Object> getTransferDataFromExcel(List<Map<String, Object>> jsonData) throws Exception {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, Object> empMap = new HashMap<String, Object>();
		Map<String, Object> empNotFoundIdMap = new HashMap<>();
		List<Map<String, Object>> empNotfoundIdList = new ArrayList<>();
		List<HrTransfer> empList = new ArrayList<HrTransfer>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Emp ID");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = null;

			try {
				empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());
			} catch (Exception e) {
				empNotFoundIdMap.put("EMP_ID", empId.toString());
				empNotFoundIdMap.put("message", "Transfer excel upload error found: " + e.getMessage());
				empNotfoundIdList.add(empNotFoundIdMap);
				continue;
			}

			if (empFromDB != null && empFromDB.EMP_NO != null) {

				try {

					HrTransfer entity = new HrTransfer();

					entity.EMP_ID = empId.toString();
					entity.EMP_NO = empFromDB.EMP_NO;
					Object transferDate = data.get("Transfer Date");
					Object newBu = data.get("BU");
					Object newJobType = data.get("Job Type");
					Object newLine = data.get("Line");
					Object noLine = data.get("No Line");

					if (transferDate != null) {
						if (transferDate instanceof Date) {
							entity.TRANSFER_DATE = ((Date) transferDate);
						} else if (transferDate instanceof String) {
							try {
								java.util.Date parsedDate = (java.util.Date) formatter.parse((String) transferDate);
								Date sqlDate = new Date(parsedDate.getTime());
								entity.TRANSFER_DATE = sqlDate;
							} catch (ParseException e) {
								System.err.println("Error parsing TRANSFER_DATE: " + transferDate);
							}
						}
					}

					entity.NEW_BU_NAME = (newBu == null) || newBu.equals("") || newBu == "" ? null : newBu.toString();
					Long newBuNo = hrTransferRepo.getBuNoByBuName(entity.NEW_BU_NAME);
					entity.NEW_BUNO = (newBuNo == null) || newBuNo.equals("") || newBuNo == 0 ? null : newBuNo;
					entity.NEW_JOB_TYPE = (newJobType == null) || newJobType.equals("") || newJobType == "" ? null
							: newJobType.toString();
					entity.NEW_JOBTYPE_NO = hrTransferRepo.getLookupdtlNoByDtlName(entity.NEW_JOB_TYPE);
					entity.NEW_LINE_NAME = (newLine == null) || newLine.equals("") || newLine == "" ? null
							: newLine.toString();
					Long lineNo = hrTransferRepo.getLineNoByLineName(entity.NEW_LINE_NAME);
					entity.NEW_LINE_NO = (lineNo == null) || lineNo.equals("") || lineNo == 0 ? null : lineNo;
					entity.CHK_NO_LINE = (noLine == null) || noLine.equals("") || noLine == "" ? null
							: Long.parseLong(noLine.toString());

					entity.OLD_BU_NO = empFromDB.BU_NO;
					entity.OLD_BU_NAME = hrTransferRepo.getBuNameByBuNo(entity.OLD_BU_NO);
					entity.OLD_JOBTYPE_NO = empFromDB.JOB_TYPE;
					entity.OLD_JOB_TYPE = hrTransferRepo.getJobTypeByJobTypeNO(entity.OLD_JOBTYPE_NO);
					entity.OLD_LINE_NO = empFromDB.LINE_NO;
					if (entity.OLD_LINE_NO != null) {
						entity.OLD_LINE_NAME = hrTransferRepo.getLineNameByLineNo(entity.OLD_LINE_NO);
					}
					entity.TRANSFER_TYPE = "Transfer";
					entity.NEW_COMPANY_NO = empFromDB.COMPANY_NO;
					entity.COMPANY_NO = empFromDB.COMPANY_NO;
					entity.REMARKS = "By Excel upload";

					empList.add(entity);

				} catch (Exception e) {
					empNotFoundIdMap.put("EMP_ID", empId.toString());
					empNotFoundIdMap.put("message", "Transfer excel upload error found: " + e.getMessage());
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

}
