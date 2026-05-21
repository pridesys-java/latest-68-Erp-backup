/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1034Dao;
import com.pridesyserp.sa.jpa.entity.SaFinancialPolicy;
import com.pridesyserp.sa.jpa.entity.SaFinancialPolicyDtl;
import com.pridesyserp.sa.jpa.entity.SaTableWiseSequence;
import com.pridesyserp.sa.jpa.repo.SaTableWiseSequenceRepo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1034Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaTableWiseSequenceRepo masterRepo;

	@Autowired
	SA1034Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSaTableWiseSequence(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaTableWiseSequence.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaTableWiseSequence master = objectMapper.convertValue(masterData, SaTableWiseSequence.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaTableWiseSequence.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaTableWiseSequence.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
