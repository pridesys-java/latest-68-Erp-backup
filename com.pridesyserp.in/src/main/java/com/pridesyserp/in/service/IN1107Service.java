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
import com.pridesyserp.in.dao.IN1107Dao;
import com.pridesyserp.in.jpa.entity.InLoanorderdtl;
import com.pridesyserp.in.jpa.entity.InLoanreq;
import com.pridesyserp.in.jpa.entity.InLoanreqdtl;
import com.pridesyserp.in.jpa.repo.InLoanreqRepo;
import com.pridesyserp.in.jpa.repo.InLoanreqdtlRepo;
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
public class IN1107Service {

	@Autowired
	AuthService auth;

	@Autowired
	InLoanreqRepo masterRepo;

	@Autowired
	InLoanreqdtlRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1107Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveLoanReq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InLoanreq.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InLoanreqdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InLoanreq master = objectMapper.convertValue(masterData, InLoanreq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			if (master.LOANREQ_TYPE.equalsIgnoreCase("LI")) {
				master.REQ_ID = masterRepo.getLoanReqId("I");
			} else if (master.LOANREQ_TYPE.equalsIgnoreCase("LR")) {
				master.REQ_ID = masterRepo.getLoanReqId("R");
			} else {
				throw new IllegalArgumentException("LOANREQ_TYPE is not valid.");
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InLoanreq.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InLoanreq.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InLoanreqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;

	}

	@Transactional
	public List<Map<String, Object>> saveLoanReqDtl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, request, InLoanreqdtl.class);
		return response;
	}

	@Transactional
	public boolean deleteLoanReq(Long reqNo) {

		dtlRepo.delete(reqNo);
		masterRepo.deleteById(reqNo);
		return true;
		// REQ_NO

	}

	@Transactional
	public Map saveApprove(InLoanreq master) {
		Map result = dao.saveApprove(master);
		return result;

	}

}
