/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlOrdertypeHead;
import com.pridesyserp.sl.jpa.repo.SlOrdertypeHeadRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * Order Type Wise Account Head Setup(SL_1074)
 */
@Service
public class SL1074Service {

	@Autowired
	AuthService auth;
	
	@Autowired
	ModelService modelService;
	
	@Autowired
	SlOrdertypeHeadRepo masterRepo;

	@Transactional
	public List<Map<String, Object>> saveorderTypeHead(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, request, SlOrdertypeHead.class);
		return response;

	}

}
