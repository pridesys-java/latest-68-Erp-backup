/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.sl.dao.SL1004Dao;

import com.pridesyserp.sl.jpa.entity.SlReturn;
import com.pridesyserp.sl.jpa.entity.SlReturndtl;
import com.pridesyserp.sl.jpa.repo.SlReturnRepo;
import com.pridesyserp.sl.jpa.repo.SlReturndtlRepo;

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
public class SL1004Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlReturnRepo masterRepo;
	@Autowired
	SlReturndtlRepo dtlRepo;

	@Autowired
	SpRepo spRepo;
	@Autowired
	SL1004Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSlReturn(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlReturn.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlReturndtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlReturn master = objectMapper.convertValue(masterData, SlReturn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlReturn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlReturn.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlReturndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		Map result = dao.procPostDatabaseCommit(master);
		master.OUT_STAT = ParserUtils.getLong(result, "P_OUT_STAT");

		return request;
	}

	@Transactional
	public Map savePost(SlReturn slreturn) {

		Map result = dao.savePost(slreturn);
		return result;

	}

	@Transactional
	public Map delete(SlReturn master) {
		dtlRepo.deleteDetail(master.SR_NO);

		if (master.SL_NO != null) {
			dtlRepo.deleteTran(master.SR_NO, master.SL_NO);
		}

		masterRepo.deleteById(master.SR_NO);
		Map result = dao.procPostDatabaseCommit(master);//

		return result;
	}

	// 04
	@Transactional
	public Map procAfterSave(SlReturn master) {

		Map result = dao.procPostDatabaseCommit(master);

		return result;

	}

}
