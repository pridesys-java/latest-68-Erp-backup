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
import com.pridesyserp.in.dao.IN1196Dao;

import com.pridesyserp.in.jpa.entity.InBillPayment;
import com.pridesyserp.in.jpa.entity.InBillPaymentdist;
import com.pridesyserp.in.jpa.entity.InBillPaymentdtl;
import com.pridesyserp.in.jpa.repo.InBillPaymentRepo;
import com.pridesyserp.in.jpa.repo.InBillPaymentdistRepo;
import com.pridesyserp.in.jpa.repo.InBillPaymentdtlRepo;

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
public class IN1196Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InBillPaymentRepo masterRepo;
	@Autowired
	InBillPaymentdtlRepo dtlRepo;
	@Autowired
	InBillPaymentdistRepo dtlDistRepo;

	@Autowired
	IN1196Dao dao;
	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveBillPayment(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InBillPayment.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InBillPayment master = objectMapper.convertValue(masterData, InBillPayment.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.BILL_PAYID = keyDao.getId("IN_BILL_PAYMENT", "BILL_PAYID", null, master.PAY_DATE, "IN_1196", null);
			master.PAYMENT_FORM = "GLC";
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InBillPayment.class), master.pickNo());
			request.put("BILL_PAYID", master.BILL_PAYID);
			request.put("PAYMENT_FORM", master.PAYMENT_FORM);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InBillPayment.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InBillPaymentdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_LIST_DIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlDistRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_DIST"), InBillPaymentdist.class);

			request.put("DTL_LIST_DIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public boolean delete(Long billPayNo) {
		dtlRepo.delete(billPayNo);
		dtlDistRepo.delete(billPayNo);
		masterRepo.delete(billPayNo);
		return true;
		// BILL_PAYNO
	}

	@Transactional
	public Map savePostVoucher(InBillPayment master) {

		Map result = dao.savePostVoucher(master);
		return result;

	}

}
