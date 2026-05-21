/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1204Dao;
import com.pridesyserp.in.jpa.entity.*;
import com.pridesyserp.in.jpa.repo.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 7th August 2025
 */
@RequiredArgsConstructor
@Service
public class IN1204Service {

	private final ModelService modelService;
	private final InCsRepo masterRepo;
	private final InCsdtlRepo dtlRepo;
	private final InCsAdditionalChargeRepo additionalChargeRepo;
	private final InCsSupplierTermsRepo supplierTermsRepo;
	private final CommonService commonService;
	private final InCsSupplierRepo csSupplierRepo;
	private final IN1204Dao dao;

	@Transactional
	public Map<String, Object> saveCompativeStatement(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InCs.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InCs master = objectMapper.convertValue(masterData, InCs.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.CS_ID = dao.getCsId(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InCs.class), master.pickNo());
			request.put("CS_ID", master.CS_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InCs.class, masterData);
		}

		if (request.get("IN_CSDTL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_CSDTL"), InCsdtl.class);

			request.put("IN_CSDTL", srlDtlList);
		}

		if (request.get("IN_CS_SUPPLIER") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(csSupplierRepo, master,
					(List<Map<String, Object>>) request.get("IN_CS_SUPPLIER"), InCsSupplier.class);

			request.put("IN_CS_SUPPLIER", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.CS_NO);
		}

		return request;

	}

	public List<Map<String, Object>> getCsdtlList(Map<String, Object> data) {
		ObjectMapper objectMapper = new ObjectMapper();
		List<Map<String, Object>> listData = dao.getIn1204CsdtlList(data);

		List<Map<String, Object>> respone = new ArrayList<>();

		for (Map<String, Object> map : listData) {
			if (map.get("ATTR") != null) {
				String attrString = map.get("ATTR").toString();
				try {
					List<Map<String, Object>> attributes = objectMapper.readValue(attrString,
							new TypeReference<List<Map<String, Object>>>() {
							});

					map.put("ATTR", attributes);
				} catch (Exception e) {
					map.put("ATTR", e);
				}
			}
			respone.add(map);
		}

		return respone;
	}

	@Transactional
	public List<Map<String, Object>> saveCsAdditionalCharge(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(additionalChargeRepo, request, InCsAdditionalCharge.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveCsSupplierTerms(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(supplierTermsRepo, request, InCsSupplierTerms.class);
		return response;
	}

}
