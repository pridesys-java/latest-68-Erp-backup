/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InCs;
import com.pridesyserp.in.jpa.entity.InCsdtl;
import com.pridesyserp.in.jpa.repo.InCsRepo;
import com.pridesyserp.in.jpa.repo.InCsdtlRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 10th August 2025
 */

@Service
public class IN1205Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InCsRepo masterRepo;

	@Autowired
	InCsdtlRepo dtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveCompativeStatement(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InCs.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InCs master = objectMapper.convertValue(masterData, InCs.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InCs.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InCs.class, masterData);
		}

		if (request.get("IN_CSDTL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_CSDTL"), InCsdtl.class);

			request.put("IN_CSDTL", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.CS_NO);
		}

		return request;

	}

}
