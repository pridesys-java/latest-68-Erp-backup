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
import com.pridesyserp.in.dao.IN1151Dao;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InItemsource;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.jpa.repo.InItemRepo;
import com.pridesyserp.in.jpa.repo.InItemsourceRepo;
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
public class IN1151Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InItemRepo masterRepo;
	@Autowired
	InStoreitemRepo dtlRepo;

	@Autowired
	InItemsourceRepo dtlSourceRepo;

	@Autowired
	SpRepo spRepo;
	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1151Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveItem(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InItem.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InItem master = objectMapper.convertValue(masterData, InItem.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InItem.class), master.pickNo());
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

		if (request.get("DTL_LIST_SOURCE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlSourceRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_SOURCE"), InItemsource.class);

			request.put("DTL_LIST_SOURCE", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public List<Map<String, Object>> saveItemSource(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlSourceRepo, masterList, InItemsource.class);
		return response;

	}

	@Transactional
	public List<Map<String, Object>> saveStoreItem(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlRepo, masterList, InStoreitem.class);
		return response;

	}

	@Transactional
	public boolean delete(Long itemNo) {
		dtlRepo.delete(itemNo);
		dtlSourceRepo.delete(itemNo);
		masterRepo.deleteById(itemNo);
		return true;
		// Item_NO
	}

	@Transactional
	public Map procStoreItem(InItem master) {

		Map result = dao.procStoreItem(master);

		return result;

	}

	@Transactional
	public Map procAssignGroupModule(InItem master) {

		Map result = dao.procAssignGroupModule(master);

		return result;

	}

	@Transactional
	public Map procGroupFlagUpdate(InItem master) {

		Map result = dao.procGroupFlagUpdate(master);

		return result;

	}

}
