/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrDurationpol;
import com.pridesyserp.hr.jpa.entity.HrDurationpolMaster;
import com.pridesyserp.hr.jpa.repo.HrDurationpolMasterRepo;
import com.pridesyserp.hr.jpa.repo.HrDurationpolRepo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1004Service {

	@Autowired
	AuthService auth;

	@Autowired
	HrDurationpolMasterRepo masterRepo;

	@Autowired
	HrDurationpolRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveDurationpol(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HrDurationpolMaster.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrDurationpolMaster master = objectMapper.convertValue(masterData, HrDurationpolMaster.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrDurationpolMaster.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrDurationpolMaster.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), HrDurationpol.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

	@Transactional
	public boolean delete(Long mstNo) {
		dtlRepo.delete(mstNo);
		masterRepo.deleteById(mstNo);
		// MASTER_POL_NO
		return true;
	}

}
