/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlService;
import com.pridesyserp.sl.jpa.entity.SlServicedtl;
import com.pridesyserp.sl.jpa.repo.SlServiceRepo;
import com.pridesyserp.sl.jpa.repo.SlServicedtlRepo;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 30th September 2025
 */

@Service
@RequiredArgsConstructor
public class SL1082Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final SlServiceRepo masterRepo;
	private final SlServicedtlRepo dtlRepo;
	private final SpRepo spRepo;

	public AppResponse saveSlService(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, SlService.class);

		ObjectMapper objectMapper = new ObjectMapper();
		SlService master = objectMapper.convertValue(masterData, SlService.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			Map param = new HashMap<>();
			master.SERVICE_ID = spRepo.callFunctionString("FG_SL1082_SERVICE_ID", param);
			
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlService.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("SERVICE_ID", master.SERVICE_ID);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlService.class, masterData);
			message = "Data Updated";
		}

		if (request.get("SL_SERVICEDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_SERVICEDTL"), SlServicedtl.class);

			request.put("SL_SERVICEDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

}
