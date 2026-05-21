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
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InItemsrlQc;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrnQc;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InTrndtlQc;
import com.pridesyserp.in.jpa.repo.InItemsrlQcRepo;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnQcRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlQcRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 7th August 2025
 */

@Service
public class IN1309Service {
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

	@Autowired
	IN1309Dao dao;

	@Transactional
	public Map<String, Object> saveReceiveBeforeQc(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrnQc.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrnQc master = objectMapper.convertValue(masterData, InTrnQc.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = dao.getReceiveBeforeQcId(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrnQc.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrnQc.class, masterData);
		}

		if (request.get("IN_TRNDTL_QC") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("IN_TRNDTL_QC"), InTrndtlQc.class);

			request.put("IN_TRNDTL_QC", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.TRN_NO);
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

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtlTrn.TRND_NO);
			}

			responseList.add(data);
		}

		return responseList;
	}

	public Object saveItemSrlQcList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(itemsrlQcRepo, data, InItemsrlQc.class);
		return response;
	}

}
