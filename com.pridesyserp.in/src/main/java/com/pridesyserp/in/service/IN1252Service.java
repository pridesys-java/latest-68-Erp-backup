/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1252Dao;
import com.pridesyserp.in.jpa.entity.InGatepassRcv;
import com.pridesyserp.in.jpa.entity.InGatepassRcvdtl;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturn;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturndtl;
import com.pridesyserp.in.jpa.repo.InGatepassRcvRepo;
import com.pridesyserp.in.jpa.repo.InGatepassRcvdtlRepo;
import com.pridesyserp.in.jpa.repo.InGatepassRcvreturnRepo;
import com.pridesyserp.in.jpa.repo.InGatepassRcvreturndtlRepo;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan created on 17 July 2025
 */

@Service
@RequiredArgsConstructor
public class IN1252Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final InGatepassRcvRepo masterRepo;
	private final InGatepassRcvdtlRepo dtlRepo;
	private final IN1252Dao dao;

	@Transactional
	public AppResponse saveGatepassRcv(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InGatepassRcv.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InGatepassRcv master = objectMapper.convertValue(masterData, InGatepassRcv.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.GATEPASS_RCV_ID = dao.getInGatepassRcvId();
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGatepassRcv.class), master.pickNo());
			request.put("GATEPASS_RCV_ID", master.GATEPASS_RCV_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.inGatepassRcvPreUpdate(master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGatepassRcv.class, masterData);
		}

		if (request.get("IN_GATEPASS_RCVDTL") != null) {
			List<Map<String, Object>> dtlList = saveInGatepassRcvdtl(master,
					(List<Map<String, Object>>) request.get("IN_GATEPASS_RCVDTL"), InGatepassRcvdtl.class);

			request.put("IN_GATEPASS_RCVDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.GATEPASS_RCV_NO);
		}

		return AppResponse.build(HttpStatus.OK).body(request);
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInGatepassRcvdtl(InGatepassRcv master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InGatepassRcvdtl dtl = objectMapper.convertValue(dtlData, InGatepassRcvdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.GATEPASS_RCV_NO=master.GATEPASS_RCV_NO;
				
				dao.inGatepassRcvDtlPreInsert(master, dtl);
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dao.inGatepassRcvDtlPreUpdate(master, dtl);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {

				dao.inGatepassRcvDtlPreDelete(master, dtl);
				dtlRepo.deleteById(dtl.pickNo());

			}
		}

		return responseList;
	}

}
