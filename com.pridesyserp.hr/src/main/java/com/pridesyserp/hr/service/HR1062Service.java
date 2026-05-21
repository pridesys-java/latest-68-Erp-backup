/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1062Dao;
import com.pridesyserp.hr.dto.HR1062Dto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;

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
 * HR_1062 Roster Status
 */
@Service
@RequiredArgsConstructor
public class HR1062Service {

	private final AuthService auth;

	private final HrSchedulepolRepo masterRepo;

	private final ModelService modelService;

	private final SpRepo spRepo;

	private final HR1062Dao dao;

	private final HrEmpRepo hrEmpRepo;

	@Transactional
	public List<HrSchedulepol> save(List<HrSchedulepol> masterList) {

		return modelService.saveDtls(masterRepo, masterList);
	}

	@Transactional
	public List<HrSchedulepol> saveschedulePool(List<HrSchedulepol> masterList) {

		for (HrSchedulepol master : masterList) {

			master = dao.saveschedulePool(master);
		}

		return masterList;

	}

	@Transactional
	public List<HrSchedulepol> updateschedulePool(List<HrSchedulepol> masterList) {

		for (HrSchedulepol master : masterList) {

			master = dao.updateschedulePool(master);

		}

		return masterList;

	}

	@Transactional
	public List<HrSchedulepol> saveInterchangechedulePool(List<HrSchedulepol> masterList) {

		for (HrSchedulepol master : masterList) {
			masterRepo.updateInterchange(master.SCHDPOL_NO, master.EMP_NO, master.SCHEDULE_DATE, master.SHIFT_NO);
		}
		return masterList;
	}

	@Transactional
	public List<HR1062Dto> saveTempData(List<HR1062Dto> dataList) {
		dao.temDataDelete();
		for (HR1062Dto data : dataList) {

			dao.saveTemData1(data);

		}
		return dataList;
	}

	@Transactional
	public void deleteTemData() {
		dao.temDataDelete();
	}

	@Transactional
	public String saveTempData(String emlist) {
		// dao.temDataDelete();

		dao.saveTemData(emlist);

		return "";
	}

	public Object getValidEmpNameByExcel(List<Map<String, Object>> jsonData) throws Exception {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<Map<String, Object>> empList = new ArrayList<Map<String, Object>>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Employee ID");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId(empId.toString());

			if (empFromDB != null && empFromDB.EMP_NO != null) {

				Map<String, Object> map = new HashMap<String, Object>();
				map.put("EMP_NO", empFromDB.EMP_NO);
				map.put("EMP_NAME_ID", empFromDB.EMP_ID);
				map.put("EMP_NAME", empFromDB.FNAME +" "+empFromDB.LNAME);

				empList.add(map);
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
