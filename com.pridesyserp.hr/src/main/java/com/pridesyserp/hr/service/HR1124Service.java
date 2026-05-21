/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1124Dao;
import com.pridesyserp.hr.jpa.entity.HrAppInfo;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrManualEmppayroll;
import com.pridesyserp.hr.jpa.repo.HrAppInfoRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrManualEmppayrollRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Md. Meher Dewan on 05-Jan-2025
 */

@Service
@RequiredArgsConstructor
public class HR1124Service {

	private final HrAppInfoRepo masterRepo;
	private final ModelService modelService;
	private final HrEmpRepo hrEmpRepo;
	private final HrManualEmppayrollRepo manualEmppayrollRepo;
	private final HR1124Dao hr1124Dao;

	@Transactional
	public List<HrAppInfo> saveMobileAllowance(List<HrAppInfo> masterList) {

		return modelService.saveDtlsWithId(masterRepo, masterList);
	}

	@Transactional
	public Map<String, Object> getPayrollDataFromExcel(List<Map<String, Object>> jsonData) throws Exception {

		if (jsonData == null || jsonData.size() == 0 || jsonData.isEmpty()) {
			return null;
		} else {
			deleteManualEmpPayroll();
		}

		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<HrManualEmppayroll> empList = new ArrayList<HrManualEmppayroll>();
		List<String> InsertionProblemList = new ArrayList<String>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Employee ID");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());

			if (empFromDB != null && empFromDB.EMP_NO != null) {
				HrManualEmppayroll entity = new HrManualEmppayroll();

				entity.EMP_NO = empFromDB.EMP_NO;
				entity.EMP_ID = empId.toString();
				Object gross = data.get("Gross");
				Object cash = data.get("Cash");
				Object cheque = data.get("Cheque");

				entity.GROSS = (gross == null) || gross.equals("") || gross == "" ? null
						: Double.parseDouble(gross.toString());

				entity.CASH = (cash == null) || cash.equals("") || cash == "" ? null : Long.parseLong(cash.toString());

				entity.CHEQUE = (cheque == null) || cheque.equals("") || cheque == "" ? null
						: Long.parseLong(cheque.toString());

				try {
					manualEmppayrollRepo.save(entity);
					empList.add(entity);
				} catch (Exception e) {
					InsertionProblemList.add(empId.toString());
				}

			} else {
				empNotfoundIdList.add(empId.toString());
			}

		}

		empMap.put("EmpNotfoundIds", empNotfoundIdList);
		empMap.put("InsertionProblemList", InsertionProblemList);
		empMap.put("SuccessEmpData", empList);

		return empMap;

	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void deleteManualEmpPayroll() {
		try {
			manualEmppayrollRepo.deleteHrManualEmpPayroll();
			System.out.println("Delete operation completed successfully.");
		} catch (UncategorizedSQLException e) {
			throw new IllegalArgumentException(e.getMessage());
		} catch (Exception e) {
			throw new IllegalArgumentException(e.getMessage());
		}
	}

	public Map applyJobTitlePayroll() {
		Map result = hr1124Dao.applyJobTitlePayroll();

		return result;
	}

}
