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
import com.pridesyserp.sa.dao.SA1036Dao;
import com.pridesyserp.sa.jpa.entity.SaSearchingPrivilege;
import com.pridesyserp.sa.jpa.repo.SaSearchingPrivilegeRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SA1036Service {

	@Autowired
	AuthService auth;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SA1036Dao dao;

	@Autowired
	ModelService modelService;

	@Autowired
	SaSearchingPrivilegeRepo masterRepo;

	@Autowired
	CommonService commonService;

	@Transactional
	public List<Map<String, Object>> saveSaSearchingPrivilege(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, SaSearchingPrivilege.class);
			SaSearchingPrivilege master = objectMapper.convertValue(dtlData, SaSearchingPrivilege.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				master.GR_SEARCH_ID = keyDao.getId("SA_GRANTSEARCHPRIV", "GR_SEARCH_ID", 1L);

				master = modelService.save(masterRepo, master);

				data.put(commonService.getPkName(SaSearchingPrivilege.class), master.pickNo());
				data.put("GR_SEARCH_ID", master.GR_SEARCH_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaSearchingPrivilege.class,
						dtlData);
			}
			responseList.add(data);

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.deleteById(master.pickNo());
			}

		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
