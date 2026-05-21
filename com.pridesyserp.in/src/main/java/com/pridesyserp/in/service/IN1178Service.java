/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InReqStoreuser;
import com.pridesyserp.in.jpa.entity.InStoreGroup;
import com.pridesyserp.in.jpa.entity.InStoretype;
import com.pridesyserp.in.jpa.entity.InStoreuser;
import com.pridesyserp.in.jpa.entity.SaLoc;
import com.pridesyserp.in.jpa.repo.InReqStoreuserRepo;
import com.pridesyserp.in.jpa.repo.InStoreGroupRepo;
import com.pridesyserp.in.jpa.repo.InStoretypeRepo;
import com.pridesyserp.in.jpa.repo.InStoreuserRepo;
import com.pridesyserp.in.jpa.repo.SaLocRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1178Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SaLocRepo masterRepo;
	@Autowired
	InStoreuserRepo dtlRepo;

	@Autowired
	InStoreGroupRepo storeGroupRepo;

	@Autowired
	InStoretypeRepo storetypeRepo;

	@Autowired
	InReqStoreuserRepo reqStoreuserRepo;

	@Autowired
	SpRepo spRepo;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveLoc(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, SaLoc.class);

		ObjectMapper objectMapper = new ObjectMapper();
		SaLoc master = objectMapper.convertValue(masterData, SaLoc.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.LOC_TYPE = "S";
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaLoc.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("LOC_TYPE", master.LOC_TYPE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaLoc.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InStoreuser.class);

			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_EMPLOYEE_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_EMPLOYEE_LIST"), InStoreuser.class);

			request.put("DTL_EMPLOYEE_LIST", dtlList);
		}

		if (request.get("DTL_GROUP_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(storeGroupRepo, master,
					(List<Map<String, Object>>) request.get("DTL_GROUP_LIST"), InStoreGroup.class);

			request.put("DTL_GROUP_LIST", dtlList);
		}

		if (request.get("IN_REQSTOREUSER") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(reqStoreuserRepo, master,
					(List<Map<String, Object>>) request.get("IN_REQSTOREUSER"), InReqStoreuser.class);

			request.put("IN_REQSTOREUSER", dtlList);
		}
		
		if (request.get("IN_REQSTOREUSER_EMP") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(reqStoreuserRepo, master,
					(List<Map<String, Object>>) request.get("IN_REQSTOREUSER_EMP"), InReqStoreuser.class);

			request.put("IN_REQSTOREUSER_EMP", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public boolean delete(Long locNo) {
		dtlRepo.delete(locNo);
		masterRepo.deleteById(locNo);
		return true;
		// LOC_NO
	}

	@Transactional
	public List<Map<String, Object>> saveStoreGroup(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(storeGroupRepo, masterList, InStoreGroup.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveStoreType(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(storetypeRepo, masterList, InStoretype.class);
		return response;
	}

	@Transactional
	public boolean deleteStoreType(Long strTypeNo) {
		storetypeRepo.deleteById(strTypeNo);
		return true;
		// STRTYPE_NO
	}

}
