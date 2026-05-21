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
import com.pridesyserp.in.dao.IN1013Dao;
import com.pridesyserp.in.jpa.entity.InSuppOpenBal;
import com.pridesyserp.in.jpa.entity.InSupplier;
import com.pridesyserp.in.jpa.entity.InSupplierTerms;
import com.pridesyserp.in.jpa.repo.InSuppOpenBalRepo;
import com.pridesyserp.in.jpa.repo.InSupplierRepo;
import com.pridesyserp.in.jpa.repo.InSupplierTermsRepo;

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
public class IN1013Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InSupplierRepo masterRepo;
	@Autowired
	InSuppOpenBalRepo dtlRepo;
	@Autowired
	InSupplierTermsRepo supplierTermsRepo;
	@Autowired
	SpRepo spRepo;
	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1013Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSupplier(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InSupplier.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InSuppOpenBal.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InSupplier master = objectMapper.convertValue(masterData, InSupplier.class);

		master.ORIG_SQL_STATE = master.SQL_STATE;

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			if (master.SUPPLIER_ID == null) {
				master.SUPPLIER_ID = 'S' + (master.SUPPLIER_NO.toString());
			}
			master = modelService.save(masterRepo, master);
			dao.procPostineSupplier(master);

			request.put(commonService.getPkName(InSupplier.class), master.pickNo());
			request.put("SUPPLIER_ID", master.SUPPLIER_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InSupplier.class, masterData);
			dao.procPostupd(master);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InSuppOpenBal.class);

			request.put("DTL_LIST", dtlList);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveOpenBalance(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, request, InSuppOpenBal.class);
		return response;
	}

	@Transactional
	public boolean delete(Long supplierNo, Long accNo) {
		dtlRepo.delete(supplierNo);
		masterRepo.deleteById(supplierNo);
		dao.procPosDelete(accNo);
		return true;
		// SUPPLIER_NO
	}

	@Transactional
	public InSupplier saveSupplierAccount(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InSupplier.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InSupplier master = objectMapper.convertValue(masterData, InSupplier.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InSupplier.class, masterData);
			dao.procPostupd(master);
		}

		return master;
	}

	public List<Map<String, Object>> saveSupplierTerms(List<Map<String, Object>> listData) {
		List<Map<String, Object>> response = modelService.saveDtl(supplierTermsRepo, listData, InSupplierTerms.class);
		return response;
	}

}
