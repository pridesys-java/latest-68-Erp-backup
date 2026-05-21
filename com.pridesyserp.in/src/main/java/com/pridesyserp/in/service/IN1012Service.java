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
import com.pridesyserp.in.dao.IN1012Dao;
import com.pridesyserp.in.jpa.entity.AcMoneyAdjust;
import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBillCharge;
import com.pridesyserp.in.jpa.entity.InBilldtl;
import com.pridesyserp.in.jpa.entity.InLoanBill;
import com.pridesyserp.in.jpa.entity.InPaymentAdjBillDist;
import com.pridesyserp.in.jpa.entity.InPurcondocument;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.AcMoneyAdjustRepo;
import com.pridesyserp.in.jpa.repo.InBillChargeRepo;
import com.pridesyserp.in.jpa.repo.InBillRepo;
import com.pridesyserp.in.jpa.repo.InBilldtlRepo;
import com.pridesyserp.in.jpa.repo.InLoanBillRepo;
import com.pridesyserp.in.jpa.repo.InPaymentAdjBillDistRepo;
import com.pridesyserp.in.jpa.repo.InPurcondocumentRepo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1012Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InBillRepo masterRepo;

	@Autowired
	InBilldtlRepo dtlRepo;

	@Autowired
	InBillChargeRepo dtlChargeRepo;

	@Autowired
	AcMoneyAdjustRepo acMoneyAdjustRepo;

	@Autowired
	InLoanBillRepo loanBillRepo;

	@Autowired
	InPaymentAdjBillDistRepo dtlInPaymentAdjBillDistRepo;

	@Autowired
	InPurcondocumentRepo dtlInPurcondocumentRepo;

	@Autowired
	IN1012Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Autowired
	SpRepo spRepo;

	@Autowired
	EntityManager entityManager;

	@Transactional
	public Map<String, Object> saveBill(Map<String, Object> request) {
		if (request.get("SQL_STATE") != Model.SQL_STATE_DELETE) {
			Map val = dao.billChallanPreInsertPreUpdate(request);
			request.put("CHALLAN_NO", val.get("P_OUT_CHALLAN_NO"));
			request.put("GATE_ENTRY_NO", val.get("P_OUT_GATE_ENTRY_NO"));
		}

		Map<String, Object> masterData = modelService.filterByEntity(request, InBill.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InBill master = objectMapper.convertValue(masterData, InBill.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_BILL_DATE", master.BILL_DATE);
			param.put("P_SUPPLIER_ID", request.get("SUPPLIER_ID"));
			param.put("P_SUBMENU_ID", "IN_1012");
			param.put("P_SUPPOFFER_NO", master.SUPPOFFER_NO);
			param.put("P_BILL_TYPE", master.BILL_TYPE);
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());

			master.BILL_ID = spRepo.callFunctionString("FG_IN_COMM_BILL_ID", param);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InBill.class), master.pickNo());
			request.put("BILL_ID", master.BILL_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InBill.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InBilldtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_LIST_CHARGE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlChargeRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CHARGE"), InBillCharge.class);

			request.put("DTL_LIST_CHARGE", dtlList);
		}

		if (request.get("DTL_LIST_ADJ_BILL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlInPaymentAdjBillDistRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_ADJ_BILL"), InPaymentAdjBillDist.class);

			request.put("DTL_LIST_ADJ_BILL", dtlList);
		}

		if (request.get("DTL_LIST_PURCON") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlInPurcondocumentRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_PURCON"), InPurcondocument.class);

			request.put("DTL_LIST_PURCON", dtlList);
		}
		if (request.get("AC_MONEYADJUST") != null) {
			List<Map<String, Object>> dtlList = saveMoneyAdjustList(master,
					(List<Map<String, Object>>) request.get("AC_MONEYADJUST"));

			request.put("AC_MONEYADJUST", dtlList);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveMoneyAdjustList(InBill master, List<Map<String, Object>> dtlList) {
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuMM");
		String formattedDate = today.format(formatter);

		List<Map<String, Object>> responseList = new ArrayList<>();

		for (Map<String, Object> request : dtlList) {
			Map<String, Object> masterData = modelService.filterByEntity(request, AcMoneyAdjust.class);
			ObjectMapper objectMapper = new ObjectMapper();
			AcMoneyAdjust dtl = objectMapper.convertValue(masterData, AcMoneyAdjust.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				String id = "MSCI" + formattedDate + String.format("%04d", dtl.MONEYADJUST_NO);
				dtl.MONEYADJUST_ID = id;
				dtl.BILL_NO=master.BILL_NO;
				dtl = modelService.save(acMoneyAdjustRepo, dtl);

				request.put(commonService.getPkName(AcMoneyAdjust.class), dtl.pickNo());
				request.put("MONEYADJUST_ID", id);
				request.put("BILL_NO", dtl.BILL_NO);
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(request);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), AcMoneyAdjust.class, masterData);
				responseList.add(request);
			}
			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				acMoneyAdjustRepo.deleteById(dtl.pickNo());
			}
		}
		return responseList;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InBill master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InBilldtl dtl = objectMapper.convertValue(dtlData, InBilldtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT || dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dao.procChkBudgetValue(dtl);

			}
			dtl.BILL_NO = master.pickNo();

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.BILL_NO = master.BILL_NO;
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.delete(dtl);
			}

		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long billNo) {
		dtlRepo.delete(billNo);
		dtlChargeRepo.delete(billNo);
		dtlInPaymentAdjBillDistRepo.delete(billNo);
		dtlInPurcondocumentRepo.delete(billNo);
		masterRepo.deleteById(billNo);
		dao.preDelete(billNo);
		return true;
		// BILL_NO
	}

	@Transactional
	public Map savePostApproved(InBill master) {

		Map result = dao.savePostApproved(master);
		return result;

	}

	@Transactional
	public Map savePostAudit(InBill master) {

		Map result = dao.savePostAudit(master);
		return result;

	}

	@Transactional
	public Map savePostVoucher(InBill master) {

		Map result = dao.savePostVoucher(master);
		return result;

	}

	public Map getBillValue(InBill master) {

		Map result = dao.getBillValue(master);
		return result;

	}

	public Map getValue(InBill master) {
		Map result = dao.getValue(master);
		return result;

	}

	public Map procSendtoColl(InBill master) {
		Map result = dao.procSendtoColl(master);
		return result;

	}

	@Transactional
	public List<Map<String, Object>> saveLoanBill(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(loanBillRepo, request, InLoanBill.class);
		return response;

	}
}
