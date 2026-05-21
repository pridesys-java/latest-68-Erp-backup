/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1309Dao;
import com.pridesyserp.in.jpa.entity.InItemsrlQc;
import com.pridesyserp.in.jpa.entity.InTrnQc;
import com.pridesyserp.in.jpa.entity.InTrndtlQc;
import com.pridesyserp.in.jpa.repo.InItemsrlQcRepo;
import com.pridesyserp.in.jpa.repo.InTrnQcRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlQcRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 28th August 2025
 */

@Service
public class IN1319Service {
	@Autowired
	InTrnQcRepo masterRepo;

	@Autowired
	InTrndtlQcRepo dtlRepo;

	@Autowired
	InItemsrlQcRepo itemsrlQcRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrnQc.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrnQc master = objectMapper.convertValue(masterData, InTrnQc.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrnQc.class, masterData);
		}

		if (request.get("IN_TRNDTL_QC") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("IN_TRNDTL_QC"), InTrndtlQc.class);

			request.put("IN_TRNDTL_QC", dtlList);
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InTrnQc master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtlQc dtlTrn = objectMapper.convertValue(dtlData, InTrndtlQc.class);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
			}

			if (data.get("IN_ITEMSRL_QC") != null) {
//				List<Map<String, Object>> dataItemSrl = (List)data.get("IN_ITEMSRL_QC");
				
//				Map<String, Object> srlData = modelService.filterByEntity(data, entityClass);
//				InItemsrlQc itemsrlQc = objectMapper.convertValue(dtlData, InItemsrlQc.class);

//				if (itemsrlQc.SQL_STATE == Model.SQL_STATE_UPDATE) {
					List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemsrlQcRepo, dtlTrn,
							(List<Map<String, Object>>) data.get("IN_ITEMSRL_QC"), InItemsrlQc.class);

					data.put("IN_ITEMSRL_QC", srlDtlList);
//				}

			}

			responseList.add(data);
		}

		return responseList;
	}

}
