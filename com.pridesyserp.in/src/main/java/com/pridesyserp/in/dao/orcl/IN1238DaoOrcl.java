/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1238Dao;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 15 September 2025
 */

@Repository
@RequiredArgsConstructor
public class IN1238DaoOrcl implements IN1238Dao {

	private final SpRepo spRepo;

	@Override
	public String getIn1238Id(Map<String, Object> request) {
		Map<String, Object> param = new HashMap();
		String result = spRepo.callFunctionString("FG_IN1238_GENERATE_ID", param);

		return result;
	}

	@Override
	public Map loadDtlPreInsert(Map<String, Object> request) {
		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NAME", request.get("ITEM_NAME"));
		param.put("P_ITEM_NO", request.get("ITEM_NO"));
		param.put("P_GROUP_ITEM_NAME", request.get("GROUP_ITEM_NAME"));
		param.put("P_UOM_NAME", request.get("UOM_NAME"));
		param.put("P_UOM", request.get("UOM"));

		Map result = spRepo.callFunctionMap("FG_IN1238_LOADDTL_PRE_INSERT", param);

		return result;
	}

	@Override
	public Map loadDtlPreUpdate(Map<String, Object> request) {
		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NAME", request.get("ITEM_NAME"));
		param.put("P_ITEM_NO", request.get("ITEM_NO"));
		param.put("P_GROUP_ITEM_NAME", request.get("GROUP_ITEM_NAME"));
		param.put("P_UOM_NAME", request.get("UOM_NAME"));
		param.put("P_UOM", request.get("UOM"));

		Map result = spRepo.callProcedure("FG_IN1238_LOADDTL_PRE_UPDATE", param);

		return result;
	}

}
