/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1028Dao;
import com.pridesyserp.sa.jpa.entity.SaEmpInternal;
import com.pridesyserp.sa.jpa.entity.SaUser;
import com.pridesyserp.sa.jpa.repo.SaEmpInternalRepo;
import com.pridesyserp.sa.jpa.repo.SaUserRepo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author LENOVO
 */

@Service
public class SA1028Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaEmpInternalRepo masterRepo;

	@Autowired
	SaUserRepo dtlRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SA1028Dao sA1028Dao;

	@Autowired
	CommonService commonService;
	
	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaEmpInternal.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaEmpInternal master = objectMapper.convertValue(masterData, SaEmpInternal.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaEmpInternal.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaEmpInternal.class, masterData);
		}
		
		SaUser thisUser = new SaUser();
		List<SaUser> listUsers = new ArrayList<>();
		if ((master.USER_NAME != null && !master.USER_NAME.isEmpty())
				&& (master.PASSWORD != null && !master.PASSWORD.isEmpty())) {

			Map<String, Object> userParams = new HashMap<>();
			userParams.put("INT_EMP_NO", master.INT_EMP_NO);
			userParams.put("USER_NAME", master.USER_NAME);
			userParams.put("INT_EMP_ID", master.INT_EMP_ID);
			userParams.put("PASSWORD", master.PASSWORD);
			userParams.put("ACTIVE_STAT", master.ACTIVE_STAT);

			sA1028Dao.saveUpdate(userParams);
			listUsers.add(thisUser);
		}

		master.DTL_LIST = listUsers;

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	

	@Transactional
	public boolean delete(Long loadNo) {
		dtlRepo.delete(loadNo);
		masterRepo.deleteById(loadNo);
		return true;
		// INT_EMP_NO
	}

}
