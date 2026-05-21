/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1305Dao;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.entity.HrLoanadvSalExcp;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvSalExcpRepo;
import com.pridesyserp.hr.jpa.repo.HrSaLookupdtlRepo;
import com.pridesyserp.hr.jpa.repo.HrTransferRepo;

import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class HR1175Service {
	private final HrLoanadvSalExcpRepo masterRepo;
	private final ModelService modelService;
	private final HrEmpRepo hrEmpRepo;
	private final HrTransferRepo hrTransferRepo;

	@Transactional
	public List<Map<String, Object>> saveLoanadvSalExcp(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, HrLoanadvSalExcp.class);
		return response;
	}

	@Transactional
	public Map<String, Object> getEmpDataByExcelInfo(List<Map<String, Object>> jsonData) throws Exception {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<HrEmp> empList = new ArrayList<HrEmp>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Emp ID");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());

			if (empFromDB != null && empFromDB.EMP_NO != null) {
				Object salaryStartDate = data.get("Salary Start Date");
				Object amount = data.get("Amount");

				if (salaryStartDate != null) {
					if (salaryStartDate instanceof Date) {
						empFromDB.SALARY_START_DATE = ((Date) salaryStartDate);
					} else if (salaryStartDate instanceof String) {
						try {
							java.util.Date parsedDate = (java.util.Date) formatter.parse((String) salaryStartDate);
							Date sqlDate = new Date(parsedDate.getTime());
							empFromDB.SALARY_START_DATE = sqlDate;
						} catch (ParseException e) {
							System.err.println("Error parsing Salary Start Date: " + salaryStartDate);
						}
					}
				}

				empFromDB.AMOUNT = amount == null || amount.equals("") || amount == "" ? null
						: Double.parseDouble(amount.toString());
				empFromDB.JOBTITLE = hrTransferRepo.getJobtitleByJobtitleNo(empFromDB.JOBTITLE_NO);
				empFromDB.BU_NAME = hrEmpRepo.getBuNameByEmpNo(empFromDB.BU_NO);
				empFromDB.EMP_NAME = hrEmpRepo.getEmpNameByEmpNo(empFromDB.EMP_NO);

				empList.add(empFromDB);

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
