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
import com.pridesyserp.in.jpa.entity.InConfig;
import com.pridesyserp.in.jpa.entity.InTrntype;
import com.pridesyserp.in.jpa.repo.InConfigRepo;
import com.pridesyserp.in.jpa.repo.InTrntypeRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/*
 * @author LENOVO
 */

@Service
public class IN1179Service {

	@Autowired
	AuthService auth;
	
	@Autowired
	ModelService modelService;
	
	@Autowired
	InConfigRepo masterRepo;
	
	@Autowired
	InTrntypeRepo dtlRepo;

	@Autowired
	SpRepo spRepo;
	
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveSetupTransaction(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InConfig.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InConfig master = objectMapper.convertValue(masterData, InConfig.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InConfig.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InConfig.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST_INTERNAL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_INTERNAL"), InTrntype.class);

			request.put("DTL_LIST_INTERNAL", dtlList);
		}

		if (request.get("DTL_LIST_PURCHASE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_PURCHASE"), InTrntype.class);

			request.put("DTL_LIST_PURCHASE", dtlList);
		}

		if (request.get("DTL_LIST_SALES") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_SALES"), InTrntype.class);

			request.put("DTL_LIST_SALES", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

}
