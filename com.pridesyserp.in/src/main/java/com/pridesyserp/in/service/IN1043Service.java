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
import com.pridesyserp.in.dao.IN1043Dao;
import com.pridesyserp.in.jpa.entity.InWoapproval;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import com.pridesyserp.in.jpa.repo.InWoapprovalRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderdtlRepo;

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
public class IN1043Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InWorkorderRepo masterRepo;

	@Autowired
	InWorkorderdtlRepo dtlRepo;

	@Autowired
	InWoapprovalRepo approvalRepo;

	@Autowired
	IN1043Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public InWorkorder saveInWorkorder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InWorkorder.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InWorkorderdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InWorkorder master = objectMapper.convertValue(masterData, InWorkorder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InWorkorder.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWorkorder.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InWorkorderdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		return master;
	}

	@Transactional
	public Map<String, Object> saveInWoapproval(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InWoapproval.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InWoapproval master = objectMapper.convertValue(masterData, InWoapproval.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(approvalRepo, master);

			request.put(commonService.getPkName(InWoapproval.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWoapproval.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public Map procApproval(InWorkorder master) {
		Map result = dao.procApproval(master);
		return result;

	}

	@Transactional
	public Map procUpdateWorkOrderStatus(Map<String, Object> data) {

		return dao.procUpdateWorkOrderStatus(data);
	}
}
