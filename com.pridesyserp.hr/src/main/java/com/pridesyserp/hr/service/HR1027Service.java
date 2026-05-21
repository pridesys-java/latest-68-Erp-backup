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
import com.pridesyserp.hr.dao.HR1027Dao;
import com.pridesyserp.hr.dto.Hr1027MassDto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavetranRepo;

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
 * HR_1027 Direct Apply and Approval
 */
@Service
@RequiredArgsConstructor
public class HR1027Service {

	private final AuthService auth;
	private final HrLeavetranRepo masterRepo;
	private final ModelService modelService;
	private final SpRepo spRepo;
	private final HR1027Dao dao;
	private final HrEmpRepo hrEmpRepo;

	@Transactional
	public HrLeavetran save(HrLeavetran master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		} else {
			master = modelService.save(masterRepo, master);
		}

		return master;
	}

	@Transactional
	public Map periodBalance(Long leaveNo, Long empNo, Date PeriodDate, Date startPeriodDate, Date endPeriodDate, Long gCompanyNo) {

		Map result = dao.periodBalance(leaveNo, empNo, PeriodDate, startPeriodDate, endPeriodDate, gCompanyNo);
		return result;
	}

	public List<HrLeavetran> processPeriodBalance(List<HrLeavetran> masterList) {

		for (HrLeavetran data : masterList) {

			data = dao.processPeriodBalance(data);
		}

		return masterList;

	}

	@Transactional
	public boolean delete(Long leaveTranNo) {

		masterRepo.deleteById(leaveTranNo);
		return true;
		// LEAVETRAN_NO
	}

	@Transactional
	public boolean deleteApproval(Long leaveTranNo) {
		masterRepo.deleteApproval(leaveTranNo);
		masterRepo.deleteById(leaveTranNo);
		return true;
		// LEAVETRAN_NO
	}

	public List<HrLeavetran> processbuttonOk(List<HrLeavetran> masterList) {

		for (HrLeavetran data : masterList) {

			dao.processbuttonOk(data);

		}

		return masterList;

	}

	public Map<String, Object> uploadMassEmpId(List<Map<String, Object>> jsonData) {
		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<HrEmp> empList = new ArrayList<HrEmp>();

		for (Map<String, Object> data : jsonData) {
			Object empId = data.get("Employee ID");
			if (empId == null || empId.equals("")) {
				continue;
			}
			
			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());

			if (empFromDB != null && empFromDB.EMP_NO != null) {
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

	public Map saveMassEmpLeave(Hr1027MassDto dto) {
		Map result = dao.saveMassEmpLeave(dto);
		return result;
	}

}
