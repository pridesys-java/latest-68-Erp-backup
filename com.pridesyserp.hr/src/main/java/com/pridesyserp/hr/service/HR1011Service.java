/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1011Dao;
import com.pridesyserp.hr.dto.HR1011EmpDto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrSpeallded;
import com.pridesyserp.hr.jpa.repo.HrSpealldedRepo;
import com.pridesyserp.hr.jpa.repo.HrSpealldeddtlRepo;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1011 Special Allowance And Dedication
 */
@Service
public class HR1011Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	HrSpealldedRepo masterRepo;

	@Autowired
	HrSpealldeddtlRepo dtlRepo;
	@Autowired
	SpRepo spRepo;

	@Autowired
	JdbcTemplate db;

	@Autowired
	HR1011Dao dao;

	@Transactional
	public HrSpeallded save(HrSpeallded master) {

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
		}
		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return master;
	}

	@Transactional
	public boolean delete(Long spallededNo) {
		dtlRepo.delete(spallededNo);
		masterRepo.deleteById(spallededNo);
		return true;
	}

	@Transactional
	public HrSpeallded getCopyOne(HrSpeallded splAdd) {

		HrSpeallded splAddList = dao.getCopyOne(splAdd);

		return splAddList;
	}

	@Transactional
	public Map getDatExcelSheet(HrSpeallded master) {
		Map result = new HashMap<>();
		try {
			result = dao.procGEtExcelSheetData(master);
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
		return result;
	}

	public Map<String, Object> getHrEmpDataByEmpNo(List<Map<String, Object>> dataList, String percentOn) {

		List<String> empNotfoundIdList = new ArrayList<String>();
		Map<String, Object> empMap = new HashMap<String, Object>();
		List<HR1011EmpDto> empList = new ArrayList<HR1011EmpDto>();

		for (int i = 0; i < dataList.size(); i++) {
			Object empId = dataList.get(i).get("EMPLOYEE_ID");

			if (empId.equals(null) || empId.toString().isEmpty()) {
				continue;
			} else {

				HR1011EmpDto dto = new HR1011EmpDto();

				Long companyNo = auth.getCompanyNo();

				List<Map<String, Object>> result = masterRepo.findHrEmpDataById(empId, companyNo);

				if (result.size() < 1) {
					empNotfoundIdList.add(empId.toString());
				} else {

					Object amount = dataList.get(i).get("AMOUNT");
					Object revStamp = dataList.get(i).get("REV_STAMP");
					Object cash = dataList.get(i).get("CASH");
					Object cheque = dataList.get(i).get("CHEQUE");
					Object day = dataList.get(i).get("DAY");
					Object hour = dataList.get(i).get("HOUR");
					Object remarks = dataList.get(i).get("REMARKS");

					dto.EMPLOYEE_ID = empId.toString();
					dto.SPALLDED_AMT = (amount == null || amount == "") ? 0.0 : Double.parseDouble(amount.toString());
					dto.DED_AMT = (revStamp == null || revStamp == "") ? 0.0 : Double.parseDouble(revStamp.toString());
					dto.CASH_AMT = (cash == null || cash == "") ? 0.0 : Double.parseDouble(cash.toString());
					dto.CHEQUE_AMT = (cheque == null || cheque == "") ? 0.0 : Double.parseDouble(cheque.toString());
					dto.NO_OF_DAY = (day == null || day == "") ? 0L : Double.parseDouble(day.toString());
					dto.NO_OF_HOUR = (hour == null || hour == "") ? 0L : Double.parseDouble(hour.toString());

					dto.REMARKS = (remarks.equals(null)) || remarks == "" ? "" : remarks.toString();
					dto.PERON = percentOn;

					double maxAmt = (amount == null || amount == "") ? 0.0 : Double.parseDouble(amount.toString());
					dto.MAX_AMT = maxAmt;

					dto.CASH_RATIO = getRatio(maxAmt, dto.CASH_AMT);
					dto.CHEQUE_RATIO = getRatio(maxAmt, dto.CHEQUE_AMT);

					List<HR1011EmpDto> dtos = result.stream().map(map -> {
						dto.EMP_NO = (BigDecimal) map.get("EMP_NO");
						dto.EMP_NAME_ID = (String) map.get("EMP_NAME_ID");
						dto.JOIN_DATE = (Timestamp) map.get("JOIN_DATE");
						dto.CURRENT_BASIC = (BigDecimal) map.get("CURRENT_BASIC");
						dto.COMPANY_NO = (BigDecimal) map.get("COMPANY_NO");
						dto.SS_OG_NO = (BigDecimal) map.get("SS_OG_NO");
						dto.JOBTITLE = (String) map.get("JOBTITLE");
						dto.BU_NAME = (String) map.get("BU_NAME");
						dto.CURRENT_GROSS = (BigDecimal) map.get("CURRENT_GROSS");

						return dto;

					}).collect(Collectors.toList());

					empList.add(dto);
				}

			}

			if (empNotfoundIdList.size() > 0) {
				String failedIds = String.join(",", empNotfoundIdList);
				empMap.put("EmpNotfoundIds", failedIds);
			} else {
				empMap.put("EmpNotfoundIds", "");
			}

			empMap.put("Data", empList);

		}

		return empMap;
	}

	public Double getRatio(Double amount, Double cashOrCheque) {
		Double percent = 0d;

		if (amount != 0 && cashOrCheque != 0) {
			percent = (cashOrCheque / amount) * 100;
		}

		return percent;
	}
}
