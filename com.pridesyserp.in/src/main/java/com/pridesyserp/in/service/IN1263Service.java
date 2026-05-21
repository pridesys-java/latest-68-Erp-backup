/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturn;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturndtl;
import com.pridesyserp.in.jpa.repo.InGatepassRcvreturnRepo;
import com.pridesyserp.in.jpa.repo.InGatepassRcvreturndtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 27 July 2025
 */

@Service
@RequiredArgsConstructor
public class IN1263Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final InGatepassRcvreturnRepo masterRepo;
	private final InGatepassRcvreturndtlRepo dtlRepo;

	@Transactional
	public AppResponse saveGatepassReceiveReturn(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InGatepassRcvreturn.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InGatepassRcvreturn master = objectMapper.convertValue(masterData, InGatepassRcvreturn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGatepassRcvreturn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGatepassRcvreturn.class, masterData);
		}

		if (request.get("IN_GATEPASS_RCVRETURNDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_GATEPASS_RCVRETURNDTL"), InGatepassRcvreturndtl.class);
			request.put("IN_GATEPASS_RCVRETURNDTL", dtlList);
		}

		return AppResponse.build(HttpStatus.OK).body(request);
	}

}
