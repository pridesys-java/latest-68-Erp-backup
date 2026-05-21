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
import com.pridesyserp.sl.jpa.entity.SlItemrateChanges;
import com.pridesyserp.sl.jpa.entity.SlItemrateChangesdtl;
import com.pridesyserp.sl.jpa.repo.SlItemrateChangesRepo;
import com.pridesyserp.sl.jpa.repo.SlItemrateChangesdtlRepo;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 08th July 2025
 */

@Service
@RequiredArgsConstructor
public class SL1084Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final SlItemrateChangesRepo masterRepo;
	private final SlItemrateChangesdtlRepo dtlRepo;
	private final SpRepo spRepo;

	public AppResponse saveSlItemrateChanges(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, SlItemrateChanges.class);

		ObjectMapper objectMapper = new ObjectMapper();
		SlItemrateChanges master = objectMapper.convertValue(masterData, SlItemrateChanges.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			Map<String, Object> param = new HashMap<>();
			master.ITEMRATE_CHANGES_ID = spRepo.callFunctionString("FG_SL1084_ID_GENERATE", param);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlItemrateChanges.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("ITEMRATE_CHANGES_ID", master.ITEMRATE_CHANGES_ID);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlItemrateChanges.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlItemrateChangesdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}
}
