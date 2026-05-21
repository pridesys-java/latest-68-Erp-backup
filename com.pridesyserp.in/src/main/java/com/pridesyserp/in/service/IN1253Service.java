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
import com.pridesyserp.in.dao.IN1253Dao;
import com.pridesyserp.in.jpa.entity.InGatepassRcv;
import com.pridesyserp.in.jpa.entity.InGatepassRcvdtl;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturn;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturndtl;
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
public class IN1253Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final InGatepassRcvreturnRepo masterRepo;
	private final InGatepassRcvreturndtlRepo dtlRepo;
	private final IN1253Dao dao;

	@Transactional
	public AppResponse saveGatepassReceiveReturn(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InGatepassRcvreturn.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InGatepassRcvreturn master = objectMapper.convertValue(masterData, InGatepassRcvreturn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.GATEPASS_RCVRETURN_ID = dao.getInGatepassRcvReturnId();
			dao.in1253RcvReturnPreInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InGatepassRcvreturn.class), master.pickNo());
			request.put("GATEPASS_RCVRETURN_ID", master.GATEPASS_RCVRETURN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.in1253RcvReturnPreUpdate(master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InGatepassRcvreturn.class, masterData);
		}

		if (request.get("IN_GATEPASS_RCVRETURNDTL") != null) {
			List<Map<String, Object>> dtlList = saveRcvReturnDtl(master,
					(List<Map<String, Object>>) request.get("IN_GATEPASS_RCVRETURNDTL"), InGatepassRcvreturndtl.class);

			request.put("IN_GATEPASS_RCVRETURNDTL", dtlList);
		}
		
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.GATEPASS_RCVRETURN_NO);
		}

		return AppResponse.build(HttpStatus.OK).body(request);
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveRcvReturnDtl(InGatepassRcvreturn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InGatepassRcvreturndtl dtl = objectMapper.convertValue(dtlData, InGatepassRcvreturndtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.GATEPASS_RCVRETURN_NO = master.GATEPASS_RCVRETURN_NO;

				dao.in1253RcvReturnDtlPreInsert(master, dtl);
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("GATEPASS_RCVRETURN_NO", dtl.GATEPASS_RCVRETURN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dao.in1253RcvReturnDtlPreUpdate(master, dtl);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {

				dao.in1253RcvReturnDtlPreDelete(master, dtl);
				dtlRepo.deleteById(dtl.pickNo());

			}
		}

		return responseList;
	}

}
