/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.service;

import com.pridesyserp.bi.constants.Keys;
import com.pridesyserp.bi.dao.Bi1001Dao;
import com.pridesyserp.bi.dao.ReportDAO;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 30 October 2025
 */

@Service
@RequiredArgsConstructor
public class BI1003Service {

	private static final Logger logger = LoggerFactory.getLogger(BI1003Service.class);
	private final Bi1001Dao dao;

	public boolean setSysContext(Map<String, Object> sysContext) {
		try {
			for (String key : sysContext.keySet()) {
				if (sysContext.get(key) != null) {
					dao.setSysContext(key, sysContext.get(key).toString());
				}
			}
			logger.info("SYS_CONTEXT SUCCESS");
			return true;
		} catch (Exception ex) {
			logger.error("SYS_CONTEXT ERR: " + ex.getMessage());
			return false;
		}

	}

	public static Map<String, Object> parseSysContext(String arrayStr) {
		Map<String, Object> ssContext = new HashMap<>();
		try {
			JSONArray jsonArray = new JSONArray(arrayStr);
			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject obj = jsonArray.getJSONObject(i);
				String cKey = getString(obj, "C_NAME");
				String cType = getString(obj, "C_TYPE");
				Object cVal = "";

				if (cType.equalsIgnoreCase("NUMBER")) {
					cVal = getLong(obj, "C_DEFAULT");
				} else {
					cVal = getString(obj, "C_DEFAULT");
				}

				ssContext.put(cKey, cVal);
			}

		} catch (JSONException ex) {
			throw new IllegalArgumentException("JSON Exception ", ex);
		}

		return ssContext;
	}

	public static String getString(JSONObject data, String key) {
		try {
			return data.getString(key);
		} catch (JSONException ex) {
			return "";
		}
	}

	public static Long getLong(JSONObject data, String key) {
		try {
			return Long.parseLong(data.getString(key));
		} catch (JSONException ex) {
			return 0L;
		}
	}

	public JSONObject getTemplateViewsDetailsInfo(Long userNo, Long templateNo) {
		JSONArray rows = ReportDAO.getInstance().getTemplateViewDetailInfo(templateNo, userNo);
		JSONObject result = new JSONObject();
		result.put(Keys.DATA, rows);
		result.put(Keys.META_DATA, "NULL_VALUE");
		return result;
	}

}
