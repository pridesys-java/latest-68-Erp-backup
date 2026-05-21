/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.INCommonDao;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import org.apache.http.auth.AuthScheme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 07 September 2025
 */

@Repository
@RequiredArgsConstructor
public class INCommonDaoOrcl implements INCommonDao {

	private final AuthService auth;
	private final SpRepo spRepo;

	@Override
	public Map itemStockQty(Map<String, Object> param) {

		param.put("P_ITEM_NO", param.get("ITEM_NO"));
		param.put("P_BU_NO", param.get("BU_NO"));
		param.put("P_CLS_DATE", param.get("CLS_DATE"));
		param.put("P_SOURCE_REQUIRED", param.get("SOURCE_REQUIRED"));
		param.put("P_TRN_NO", param.get("TRN_NO"));

		Map result = spRepo.callFunctionMap("FG_IN_COMM_ITEM_STOCK_QTY", param);

		param.put("OWN_ITEM_STOCK", result.get("OWN_ITEM_STOCK"));
		param.put("SOURCE_STOCK_QTY", result.get("SOURCE_STOCK_QTY"));
		param.put("GROUP_STOCK_QTY", result.get("GROUP_STOCK_QTY"));

		return param;
	}

}
