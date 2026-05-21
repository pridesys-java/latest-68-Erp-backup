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
import com.pridesyserp.in.dao.IN1160Dao;
import com.pridesyserp.in.jpa.entity.InItemcost;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import com.pridesyserp.in.jpa.entity.InWoterm;
import com.pridesyserp.in.jpa.entity.InWotermSetup;
import com.pridesyserp.in.jpa.entity.InWotermTemplate;
import com.pridesyserp.in.jpa.entity.InWotermTemplatedtl;
import com.pridesyserp.in.jpa.repo.InItemcostRepo;
import com.pridesyserp.in.jpa.repo.InWoapprovalRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderdtlRepo;
import com.pridesyserp.in.jpa.repo.InWotermRepo;
import com.pridesyserp.in.jpa.repo.InWotermSetupRepo;
import com.pridesyserp.in.jpa.repo.InWotermTemplateRepo;
import com.pridesyserp.in.jpa.repo.InWotermTemplatedtlRepo;

import java.util.ArrayList;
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
public class IN1160Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InWorkorderRepo masterRepo;
	@Autowired
	InWorkorderdtlRepo dtlRepo;

	@Autowired
	InWotermRepo woTermRepo;

	@Autowired
	InItemcostRepo dtlItemcostRepo;

	@Autowired
	InWoapprovalRepo approvalRepo;

	@Autowired
	InWotermTemplateRepo wotermTemplateRepo;
	@Autowired
	InWotermTemplatedtlRepo wotermTemplateDtlRepo;

	@Autowired
	InWotermSetupRepo wotermSetupRepo;

	@Autowired
	IN1160Dao dao;

	@Autowired
	KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse saveInWorkorder(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InWorkorder.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InWorkorder master = objectMapper.convertValue(masterData, InWorkorder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.WO_ID = keyDao.getId("IN_WORKORDER", "WO_ID", master.SUPPLIER_NO, null, null, master.WO_TYPE,
					master.WO_DATE, null, null);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InWorkorder.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("WO_ID", master.WO_ID);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWorkorder.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InWorkorderdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_LIST_ITEM_COST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlItemcostRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_COST"), InItemcost.class);

			request.put("DTL_LIST_ITEM_COST", dtlList);
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InWorkorder master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InWorkorderdtl dtl = objectMapper.convertValue(dtlData, InWorkorderdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.WO_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);
				dao.procPostInsertWoDtl(dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("WO_NO", dtl.WO_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				dao.procPostUpdateWoDtl(dtl);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveInWotermSetup(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(wotermSetupRepo, masterList, InWotermSetup.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInWoterm(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(woTermRepo, masterList, InWoterm.class);
		return response;
	}

	@Transactional
	public boolean deleteWorkOrder(Long woNo) {
		woTermRepo.deleteByWo(woNo);
		dtlItemcostRepo.deleteByWo(woNo);
		dtlRepo.delete(woNo);
		masterRepo.deleteById(woNo);
		return true;
		// WO_NO

	}

	@Transactional
	public AppResponse saveInWotermTemplate(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InWotermTemplate.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InWotermTemplate master = objectMapper.convertValue(masterData, InWotermTemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(wotermTemplateRepo, master);

			request.put(commonService.getPkName(InWotermTemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWotermTemplate.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(wotermTemplateDtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InWotermTemplatedtl.class);

			request.put("DTL_LIST", dtlList);
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public boolean deleteWoTermTemplate(Long templateNo) {
		wotermTemplateDtlRepo.delete(templateNo);
		wotermTemplateRepo.deleteById(templateNo);
		return true;
		// TEMPLATE_NO

	}

	@Transactional
	public boolean deleteByWo(Long woNo) {
		woTermRepo.deleteByWo(woNo);

		return true;
		// WO_NO

	}
}
