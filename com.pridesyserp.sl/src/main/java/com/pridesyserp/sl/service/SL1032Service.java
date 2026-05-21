/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1032Dao;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.repo.SlCollectionRepo;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1032Service {

	@Autowired
	AuthService auth;
	
	@Autowired
	ModelService modelService;
	
	@Autowired
	SlCollectionRepo masterRepo;

	@Autowired
	SL1032Dao dao;
	
	@Autowired
	private CommonService commonService;

	@Transactional
	public SlCollection saveSlCollection(Map<String, Object> request) throws Exception {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCollection.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlCollection master = objectMapper.convertValue(masterData, SlCollection.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.procCollectionUpdate(master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCollection.class, masterData);
		}

		return master;
	}

}
