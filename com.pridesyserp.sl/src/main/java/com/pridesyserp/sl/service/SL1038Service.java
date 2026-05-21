/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1038Dao;
import com.pridesyserp.sl.jpa.entity.SlDoctype;
import com.pridesyserp.sl.jpa.entity.SlIndContract;
import com.pridesyserp.sl.jpa.entity.SlIndContractdtl;
import com.pridesyserp.sl.jpa.entity.SlIndOthercondition;
import com.pridesyserp.sl.jpa.repo.SlDoctypeRepo;
import com.pridesyserp.sl.jpa.repo.SlIndContractRepo;
import com.pridesyserp.sl.jpa.repo.SlIndContractdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndOtherconditionRepo;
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
public class SL1038Service {

	@Autowired
	ModelService modelService;

	@Autowired
	SlIndContractRepo masterRepo;

	@Autowired
	SlIndContractdtlRepo indContractdtlRepo;

	@Autowired
	SlDoctypeRepo doctypeRepo;

	@Autowired
	SlIndOtherconditionRepo indOtherconditionRepo;

	@Autowired
	private CommonService commonService;
	
	@Autowired
	private SL1038Dao sL1038Dao;

	@Transactional
	public Map<String, Object> saveSlIndContract(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlIndContract.class);
		if (request.get("SL_IND_CONTRACTDTL") != null) {
			masterData.put("SL_IND_CONTRACTDTL",
					modelService.getDtlList(request, "SL_IND_CONTRACTDTL", SlIndContractdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlIndContract master = objectMapper.convertValue(masterData, SlIndContract.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			sL1038Dao.documentIdCheck(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlIndContract.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndContract.class, masterData);
		}

		if (master.SL_IND_CONTRACTDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(indContractdtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_IND_CONTRACTDTL"), SlIndContractdtl.class);

			request.put("SL_IND_CONTRACTDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveSlDocType(List<Map<String, Object>> request) {
		return modelService.saveDtl(doctypeRepo, request, SlDoctype.class);
	}

	@Transactional
	public List<Map<String, Object>> saveSlIndOthercondition(List<Map<String, Object>> request) {
		return modelService.saveDtl(indOtherconditionRepo, request, SlIndOthercondition.class);
	}

}
