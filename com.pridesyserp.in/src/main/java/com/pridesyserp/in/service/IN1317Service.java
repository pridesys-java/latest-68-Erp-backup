package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1317Dao;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.in.jpa.entity.InTrnadj;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InTrndtladj;
import com.pridesyserp.in.jpa.repo.IcTrnadjRepo;
import com.pridesyserp.in.jpa.repo.IcTrndtladjRepo;

import java.util.List;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class IN1317Service {

	@Autowired
	ModelService modelService;

	@Autowired
	IcTrnadjRepo icTrnadjRepo;

	@Autowired
	IcTrndtladjRepo icTrndtladjRepo;

	@Autowired
	private IN1317Dao in1317Dao;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> inTrnadjSingle(Map<String, Object> request) {
		String message = "Data not changed.";

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrnadj.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrnadj master = objectMapper.convertValue(masterData, InTrnadj.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRNADJ_ID = keyDao.getId("IN_TRNADJ", "TRNADJ_ID", null, master.TRNADJ_DATE, null, null);
			master = modelService.save(icTrnadjRepo, master);

			request.put(commonService.getPkName(InTrnadj.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("TRNADJ_ID", master.TRNADJ_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrnadj.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(icTrndtladjRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtladj.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			icTrnadjRepo.deleteById(master.pickNo());
		}
		return request;

	}

	@Transactional
	public AppResponse removeDtl(InTrndtladj data) {

		long TRNDTLADJ_NO = data.TRNDTLADJ_NO;

		return in1317Dao.removeDtl(TRNDTLADJ_NO);
	}

	@Transactional
	public AppResponse removeMaster(InTrnadj data) {

		long inTrnadjNo = data.TRNADJ_NO;

		return in1317Dao.removeMaster(inTrnadjNo);
	}

	// #API_SECTION#
}
