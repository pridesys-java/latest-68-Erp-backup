/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InPuregp;
import com.pridesyserp.in.jpa.entity.InPuregpdtl;
import com.pridesyserp.in.jpa.entity.InPuregptask;
import com.pridesyserp.in.jpa.repo.InPuregpRepo;
import com.pridesyserp.in.jpa.repo.InPuregpdtlRepo;
import com.pridesyserp.in.jpa.repo.InPuregptaskRepo;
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
public class IN1276Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InPuregpRepo masterRepo;
	@Autowired
	InPuregpdtlRepo dtlRepo;

	@Autowired
	InPuregptaskRepo pureGpTaskRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveInPuregp(Map<String, Object> request) {
		String message = "Data not changed.";

		Map<String, Object> masterData = modelService.filterByEntity(request, InPuregp.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InPuregp master = objectMapper.convertValue(masterData, InPuregp.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			message = master.PEGP_NO + " inserted successfully!";
			request.put(commonService.getPkName(InPuregp.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPuregp.class, masterData);
			message = master.PEGP_NO + " updated successfully!";
		}

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPuregpdtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = master.PEGP_NO + " deleted successfully!";
		}
		return AppResponse.build(HttpStatus.OK).body(request).message(message);

	}

	@Transactional
	public List<Map<String, Object>> saveInWoterm(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(pureGpTaskRepo, masterList, InPuregptask.class);
		return response;
	}

	@Transactional
	public boolean deletePreq(Long pReqNo) {

		dtlRepo.delete(pReqNo);
		masterRepo.deleteById(pReqNo);
		return true;
		// PEGP_NO

	}

}
