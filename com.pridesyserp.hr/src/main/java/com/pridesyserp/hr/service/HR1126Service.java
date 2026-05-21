/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1126Dao;
import com.pridesyserp.hr.jpa.entity.HrEditorSource;
import com.pridesyserp.hr.jpa.repo.HrEditorSourceRepo;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1126Service {

	Logger logger = LoggerFactory.getLogger(BanglaTemplateService.class);

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SpRepo spRepo;

	@Autowired
	HR1126Dao dao;

	@Autowired
	private CommonService commonService;

	@Autowired
	HrEditorSourceRepo editorSourceRepo;

	public List<Map<String, Object>> getSourcInfoPrivilege(HashMap<String, Object> params) {
		return dao.getSourcInfoPrivilege(params);
	}

	@Transactional
	public Map<String, Object> saveHrEditorSource(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HrEditorSource.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrEditorSource master = objectMapper.convertValue(masterData, HrEditorSource.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(editorSourceRepo, master);

			request.put(commonService.getPkName(HrEditorSource.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrEditorSource.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			editorSourceRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
