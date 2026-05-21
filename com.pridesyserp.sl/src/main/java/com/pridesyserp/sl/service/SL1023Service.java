/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dto.SL1023Dto;
import com.pridesyserp.sl.jpa.entity.SlNegofundsetup;
import com.pridesyserp.sl.jpa.entity.SlRealizationsetup;
import com.pridesyserp.sl.jpa.repo.SlNegofundsetupRepo;
import com.pridesyserp.sl.jpa.repo.SlRealizationsetupRepo;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.sl.dao.SL1076Dao;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1023Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SlNegofundsetupRepo negofundRepo;

	@Autowired
	SlRealizationsetupRepo realizationRepo;

	@Autowired
	SL1076Dao dao;

	@Transactional
	public Map<String, Object> savePostVoucher(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SL1023Dto.class);
		if (request.get("negofundsetup") != null) {
			masterData.put("negofundsetup", modelService.getDtlList(request, "negofundsetup", SlNegofundsetup.class));
		}
		if (request.get("realizationsetup") != null) {
			masterData.put("realizationsetup", modelService.getDtlList(request, "realizationsetup", SlRealizationsetup.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SL1023Dto master = objectMapper.convertValue(masterData, SL1023Dto.class);

		if (master.negofundsetup != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(negofundRepo,
					(List<Map<String, Object>>) request.get("negofundsetup"), SlNegofundsetup.class);
			
			request.put("negofundsetup", dtlList);
		}

		if (master.realizationsetup != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(realizationRepo, 
					(List<Map<String, Object>>) request.get("realizationsetup"), SlRealizationsetup.class);
			
			request.put("realizationsetup", dtlList);
		}

		return request;

	}

}
