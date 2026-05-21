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
import com.pridesyserp.in.jpa.entity.InGengatepass;
import com.pridesyserp.in.jpa.entity.InGengatepassdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.repo.InGengatepassRepo;
import com.pridesyserp.in.jpa.repo.InGengatepassdtlRepo;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class IN1260Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final InGengatepassRepo masterRepo;
	private final InGengatepassdtlRepo dtlRepo;

	@Transactional
	public AppResponse saveInGengatepass(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InGengatepass.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InGengatepass master = objectMapper.convertValue(masterData, InGengatepass.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGengatepass.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGengatepass.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InGengatepassdtl.class);
			request.put("DTL_LIST", dtlList);
		}

		return AppResponse.build(HttpStatus.OK).body(request);
	}
}
