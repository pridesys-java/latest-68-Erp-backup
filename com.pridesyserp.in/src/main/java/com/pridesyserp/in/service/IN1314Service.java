/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.HashBiMap;
import com.google.gson.JsonObject;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.AppUtil;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1027Dao;
import com.pridesyserp.in.dao.IN1314Dao;
import com.pridesyserp.in.dto.IN1027AssetDto;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrnLabtestEmp;
import com.pridesyserp.in.jpa.entity.InTrnQc;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InTrndtlQc;
import com.pridesyserp.in.jpa.repo.InItemsrlQcRepo;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnLabtestEmpRepo;
import com.pridesyserp.in.jpa.repo.InTrnQcRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlQcRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.pridesyserp.in.jpa.entity.InTrndtlitems;
import com.pridesyserp.in.jpa.repo.InTrndtlitemsRepo;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
//#IMPORT_SECTION#

/**
 *
 * @author LENOVO
 */
@Service
public class IN1314Service {

	@Autowired
	AuthService auth;

	@Autowired
	InTrnQcRepo masterRepo;

	@Autowired
	InTrndtlQcRepo dtlRepo;

	@Autowired
	InLocationRepo dtlLocationRepo;

	@Autowired
	InItemsrlQcRepo dtlItemsrlRepo;

	@Autowired
	InTrnLabtestEmpRepo labtestRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	SpRepo spRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1314Dao dao;

	@Autowired
	InTrndtlitemsRepo inTrndtlitemsRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public AppResponse save(Map<String, Object> request) {
		String message = "Data not changed.";

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrnQc.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrnQc master = objectMapper.convertValue(masterData, InTrnQc.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = dao.getIdfor1314(master);
			master = modelService.save(masterRepo, master);

			message = master.TRN_NO + " inserted successfully!";
			request.put(commonService.getPkName(InTrnQc.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRN_ID", master.TRN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrnQc.class, masterData);
			message = master.TRN_NO + " updated successfully!";
		}

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = saveDtls(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtlQc.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
			message = master.TRN_NO + " deleted successfully!";
		}
		return AppResponse.build(HttpStatus.OK).body(request).message(message);

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(Map<String, Object> request,
			InTrnQc master, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtlQc dtlTrn = objectMapper.convertValue(dtlData, InTrndtlQc.class);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("message", dtlTrn.TRND_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);
				data.put("message", dtlTrn.TRND_NO + " updated successfully!");
				responseList.add(data);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtlTrn.TRND_NO);
				data.put("message", dtlTrn.TRND_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

}
