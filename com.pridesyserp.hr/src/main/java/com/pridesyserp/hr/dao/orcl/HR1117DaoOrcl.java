/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1117Dao;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * author Md. Meher Dewan on 26th October 2025
 */

@Repository
@RequiredArgsConstructor
public class HR1117DaoOrcl implements HR1117Dao {

	private final SpRepo spRepo;

	@Override
	public Map getHr1117BusinessUnits() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_SA_COMM_BU_INFO", param);
		return result;
	}

	@Override
	public Map getGrades() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_SA_COMM_LOOKUPDTL", param);
		return result;
	}

	@Override
	public Map getShifts() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_HR_COMM_SHIFT_LIST", param);
		return result;
	}

	@Override
	public Map getEmployeeTypes() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_SA_COMM_LOOKUPDTL", param);
		return result;
	}

	@Override
	public Map getHrTypes() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_SA_COMM_LOOKUPDTL", param);
		return result;
	}

	@Override
	public Map getJobType() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_SA_COMM_LOOKUPDTL", param);
		return result;
	}

	@Override
	public Map getLines() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_HR_COMM_LINE_INFO", param);
		return result;
	}

	@Override
	public Map getJobTytles() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_HR_COMM_JOBTITLE", param);
		return result;
	}

	@Override
	public Map getJoblocations() {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_HR1117_JOBLOCATIONS", param);
		return result;
	}

	@Override
	public Map getEmployees(Long activeFlag) {
		Map<String, Object> param = new HashMap<>();
		Map result = spRepo.callFunctionMap("FG_HR1117_EMPLOYEES", param);
		return result;
	}

	@Override
	public Map getMenuPath(String submenu) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUBMENU_ID", submenu);

		Map result = spRepo.callFunctionMap("FG_HR1117_MENUPATH", param);
		return result;
	}

}
