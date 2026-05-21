/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.jpa.repo.InStoreitemRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * IN_1231 Reorder Level Setup
 */
@Service
public class IN1231Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InStoreitemRepo masterRepo;

	@Autowired
	SpRepo spRepo;
	@Autowired
	KeyDao keyDao;

	@Transactional
	public AppResponse saveStoreItem(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, masterList, InStoreitem.class);
		return AppResponse.build(HttpStatus.OK).body(response);
	}

}
