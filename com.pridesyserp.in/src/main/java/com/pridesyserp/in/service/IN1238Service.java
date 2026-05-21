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
import com.pridesyserp.in.dao.IN1238Dao;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InItemLoad;
import com.pridesyserp.in.jpa.entity.InItemLoaddtl;
import com.pridesyserp.in.jpa.repo.InItemLoadRepo;
import com.pridesyserp.in.jpa.repo.InItemLoaddtlRepo;
import com.pridesyserp.in.jpa.repo.InItemRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
public class IN1238Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	InItemLoadRepo masterRepo;
	@Autowired
	InItemLoaddtlRepo dtlRepo;

	@Autowired
	InItemRepo itemRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1238Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveItemLoad(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InItemLoad.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InItemLoad master = objectMapper.convertValue(masterData, InItemLoad.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.LOAD_ID = dao.getIn1238Id(request);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InItemLoad.class), master.pickNo());
			request.put("LOAD_ID", master.LOAD_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItemLoad.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InItemLoaddtl.class);

			request.put("DTL_LIST", dtlList);
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InItemLoad master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemLoaddtl dtl = objectMapper.convertValue(dtlData, InItemLoaddtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.LOAD_NO = master.LOAD_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				Map result = dao.loadDtlPreInsert(data);
				dtl.ITEM_NO = result.get("ITEM_NO") != null ? Long.parseLong(result.get("ITEM_NO").toString()) : null;
				dtl.UOM_NO = result.get("UOM_NO") != null ? Long.parseLong(result.get("UOM_NO").toString()) : null;
				dtl.ALREADY_EXISTS_FLAG = result.get("ALREADY_EXISTS_FLAG") != null ? Long.parseLong(result.get("ALREADY_EXISTS_FLAG").toString()) : null;
				dtl.GROUP_ITEM_NO = result.get("GROUP_ITEM_NO") != null
						? Long.parseLong(result.get("GROUP_ITEM_NO").toString())
						: null;

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("ITEM_NO", dtl.ITEM_NO);
				data.put("UOM_NO", dtl.UOM_NO);
				data.put("GROUP_ITEM_NO", dtl.GROUP_ITEM_NO);
				data.put("message", dtl.LOAD_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Map result = dao.loadDtlPreUpdate(data);
				dtl.ITEM_NO = result.get("ITEM_NO") != null ? Long.parseLong(result.get("ITEM_NO").toString()) : null;
				dtl.UOM_NO = result.get("UOM_NO") != null ? Long.parseLong(result.get("UOM_NO").toString()) : null;
				dtl.GROUP_ITEM_NO = result.get("GROUP_ITEM_NO") != null
						? Long.parseLong(result.get("GROUP_ITEM_NO").toString())
						: null;

				dtlData.put("ITEM_NO", dtl.ITEM_NO);
				dtlData.put("UOM_NO", dtl.UOM_NO);
				dtlData.put("GROUP_ITEM_NO", dtl.GROUP_ITEM_NO);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				data.put("message", dtl.LOAD_NO + " updated successfully!");
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.LOADDTL_NO);
				data.put("message", dtl.LOAD_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long loadNo) {
		// dtlRepo.delete(loadNo);
		masterRepo.deleteById(loadNo);
		return true;
		// LOAD_NO
	}

}
