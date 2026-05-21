/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.bi.constants.Keys;
import com.pridesyserp.bi.dao.CommonDAO;
import com.pridesyserp.bi.dao.ReportDAO;
import com.pridesyserp.bi.jpa.entity.BiUserGrantobj;
import com.pridesyserp.bi.jpa.repo.BiUserGrantobjRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import javax.transaction.Transactional;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 27 October 2025
 */

@Service
@RequiredArgsConstructor
public class BI1004Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final BiUserGrantobjRepo masterRepo;

	@Transactional
	public Map<String, Object> saveBiUserGrantobj(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, BiUserGrantobj.class);
		ObjectMapper objectMapper = new ObjectMapper();
		BiUserGrantobj master = objectMapper.convertValue(masterData, BiUserGrantobj.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(BiUserGrantobj.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), BiUserGrantobj.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public JSONObject getSourcInfoPrivilege(Map<String, Object> data) {
		String userNo = data.get("USER_NO") != null ? data.get("USER_NO").toString() : "";
		JSONArray rows = ReportDAO.getInstance().getSourcInfoPrivilege(userNo);
		JSONObject result = new JSONObject();
		try {
			result.put(Keys.DATA, rows);
			result.put(Keys.META_DATA, CommonDAO.getInstance().getMenuPath("BI_1004"));
		} catch (Exception ex) {
			throw new IllegalArgumentException(ex.getMessage());
		}
		return result;
	}

	public JSONObject getTemplateListBySourceId(Map<String, Object> data) {
		String sourceId = data.get("SOURCE_ID") != null ? data.get("SOURCE_ID").toString() : "";

		JSONArray rows = ReportDAO.getInstance().getTemplateListBySource(sourceId);
		JSONObject result = new JSONObject();
		try {
			result.put(Keys.DATA, rows);
			result.put(Keys.META_DATA, "");
		} catch (Exception ex) {
			throw new IllegalArgumentException(ex.getMessage());
		}

		return null;
	}

	public JSONObject removeSourceById(Map<String, Object> request) {
		String sourceNo = request.get("SOURCE_NO") != null ? request.get("SOURCE_NO").toString() : "";
		String userNo = request.get("USER_NO") != null ? request.get("USER_NO").toString() : "";

		String mesg = "Source deleted successfully.";
		String data = "01";
		JSONArray templateRows = ReportDAO.getInstance().getTemplateListBySource(sourceNo);
		if (templateRows.length() > 0) {
			data = "00";
			mesg = "Source using by templates.";
		} else {
			JSONObject rows = ReportDAO.getInstance().removeSourceById(sourceNo, userNo);
		}

		JSONObject result = new JSONObject();
		try {

			result.put(Keys.DATA, data);
			result.put(Keys.MESSAGE, mesg);
			result.put(Keys.META_DATA, "");

			return result;
		} catch (Exception ex) {
			throw new IllegalArgumentException();
		}
	}

}
