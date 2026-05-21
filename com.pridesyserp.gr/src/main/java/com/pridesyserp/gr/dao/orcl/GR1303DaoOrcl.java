/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1303Dao;
import com.pridesyserp.gr.jpa.entity.GrOrder;

import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 7th April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1303DaoOrcl implements GR1303Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public void gr1303OrderColorSizeUpdate(Map<String, Object> request) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_ORDER_NO", request.get("ORDER_NO"));
		param.put("P_ORDERDTL_NO", request.get("ORDERDTL_NO"));

		spRepo.callProcedure("PS_GR1303_ORDERCOLORSIZE_UPDATE", param);
	}

	@Override
	public Map gr1303AutoOurRefGenerate(Map<String, Object> request, GrOrder master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_OUR_REF", request.get("OUR_REF_NO_D"));
		param.put("P_OUR_REF_NO", master.OUR_REF_NO);
		param.put("P_YEAR", master.YEAR);
		param.put("P_BUYER_NO", master.BUYER_NO);
		param.put("P_BUYERSTYLE_NO", master.BUYERSTYLE_NO);
		param.put("P_GMT_ITEM_NO", master.GMT_ITEM_NO);
		param.put("P_TOP_BOTTOM", master.TOP_BOTTOM);
		param.put("P_MERCHAN_USER_NO", master.MERCHAN_USER_NO);
		param.put("P_BUYERSEASON_NO", master.BUYERSEASON_NO);
		param.put("P_ORDER_DATE", master.ORDER_DATE);
		param.put("P_FIRST_DEL_DATE", master.FIRST_DEL_DATE);
		param.put("P_ORDER_SOURCE_TYPE", master.ORDER_SOURCE_TYPE);

		Map result = spRepo.callProcedure("PS_GR1303_AUTO_OUR_REF_GENERATE", param);
		return result;
	}

}
