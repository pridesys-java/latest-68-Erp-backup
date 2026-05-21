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
import com.pridesyserp.sa.dao.SA1059Dao;
import com.pridesyserp.sa.jpa.entity.SaBu;
import com.pridesyserp.sa.jpa.entity.SaBuDtl;
import com.pridesyserp.sa.jpa.repo.SaBuDtlRepo;
import com.pridesyserp.sa.jpa.repo.SaBuRepo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1059Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaBuRepo masterRepo;

	@Autowired
	SaBuDtlRepo masterRepo2;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SA1059Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	CommonService commonService;

	@Transactional
	public Map<String, Object> saveSaBu(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaBu.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaBu master = objectMapper.convertValue(masterData, SaBu.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaBu.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaBu.class, masterData);
		}

		if (request.get("SaBuDtl") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(masterRepo2, master,
					(List<Map<String, Object>>) request.get("SaBuDtl"), SaBuDtl.class);

			request.put("SaBuDtl", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public boolean delete(Long buNo) {
		masterRepo2.delete(buNo);
		masterRepo.deleteById(buNo);
		return true;
	}

}
