/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1163Dao;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InPurreqStat;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InPurreqsupplier;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.jpa.repo.InItemRepo;
import com.pridesyserp.in.jpa.repo.InItemdtlsupplierRepo;
import com.pridesyserp.in.jpa.repo.InStoreitemRepo;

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
public class IN1141Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InItemRepo masterRepo;
	@Autowired
	InStoreitemRepo dtlRepo;

	@Autowired
	InItemdtlsupplierRepo itemdtlsupplierRepo;

	@Autowired
	SpRepo spRepo;
	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1163Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveItem(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InItem.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InItem master = objectMapper.convertValue(masterData, InItem.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.ITEM_ID = master.ITEM_NO.toString();
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InItem.class), master.pickNo());
			request.put("ITEM_ID", master.ITEM_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItem.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InStoreitem.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public AppResponse saveItemChange(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InItem.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InItem master = objectMapper.convertValue(masterData, InItem.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InItem.class), master.pickNo());
			request.put("ITEM_ID", master.ITEM_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItem.class, masterData);
			message = "Data Updated";
		}
		
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public Map saveStoreItem(InItem master) {

		Map result = dao.saveStoreItem(master);

		return result;

	}

	@Transactional
	public String delete(Long itemNo) {
		dtlRepo.delete(itemNo);
		masterRepo.deleteById(itemNo);
		return "Data deleted of " + itemNo;
	}

}
