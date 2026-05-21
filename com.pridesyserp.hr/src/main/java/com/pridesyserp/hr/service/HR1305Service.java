package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
//import com.pridesyserp.hr.jpa.entity.HrLoanLimitCal;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
//import com.pridesyserp.hr.jpa.repo.HrLoanLimitCalRepo;
import com.pridesyserp.hr.jpa.repo.HrSaLookupdtlRepo;
import com.pridesyserp.hr.jpa.repo.HrSpealldedRepo;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pridesyserp.hr.dao.HR1305Dao;
import java.text.ParseException;
import java.text.SimpleDateFormat;

@Service
@RequiredArgsConstructor
public class HR1305Service {

	private final HrEmpRepo hrEmpRepo;

	private final HrSaLookupdtlRepo saLookupdtlRepo;

	private final HR1305Dao hr1305Dao;

	@Transactional
	public AppResponse saveIncrement(List<HrIncrement> data) {

		return hr1305Dao.saveIncrement(data);
	}

	@Transactional
	public Map<String, Object> getValidEmpFromExcel(List<Map<String, Object>> jsonData) throws Exception {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<HrIncrement> empList = new ArrayList<HrIncrement>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Emp ID");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());

			if (empFromDB != null && empFromDB.EMP_NO != null) {

				HrIncrement entity = new HrIncrement();

				entity.EMP_NO = empFromDB.EMP_NO;
				entity.EMP_ID = empId.toString();
				Object incrementDate = data.get("Increment Date");
				Object incOn = data.get("Inc On");
				Object incPer = data.get("Inc Per");
				Object incAmt = data.get("Inc Amt");
				Object nextIncrementDate = data.get("Next Increment Date");
				Object incrementType = data.get("Increment Type");

				if (incrementDate != null) {
					if (incrementDate instanceof Date) {
						entity.INCREMENT_DATE = ((Date) incrementDate);
					} else if (incrementDate instanceof String) {
						try {
							java.util.Date parsedDate = (java.util.Date) formatter.parse((String) incrementDate);
							Date sqlDate = new Date(parsedDate.getTime());
							entity.INCREMENT_DATE = sqlDate;
						} catch (ParseException e) {
							System.err.println("Error parsing INCREMENT_DATE: " + incrementDate);
						}
					}
				}

				char incOnChar = incOn == null || incOn.equals("") || incOn == "" ? null : incOn.toString().charAt(0);
				entity.ACTUAL_INCR_ON = String.valueOf(incOnChar);
				
				entity.ACTUAL_INCR_PER = incPer == null || incPer.equals("") || incPer == "" ? null
						: Double.parseDouble(incPer.toString());
				entity.ACTUAL_INCR_AMT = incAmt == null || incAmt.equals("") || incAmt == "" ? null
						: Double.parseDouble(incAmt.toString());

				if (nextIncrementDate != null) {
					if (nextIncrementDate instanceof Date) {
						entity.NEXT_INCREMENT_DATE = ((Date) nextIncrementDate);
					} else if (nextIncrementDate instanceof String) {
						try {
							java.util.Date parsedDate = (java.util.Date) formatter.parse((String) nextIncrementDate);
							Date sqlDate = new Date(parsedDate.getTime());
							entity.NEXT_INCREMENT_DATE = sqlDate;
						} catch (ParseException e) {
							System.err.println("Error parsing INCREMENT_DATE: " + nextIncrementDate);
						}
					}
				}

				String incremntType = incrementType == null || incrementType.equals("") || incrementType == "" ? null
						: incrementType.toString();
				Long incType = saLookupdtlRepo.getLookupDtlNoByDtlName(incremntType);
				entity.INCREMENT_TYPE = incType != null ? incType : null;

				empList.add(entity);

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

	public AppResponse calcMassIncrement(List<HrIncrement> data) {
		AppResponse result = hr1305Dao.calcMassIncrement(data);
		return result;
	}

	public AppResponse incrementMassValCheck(List<Map<String, Object>> data) {
		AppResponse result = hr1305Dao.incrementMassValCheck(data);
		return result;
	}

}
