/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1113Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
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
public class IN1113Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InPurreqRepo masterRepo;

	@Autowired
	InPurreqdtlRepo dtlRepo;

	@Autowired
	InPurreqsupplierRepo dtlSupplierRepo;

	@Autowired
	InPurapprovalRepo approvalRepo;

	@Autowired
	IN1113Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveInPurreq(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreq.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreq master = objectMapper.convertValue(masterData, InPurreq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.PREQ_ID = "PRF." + master.PREQ_NO.toString();
			master.PREQ_STAT = "W";

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPurreq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreq.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_LIST_SUPPLIER") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlSupplierRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_SUPPLIER"), InPurreqsupplier.class);

			request.put("DTL_LIST_SUPPLIER", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public InPurreq updateReqStat(InPurreq master) {

		masterRepo.updateReqStat(master.PREQ_NO, master.PREQ_STAT);

		return master;
	}

	@Transactional
	public boolean deletePreq(Long pReqNo) {

		dtlSupplierRepo.delete(pReqNo);
		dtlRepo.delete(pReqNo);
		masterRepo.deleteById(pReqNo);
		return true;
		// PREQ_NO

	}

	@Transactional
	public Map procApproval(InPurreq master) {
		Map result = dao.procApproval(master);
		return result;

	}

}
