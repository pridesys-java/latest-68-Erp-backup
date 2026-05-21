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
import com.pridesyserp.sl.dao.SL1076Dao;
import com.pridesyserp.sl.jpa.entity.SlBillcollection;
import com.pridesyserp.sl.jpa.entity.SlBillcollectionDist;
import com.pridesyserp.sl.jpa.entity.SlBillcollectionDtl;
import com.pridesyserp.sl.jpa.repo.SlBillcollectionDistRepo;
import com.pridesyserp.sl.jpa.repo.SlBillcollectionDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlBillcollectionRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * Sales Invoice Collection(SL_1076)
 */
@Service
public class SL1076Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SlBillcollectionRepo masterRepo;

	@Autowired
	SlBillcollectionDtlRepo dtlRepo;

	@Autowired
	SlBillcollectionDistRepo dtlDistRepo;

	@Autowired
	SL1076Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveBillCollection(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlBillcollection.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlBillcollectionDtl.class));
		}
		if (request.get("DTL_LIST_DIST") != null) {
			masterData.put("DTL_LIST_DIST", modelService.getDtlList(request, "DTL_LIST_DIST", SlBillcollectionDist.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlBillcollection master = objectMapper.convertValue(masterData, SlBillcollection.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlBillcollection.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlBillcollection.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlBillcollectionDtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.DTL_LIST_DIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlDistRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_DIST"), SlBillcollectionDist.class);

			request.put("DTL_LIST_DIST", dtlList);

		}

		return request;
	}

	@Transactional
	public boolean delete(Long collNo) {
		dtlRepo.delete(collNo);
		dtlDistRepo.delete(collNo);
		masterRepo.deleteById(collNo);
		return true;
		// COLL_NO
	}

	@Transactional
	public Map savePostVoucher(SlBillcollection master) {

		Map result = dao.savePostVoucher(master);
		return result;

	}
}
