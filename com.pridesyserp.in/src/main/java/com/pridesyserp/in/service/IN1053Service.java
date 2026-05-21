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
import com.pridesyserp.in.jpa.entity.InItemCategory;
import com.pridesyserp.in.jpa.repo.InItemCategoryRepo;

import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1053Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InItemCategoryRepo masterRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveItemCategory(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InItemCategory.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InItemCategory master = objectMapper.convertValue(masterData, InItemCategory.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			if (master.CATEGORY_ID == null) {
				master.CATEGORY_ID = master.CATEGORY_NO.toString();
			}
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InItemCategory.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItemCategory.class, masterData);

			if (master.CATEGORY_NO != null) {
				masterRepo.update(master.FA, master.CATEGORY_NO);
			}
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public boolean delete(Long categoryNo) {
		masterRepo.deleteById(categoryNo);
		return true;
		// CATEGORY_NO
	}

}
