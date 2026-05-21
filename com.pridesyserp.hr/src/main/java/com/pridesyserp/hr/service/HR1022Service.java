/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrMovement;
import com.pridesyserp.hr.jpa.repo.HrMovementRepo;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HR1022Service {

	private final HrMovementRepo movementRepo;
	private final CommonService commonService;
	private final ModelService modelService;

	@Transactional
	public Map<String, Object> saveHrMovement(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, HrMovement.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrMovement master = objectMapper.convertValue(masterData, HrMovement.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(movementRepo, master);

			request.put(commonService.getPkName(HrMovement.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrMovement.class, masterData);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			movementRepo.delete(master);
		}

		return request;
	}

}
