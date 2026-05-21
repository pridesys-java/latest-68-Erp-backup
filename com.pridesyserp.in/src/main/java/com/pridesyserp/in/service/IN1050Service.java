/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1050Dao;
import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBilldtl;
import com.pridesyserp.in.jpa.entity.InLoanBill;
import com.pridesyserp.in.jpa.entity.InPurcondocument;
import com.pridesyserp.in.jpa.repo.InBillRepo;
import com.pridesyserp.in.jpa.repo.InBilldtlRepo;
import com.pridesyserp.in.jpa.repo.InLoanBillRepo;
import com.pridesyserp.in.jpa.repo.InPurcondocumentRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
public class IN1050Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InBillRepo masterRepo;

	@Autowired
	InBilldtlRepo dtlRepo;

	@Autowired
	InLoanBillRepo dtlInLoanBillRepo;

	@Autowired
	InPurcondocumentRepo dtlInPurcondocumentRepo;

	@Autowired
	IN1050Dao dao;

	@Autowired
	private CommonService commonService;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SpRepo spRepo;
	
	@PersistenceContext
    private EntityManager entityManager;

	@Transactional
	public Map<String, Object> saveBill(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InBill.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InBilldtl.class));
		}
		if (request.get("DTL_LIST_LOAN") != null) {
			masterData.put("DTL_LIST_LOAN", modelService.getDtlList(request, "DTL_LIST_LOAN", InLoanBill.class));
		}
		if (request.get("DTL_LIST_PURCON") != null) {
			masterData.put("DTL_LIST_PURCON",
					modelService.getDtlList(request, "DTL_LIST_PURCON", InPurcondocument.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InBill master = objectMapper.convertValue(masterData, InBill.class);

		master.ORIG_SQL_STATE = master.SQL_STATE;

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_BILL_DATE", master.BILL_DATE);
			param.put("P_SUPPLIER_ID", request.get("SUPPLIER_ID"));
			param.put("P_SUBMENU_ID", "IN_1050");
			param.put("P_SUPPOFFER_NO", master.SUPPOFFER_NO);
			param.put("P_BILL_TYPE", master.BILL_TYPE);
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());

			master.BILL_ID = spRepo.callFunctionString("FG_IN_COMM_BILL_ID", param);

			if (master.BILL_TYPE == null) {
				master.BILL_TYPE = 1L;
			}

			if (master.BILL_TYPE == 2) {
				master.SUPPLIER_BILL_NO = master.BILL_ID;
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InBill.class), master.pickNo());
			request.put("BILL_ID", master.BILL_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InBill.class, masterData);
			
		}

		if (master.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {
			entityManager.flush();
			dao.procPostUpdate(request);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InBilldtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.DTL_LIST_LOAN != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlInLoanBillRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_LOAN"), InLoanBill.class);

			request.put("DTL_LIST_LOAN", dtlList);
		}

		if (master.DTL_LIST_PURCON != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlInPurcondocumentRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_PURCON"), InPurcondocument.class);

			request.put("DTL_LIST_PURCON", dtlList);
		}

		return request;
	}

	@Transactional
	public boolean delete(Long billNo) {
		dtlRepo.delete(billNo);
		dtlInLoanBillRepo.delete(billNo);
		dtlInPurcondocumentRepo.delete(billNo);
		masterRepo.deleteById(billNo);
		return true;
	}

	@Transactional
	public Map savePostVoucher(InBill master) {
		Map result = dao.savePostVoucher(master);
		return result;
	}

	@Transactional
	public List<InBilldtl> getData(List<InBilldtl> masterList) {
		for (InBilldtl master : masterList) {
			Map result02 = dao.getData(master);
			master.PENDING_QTY = ParserUtils.getDouble(result02, "PENDING_QTY");
		}
		return masterList;
	}

	@Transactional
	public List<Map<String, Object>> saveLoanBill(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlInLoanBillRepo, request, InLoanBill.class);
		return response;
	}

}
