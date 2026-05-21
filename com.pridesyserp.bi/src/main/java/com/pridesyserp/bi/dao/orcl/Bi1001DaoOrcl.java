/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.dao.orcl;

import com.pridesyserp.bi.dao.Bi1001Dao;
import com.pridesyserp.core.dao.SpRepo;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 27 October 2025
 */

@Repository
@RequiredArgsConstructor
public class Bi1001DaoOrcl implements Bi1001Dao {

	private final SpRepo spRepo;

	@Override
	public boolean setSysContext(String key, String value) {
		Map<String, Object> param = new HashMap<>();
		param.put("in_name", key);
		param.put("in_value", value);

		try {
			spRepo.callProcedure("K_VPD_CONTEXT", "SET_CONTEXT", param);
			return true;
		} catch (Exception e) {
			throw new IllegalArgumentException(e.getMessage());
		}
	}

	@Override
	public Map getReportTemplate(String userNo, String templateNO) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_USER_NO", userNo != null ? Long.parseLong(userNo) : 0L);
		param.put("P_TEMPLATE_NO", templateNO != null ? Long.parseLong(templateNO) : 0L);

		Map result = spRepo.callFunctionMap("FG_BI1001_REPORT_SHARE_TEMPLATE", param);
		return result;
	}

	@Override
	public Map getMenuPath(String subMenu) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUBMENU_ID", subMenu);

		Map result = spRepo.callFunctionMap("FG_COMMON_MENUPATH", param);
		return result;
	}

}
