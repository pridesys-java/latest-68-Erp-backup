/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlIndCondition;
import com.pridesyserp.sl.jpa.entity.SlIndRequisition;
import com.pridesyserp.sl.jpa.entity.SlIndRequisitionCondition;
import com.pridesyserp.sl.jpa.entity.SlIndRequisitiondtl;
import com.pridesyserp.sl.jpa.repo.SlIndConditionRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitionConditionRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitionRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitiondtlRepo;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Id;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
@RequiredArgsConstructor
public class SL1034Service {

	private final ModelService modelService;
	private final SlIndRequisitionRepo masterRepo;
	private final SlIndRequisitiondtlRepo indRequisitiondtlRepo;
	private final SpRepo spRepo;
	private final CommonService commonService;
	private final SlIndRequisitionConditionRepo indRequisitionConditionRepo;
	private final SlIndConditionRepo indConditionRepo;

	@Transactional
	public Map<String, Object> saveSlIndRequisition(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlIndRequisition.class);
		if (request.get("SL_IND_REQUISITIONDTL") != null) {
			masterData.put("SL_IND_REQUISITIONDTL",
					modelService.getDtlList(request, "SL_IND_REQUISITIONDTL", SlIndRequisitiondtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlIndRequisition master = objectMapper.convertValue(masterData, SlIndRequisition.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_INDREQ_DATE", master.INDREQ_DATE);
			String id = spRepo.callFunctionString(null, "FG_SL1034_INDREQ_ID_GEN", param);
			master.INDREQ_ID = id;

			master = modelService.save(masterRepo, master);
			
			request.put(commonService.getPkName(SlIndRequisition.class), master.pickNo());
			request.put("INDREQ_ID", id);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndRequisition.class, masterData);
		}

		if (master.SL_IND_REQUISITIONDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(indRequisitiondtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_IND_REQUISITIONDTL"), SlIndRequisitiondtl.class);
			
			request.put("SL_IND_REQUISITIONDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveSlIndRequisitionCondition(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(indRequisitionConditionRepo, request, SlIndRequisitionCondition.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveSlIndCondition(List<Map<String, Object>> requestList) {
		List<Map<String, Object>> response = new ArrayList<>();
		
		for (Map<String, Object> request : requestList) {
			Map<String, Object> masterData = modelService.filterByEntity(request, SlIndCondition.class);
			ObjectMapper objectMapper = new ObjectMapper();
			SlIndCondition master = objectMapper.convertValue(masterData, SlIndCondition.class);
			
			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				if (master.IND_OCONDITION_NO !=null) {
					master.CONDITION_NO = master.IND_OCONDITION_NO;
				}
				master = modelService.save(indConditionRepo, master);

				request.put(commonService.getPkName(SlIndCondition.class), master.pickNo());
				request.put("CONDITION_NO", master.CONDITION_NO);
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				if (master.IND_OCONDITION_NO !=null) {
					masterData.put("CONDITION_NO", master.IND_OCONDITION_NO);
					request.put("CONDITION_NO", master.IND_OCONDITION_NO);
				}
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndCondition.class, masterData);
			} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				indConditionRepo.delete(master);
			}
			
			response.add(request);
		}
		
		
		return response;
	}

}
