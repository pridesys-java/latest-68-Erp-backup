/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.controller.Hr1117Controller;
import com.pridesyserp.hr.dao.HR1117Dao;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * author Md. Meher Dewan on 26th October 2025
 */

@Service
@RequiredArgsConstructor
public class HR1117Service {

	private static final Logger logger = LoggerFactory.getLogger(HR1117Service.class);
	private final HR1117Dao dao;

	public Map<String, Object> getEmployeeListParams(Long activeFlag) {

		Map response = new HashMap<>();

		try {
			Map result = new HashMap<>();

			Map businessUnits = dao.getHr1117BusinessUnits();
			result.put("BUSINESS_UNITS", businessUnits);

			Map grades = dao.getGrades();
			result.put("GRADES", grades);

			Map shifts = dao.getShifts();
			result.put("SHIFTS", shifts);

			Map empTypes = dao.getEmployeeTypes();
			result.put("EMP_TYPES", empTypes);

			Map hrTypes = dao.getHrTypes();
			result.put("HR_TYPES", hrTypes);

			Map jobTypes = dao.getJobType();
			result.put("JOB_TYPES", jobTypes);

			Map lines = dao.getLines();
			result.put("LINES", lines);

			Map jobTitles = dao.getJobTytles();
			result.put("JOB_TITLES", jobTitles);

			Map jobLocations = dao.getJoblocations();
			result.put("JOB_LOCATIONS", jobLocations);

			Map employees = dao.getEmployees(activeFlag);
			result.put("EMPLOYEES", employees);

			response.put("DATA", result);
			response.put("META_DATA", dao.getMenuPath("HR_1117"));

		} catch (Exception ex) {
			logger.error(ex.getMessage());
			throw new IllegalArgumentException(ex.getMessage());
		}

		return response;
	}

}
