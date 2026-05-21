/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1002Dao;
import com.pridesyserp.sl.jpa.entity.SlCustOpenBal;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlCustomerBu;
import com.pridesyserp.sl.jpa.entity.SlCustomerContactPersonDtl;
import com.pridesyserp.sl.jpa.entity.SlCustomerType;
import com.pridesyserp.sl.jpa.entity.SlCustomerbank;
import com.pridesyserp.sl.jpa.entity.SlCusttypeDiscountPol;
import com.pridesyserp.sl.jpa.repo.SlCustOpenBalRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerBuRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerContactPersonDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerTypeRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerbankRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeDiscountPolRepo;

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
public class SL1002Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlCustomerRepo masterRepo;
	@Autowired
	SlCustomerContactPersonDtlRepo dtlRepo;

	@Autowired
	SlCustomerbankRepo customerBankRepo;

	@Autowired
	SlCustomerTypeRepo customerTypeRepo;

	@Autowired
	SlCustOpenBalRepo custOpenBalRepo;

	@Autowired
	SlCustomerBuRepo customerBuRepo;

	@Autowired
	SlCusttypeDiscountPolRepo custtypeDiscountPolRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	SL1002Dao dao;

	@Transactional
	public Map<String, Object> saveCustomer(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCustomer.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlCustomerContactPersonDtl.class));
		}
		if (request.get("DTL_LIST_BANK") != null) {
			masterData.put("DTL_LIST_BANK", modelService.getDtlList(request, "DTL_LIST_BANK", SlCustomerbank.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlCustomer master = objectMapper.convertValue(masterData, SlCustomer.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);
			dao.procPostInsert(master);
			
			request.put(commonService.getPkName(SlCustomer.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCustomer.class, masterData);
			dao.procPostUpdate(master);
		}
		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlCustomerContactPersonDtl.class);
			
			request.put("DTL_LIST", dtlList);
		}
		if (master.DTL_LIST_BANK != null) {
			List<Map<String, Object>> bankList = modelService.saveDtl(customerBankRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_BANK"), SlCustomerbank.class);
			
			request.put("DTL_LIST_BANK", bankList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveCustomerType(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(customerTypeRepo, request, SlCustomerType.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveCustomerOpenBal(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(custOpenBalRepo, request, SlCustOpenBal.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveCustomerBu(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(customerBuRepo, request, SlCustomerBu.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveCustomerTypeDiscountPol(List<Map<String, Object>> listData) {
		listData = modelService.saveDtl(custtypeDiscountPolRepo, listData,
				SlCusttypeDiscountPol.class);
		return listData;
	}

	@Transactional
	public boolean delete(Long customerNo) {
		dtlRepo.delete(customerNo);
		customerBankRepo.delete(customerNo);
		customerTypeRepo.delete(customerNo);
		masterRepo.deleteById(customerNo);
		return true;
		// CUSTOMER_NO
	}

}
