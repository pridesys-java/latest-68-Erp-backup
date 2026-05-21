/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1115Dao;
import com.pridesyserp.in.jpa.entity.InPurapproval;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqStat;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InPurreqsupplier;
import com.pridesyserp.in.jpa.repo.InPurapprovalRepo;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqsupplierRepo;

import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1115Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InPurreqRepo masterRepo;

	@Autowired
	InPurreqdtlRepo dtlRepo;

	@Autowired
	InPurapprovalRepo approvalRepo;

	@Autowired
	InPurreqsupplierRepo dtlPurreqsupplierRepo;

	@Autowired
	IN1115Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveInPurreq(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreqStat.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreqStat master = objectMapper.convertValue(masterData, InPurreqStat.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPurreqStat.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreqStat.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_LIST_PURREQSUPPLIER") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlPurreqsupplierRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_PURREQSUPPLIER"), InPurreqsupplier.class);

			request.put("DTL_LIST_PURREQSUPPLIER", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public AppResponse saveInPurapproval(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InPurapproval.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InPurapproval master = objectMapper.convertValue(masterData, InPurapproval.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(approvalRepo, master);

			request.put(commonService.getPkName(InPurapproval.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurapproval.class, masterData);
			message = "Data Updated";
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			approvalRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public Map procDirectApproval(InPurreq master) {
		Map result = dao.procDirectApproval(master);
		return result;

	}

	@Transactional
	public Map purReqUpdateStatus(InPurreq master) {
		Map result = dao.purReqStatusUpdate(master);
		return result;

	}

	@Transactional
	public Map procBudgetLeadger(InPurreq master) {

		Map result = dao.procBudgetLeadger(master);
		return result;

	}

	@Transactional
	public Map procApproval(InPurreq master) {
		Map result = dao.procApproval(master);
		return result;

	}

	@Transactional
	public String updateWorkOrder(Long preqNo) {
		masterRepo.updateWorkOrder(preqNo);

		return "";

	}

	@Transactional
	public String updateLc(Long preqNo) {
		masterRepo.updateLc(preqNo);

		return "";

	}
}
