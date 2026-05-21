/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1013Dao;
import com.pridesyserp.in.jpa.entity.InSlDeliveryChallan;
import com.pridesyserp.in.jpa.entity.InSlDeliveryChallandtl;
import com.pridesyserp.in.jpa.entity.InSuppOpenBal;
import com.pridesyserp.in.jpa.entity.InSupplier;
import com.pridesyserp.in.jpa.entity.InSupplierTerms;
import com.pridesyserp.in.jpa.repo.InSlDeliveryChallanRepo;
import com.pridesyserp.in.jpa.repo.InSlDeliveryChallandtlRepo;
import com.pridesyserp.in.jpa.repo.InSuppOpenBalRepo;
import com.pridesyserp.in.jpa.repo.InSupplierRepo;
import com.pridesyserp.in.jpa.repo.InSupplierTermsRepo;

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
public class IN1187Service {
	@Autowired
	ModelService modelService;

	@Autowired
	InSlDeliveryChallanRepo masterRepo;

	@Autowired
	InSlDeliveryChallandtlRepo dtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveCommissionDeliveryChallan(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InSlDeliveryChallan.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InSlDeliveryChallan master = objectMapper.convertValue(masterData, InSlDeliveryChallan.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InSlDeliveryChallan.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InSlDeliveryChallan.class, masterData);
		}

		if (master.SL_DELIVERY_CHALLANDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_DELIVERY_CHALLANDTL"), InSlDeliveryChallandtl.class);

			request.put("SL_DELIVERY_CHALLANDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
