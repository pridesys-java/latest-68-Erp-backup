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
import com.pridesyserp.sl.dao.SL1012Dao;
import com.pridesyserp.sl.jpa.entity.SlAgency;
import com.pridesyserp.sl.jpa.entity.SlCondition;
import com.pridesyserp.sl.jpa.entity.SlDoctype;
import com.pridesyserp.sl.jpa.entity.SlOthercondition;
import com.pridesyserp.sl.jpa.entity.SlSalescontract;
import com.pridesyserp.sl.jpa.entity.SlSalescontractdtl;
import com.pridesyserp.sl.jpa.repo.SlAgencyRepo;
import com.pridesyserp.sl.jpa.repo.SlConditionRepo;
import com.pridesyserp.sl.jpa.repo.SlDoctypeRepo;
import com.pridesyserp.sl.jpa.repo.SlOtherconditionRepo;
import com.pridesyserp.sl.jpa.repo.SlSalescontractRepo;
import com.pridesyserp.sl.jpa.repo.SlSalescontractdtlRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1012Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;

	@Autowired
	SlSalescontractRepo repo;

	@Autowired
	SlSalescontractdtlRepo dtlRepo;

	@Autowired
	SlDoctypeRepo docTypeRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SL1012Dao dao;

	@Autowired
	SlAgencyRepo slAgencyRepo;

	@Autowired
	SlConditionRepo slConditionRepo;

	@Autowired
	SlOtherconditionRepo slOtherconditionRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSalesContract(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlSalescontract.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlSalescontract master = objectMapper.convertValue(masterData, SlSalescontract.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(repo, master);

			request.put(commonService.getPkName(SlSalescontract.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlSalescontract.class, masterData);
		}

		if (request.get("SL_SALESCONTRACT") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_SALESCONTRACT"), SlSalescontractdtl.class);

			request.put("SL_SALESCONTRACT", dtlList);
		}
		return request;
	}

	@Transactional
	public boolean delete(Long contractNo) {
		dtlRepo.delete(contractNo);
		repo.delete(contractNo);
		return true;
	}

	@Transactional
	public List<Map<String, Object>> savedocType(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(docTypeRepo, request, SlDoctype.class);
		return response;
	}

	public Map attachableproformainvoice(List<Map<String, Object>> dataList) {
		Map result = dao.attachableproformainvoice(dataList);
		return result;
	}

	public List<Map<String, Object>> saveSlAgency(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slAgencyRepo, request, SlAgency.class);
		return response;
	}

	public List<Map<String, Object>> saveSlCondition(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slConditionRepo, request, SlCondition.class);
		return response;
	}

	public List<Map<String, Object>> saveSlOthercondition(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slOtherconditionRepo, request,
				SlOthercondition.class);
		return response;
	}

}
