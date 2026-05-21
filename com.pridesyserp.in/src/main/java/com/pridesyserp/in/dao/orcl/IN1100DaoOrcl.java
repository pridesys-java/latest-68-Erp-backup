/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1100Dao;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class IN1100DaoOrcl implements IN1100Dao {
	private final SpRepo spRepo;

	@Override
	public Map procDataDelete(InTrndtl dtlTrn) {

		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", dtlTrn.TRN_NO);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_CURR_BU", dtlTrn.CURR_BU);
		param.put("P_QTY", dtlTrn.QTY);
		param.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		param.put("P_FLAG", dtlTrn.FLAG);
		param.put("P_IR_FLAG", "I");

		Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param);

		return result;

	}

	@Override
	public void postInsert(InTrndtl dtlTrn) {

		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		param.put("P_TRN_NO", dtlTrn.TRN_NO);
		param.put("P_CURR_BU", dtlTrn.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_SRL_FLAG", dtlTrn.SRL_FLAG);
		param.put("P_BATCH_ISSUE_TYPE", dtlTrn.BATCH_ISSUE_TYPE);
		param.put("P_ISU_QTY", dtlTrn.ISU_QTY);
		param.put("P_TRND_NO", dtlTrn.TRND_NO);

		spRepo.callProcedure(null, "PS_IN1100_TRNDTL_POST_INSERT", param);

	}

	@Override
	public Map procGetStockQty(InTrndtl data) {

		Map<String, Object> param = new HashMap();

		param.put("P_PP_FLAG", data.PP_FLAG);
		param.put("P_SRL_FLAG", data.SRL_FLAG);
		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_CURR_BU", data.CURR_BU);

		param.put("P_COST_NO", data.COST_NO);
		param.put("P_BATCH", data.BATCH);
		param.put("P_TRN_DATE", data.TRN_DATE);
		param.put("P_TRN_NO", data.TRN_NO);

		param.put("P_SOURCE_NO", data.SOURCE_NO);
		param.put("P_SOURCE_REQUIRED", data.SOURCE_REQUIRED);

		Map result = spRepo.callProcedure(null, "PG_IN_COMM_GET_STOCK_QTY", param);

		return result;

	}

}