/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1010Dao;
import com.pridesyserp.sa.jpa.entity.SaLookup;
import com.pridesyserp.sa.jpa.entity.SaLookupdtl;
import com.pridesyserp.sa.jpa.repo.SaLookupRepo;
import com.pridesyserp.sa.jpa.repo.SaLookupdtlRepo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1010Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaLookupRepo masterRepo;

	@Autowired
	SaLookupdtlRepo saLookupdtlRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SA1010Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSaLookup(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaLookup.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaLookup master = objectMapper.convertValue(masterData, SaLookup.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaLookup.class), master.LOOKUP_NO);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaLookup.class, masterData);
		}

		if (request.get("SaLookupdtl") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(saLookupdtlRepo, master,
					(List<Map<String, Object>>) request.get("SaLookupdtl"), SaLookupdtl.class);

			request.put("SaLookupdtl", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public boolean delete(Long lookupNo) {
		saLookupdtlRepo.delete(lookupNo);
		masterRepo.deleteById(lookupNo);
		return true;
	}

}
