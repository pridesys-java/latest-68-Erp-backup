/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1162Dao;
import com.pridesyserp.hr.jpa.entity.HrSpealldedGroup;
import com.pridesyserp.hr.jpa.entity.HrSpealldeddtlGroup;
import com.pridesyserp.hr.jpa.repo.HrSpealldedGroupRepo;
import com.pridesyserp.hr.jpa.repo.HrSpealldeddtlGroupRepo;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1162Service {

	@Autowired
	AuthService auth;

	@Autowired
	HrSpealldedGroupRepo masterRepo;

	@Autowired
	HrSpealldeddtlGroupRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Autowired
	HR1162Dao dao;

	@Transactional
	public AppResponse saveSpecialAllowanceDeduction(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, HrSpealldedGroup.class);

		ObjectMapper objectMapper = new ObjectMapper();
		HrSpealldedGroup master = objectMapper.convertValue(masterData, HrSpealldedGroup.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrSpealldedGroup.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrSpealldedGroup.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), HrSpealldeddtlGroup.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public Map getCopyOne(HrSpealldeddtlGroup data) {
		Map result = dao.processGetCopy(data);
		return result;
	}

	@Transactional
	public boolean procDelete(Long spalledGroupNo) {
		dao.processDelete(spalledGroupNo);
		return true;
	}

	@Transactional
	public boolean delete(Long mstNo) {
		dtlRepo.delete(mstNo);
		masterRepo.delete(mstNo);
		// SPALLDED_GROUP_NO
		return true;
	}

}
