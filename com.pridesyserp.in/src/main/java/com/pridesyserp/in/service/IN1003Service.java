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
import com.pridesyserp.in.dao.IN1003Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InPurreqsupplier;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqsupplierRepo;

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
public class IN1003Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InPurreqRepo masterRepo;

	@Autowired
	InPurreqdtlRepo dtlRepo;

	@Autowired
	InPurreqsupplierRepo purReqSupplierRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1003Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map saveDirectApproval(InPurreq master) {
		Map result = dao.saveDirectApproval(master);
		return result;
	}

	@Transactional
	public Map saveStatusUpdate(InPurreq master) {
		Map result = dao.saveStatusUpdate(master);
		return result;
	}

	@Transactional
	public Map<String, Object> savePurReqApproval(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreq.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InPurreqdtl.class));
		}
		if (request.get("DTL_LIST_SUPPLIER") != null) {
			masterData.put("DTL_LIST_SUPPLIER",
					modelService.getDtlList(request, "DTL_LIST_SUPPLIER", InPurreqsupplier.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreq master = objectMapper.convertValue(masterData, InPurreq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.PREQ_ID = keyDao.getId("IN_PURREQ", "PREQ_ID", null, null, "P", "4");
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPurreq.class), master.pickNo());
			request.put("PREQ_ID", master.PREQ_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreq.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.DTL_LIST_SUPPLIER != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(purReqSupplierRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqsupplier.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			master = modelService.save(masterRepo, master);
		}

		return request;
	}

	@Transactional
	public Map procGetPurStatus(InPurreq master) {
		return dao.procGetPurStatus(master);
	}
}
