/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InGengatereturn;
import com.pridesyserp.in.jpa.entity.InGengatereturndtl;
import com.pridesyserp.in.jpa.repo.InGengatereturnRepo;
import com.pridesyserp.in.jpa.repo.InGengatereturndtlRepo;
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
public class IN1146Service {

	@Autowired
	AuthService auth;
	@Autowired
	InGengatereturnRepo masterRepo;
	@Autowired
	InGengatereturndtlRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse save(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InGengatereturn.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InGengatereturn master = objectMapper.convertValue(masterData, InGengatereturn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGengatereturn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGengatereturn.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InGengatereturndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public List<Map<String, Object>> saveGengatereturndtl(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, masterList, InGengatereturndtl.class);
		return response;

	}

	@Transactional
	public boolean deleteGengatePass(Long gengatereturnNo) {

		dtlRepo.delete(gengatereturnNo);
		masterRepo.deleteById(gengatereturnNo);
		return true;
		// gengatereturnNo

	}

}
