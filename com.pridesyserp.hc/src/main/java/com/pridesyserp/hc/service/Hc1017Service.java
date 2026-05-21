/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.dao.Hc1012Dao;
import com.pridesyserp.hc.jpa.entity.SlAgency;
import com.pridesyserp.hc.jpa.entity.SlCondition;
import com.pridesyserp.hc.jpa.entity.SlDoctype;
import com.pridesyserp.hc.jpa.entity.SlOthercondition;
import com.pridesyserp.hc.jpa.entity.SlSalescontract;
import com.pridesyserp.hc.jpa.entity.SlSalescontractdtl;
import com.pridesyserp.hc.jpa.repo.HcSlAgencyRepo;
import com.pridesyserp.hc.jpa.repo.HcSlConditionRepo;
import com.pridesyserp.hc.jpa.repo.HcSlDoctypeRepo;
import com.pridesyserp.hc.jpa.repo.HcSlOtherconditionRepo;
import com.pridesyserp.hc.jpa.repo.HcSlSalescontractRepo;
import com.pridesyserp.hc.jpa.repo.HcSlSalescontractdtlRepo;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class Hc1017Service {

	private final ModelService modelService;
	private final HcSlSalescontractRepo repo;
	private final HcSlSalescontractdtlRepo dtlRepo;
	private final HcSlDoctypeRepo docTypeRepo;
	private final Hc1012Dao dao;
	private final HcSlAgencyRepo slAgencyRepo;
	private final HcSlConditionRepo slConditionRepo;
	private final HcSlOtherconditionRepo slOtherconditionRepo;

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

		if (request.get("SL_SALESCONTRACTDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_SALESCONTRACTDTL"), SlSalescontractdtl.class);

			request.put("SL_SALESCONTRACTDTL", dtlList);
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
