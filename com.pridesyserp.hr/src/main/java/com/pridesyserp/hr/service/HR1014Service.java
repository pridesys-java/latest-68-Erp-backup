/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1014Dao;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import com.pridesyserp.hr.jpa.repo.HrLeavetranRepo;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1013 Leave Application
 */
@Service
public class HR1014Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrLeavetranRepo masterRepo;

	@Autowired
	ModelService modelService;
	@Autowired
	SpRepo spRepo;

	@Autowired
	HR1014Dao dao;

	@Transactional
	public List<HrLeavetran> updateLeaveTran(List<HrLeavetran> dataList) {

		for (HrLeavetran hrLeavetran : dataList) {

			masterRepo.update(hrLeavetran.DESCR, hrLeavetran.LEAVETRAN_NO);

		}

		return dataList;

	}

	@Transactional
	public Map<String, Object> updateLeaveStatus(List<HrLeavetran> hrLeaveTran) {

		Map<String, Object> returnData = dao.updateLeaveStatus(hrLeaveTran);
		return returnData;

	}
}
