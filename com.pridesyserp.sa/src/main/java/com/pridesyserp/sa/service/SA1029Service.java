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
import com.pridesyserp.sa.dao.SA1029Dao;
import com.pridesyserp.sa.jpa.entity.SaEmpInternal;
import com.pridesyserp.sa.jpa.entity.SaWithHoldingTax;
import com.pridesyserp.sa.jpa.entity.SaWithHoldingTaxSlab;
import com.pridesyserp.sa.jpa.repo.SaWithHoldingTaxRepo;
import com.pridesyserp.sa.jpa.repo.SaWithHoldingTaxSlabRepo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1029Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaWithHoldingTaxRepo masterRepo;

	@Autowired
	SaWithHoldingTaxSlabRepo masterRepo2;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SA1029Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	CommonService commonService;

	@Transactional
	public Map<String, Object> saveSaWithHoldingTax(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaWithHoldingTax.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaWithHoldingTax master = objectMapper.convertValue(masterData, SaWithHoldingTax.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaWithHoldingTax.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		}

		if (request.get("SaWithHoldingTaxSlab") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(masterRepo2, master,
					(List<Map<String, Object>>) request.get("SaWithHoldingTaxSlab"), SaWithHoldingTaxSlab.class);

			request.put("SaWithHoldingTaxSlab", dtlList);
		}

		return request;
	}

}
