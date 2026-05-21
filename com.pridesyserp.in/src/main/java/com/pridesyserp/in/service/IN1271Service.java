/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InGengatepassin;
import com.pridesyserp.in.jpa.entity.InGengatepassindtl;
import com.pridesyserp.in.jpa.repo.InGengatepassinRepo;
import com.pridesyserp.in.jpa.repo.InGengatepassindtlRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 11th August 2025
 */

@Service
public class IN1271Service {

	@Autowired
	AuthService auth;

	@Autowired
	InGengatepassinRepo masterRepo;

	@Autowired
	InGengatepassindtlRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InGengatepassin.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InGengatepassin master = objectMapper.convertValue(masterData, InGengatepassin.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGengatepassin.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGengatepassin.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.GENGATEPASSIN_NO);;
		}
		if (request.get("IN_GENGATEPASSINDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_GENGATEPASSINDTL"), InGengatepassindtl.class);

			request.put("IN_GENGATEPASSINDTL", dtlList);
		}
		return request;

	}

}
