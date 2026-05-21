/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1087Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.repo.InReqRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlRepo;
import com.pridesyserp.in.jpa.repo.InReqdtlSrlRepo;

import java.util.ArrayList;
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
public class IN1087Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InReqRepo masterRepo;
	@Autowired
	InReqdtlRepo dtlRepo;

	@Autowired
	InReqdtlSrlRepo srlDtlRepo;

	@Autowired
	IN1087Dao dao;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InReq.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InReqdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InReq master = objectMapper.convertValue(masterData, InReq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			
			master.REQ_ID = dao.getInReqId(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InReq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InReq.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InReqdtl.class);

			request.put("DTL_LIST", dtlList);
		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InReq master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InReqdtl dtlReq = objectMapper.convertValue(dtlData, InReqdtl.class);

			if (dtlReq.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlReq.REQ_NO = master.REQ_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlReq);
				dtlReq = modelService.save(dtlRepo, dtlReq);

				data.put(commonService.getPkName(entityClass), dtlReq.pickNo());
				data.put("REQ_NO", master.REQ_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlReq.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlReq.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtlReq.SQL_STATE == Model.SQL_STATE_DELETE) {
				srlDtlRepo.deleteDtl(dtlReq.REQDTL_NO);
				dtlRepo.deleteById(dtlReq.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveDtlSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(srlDtlRepo, request, InReqdtlSrl.class);
		return response;
	}

	@Transactional
	public boolean delete(Long reqNo) {
		srlDtlRepo.delete(reqNo);
		dtlRepo.delete(reqNo);
		masterRepo.deleteById(reqNo);
		return true;
		// REQ_NO
	}

	@Transactional
	public boolean deleteDtl(Long reqDtlNo) {
		srlDtlRepo.deleteDtl(reqDtlNo);
		dtlRepo.deleteById(reqDtlNo);

		return true;
		// REQDTL_NO
	}

	@Transactional
	public Map saveApproved(InReq master) {

		Map result = dao.saveApproved(master);
		return result;

	}

	@Transactional
	public Map procCreated(InReq master) {

		Map result = dao.procCreated(master);
		return result;

	}

}
