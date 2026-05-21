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
import com.pridesyserp.in.jpa.entity.InPurcontractdtl;
import com.pridesyserp.in.jpa.entity.InPurcontractdtlRcv;
import com.pridesyserp.in.jpa.repo.InPurcontractdtlRcvRepo;
import com.pridesyserp.in.jpa.repo.InPurcontractdtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 17 July 2025
 */

@Service
@RequiredArgsConstructor
public class IN1281Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final InPurcontractdtlRepo dtlRepo;
	private final InPurcontractdtlRcvRepo dtlRcvRepo;

	@Transactional
	public AppResponse saveCurrentLcPositioningStatus(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurcontractdtl.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InPurcontractdtl master = objectMapper.convertValue(masterData, InPurcontractdtl.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(dtlRepo, master);

			request.put(commonService.getPkName(InPurcontractdtl.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurcontractdtl.class, masterData);
		}

		if (request.get("IN_PURCONTRACTDTL_RCV") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRcvRepo, master,
					(List<Map<String, Object>>) request.get("IN_PURCONTRACTDTL_RCV"), InPurcontractdtlRcv.class);
			
			request.put("IN_PURCONTRACTDTL_RCV", dtlList);
		}

		return AppResponse.build(HttpStatus.OK).body(request);
	}

}
