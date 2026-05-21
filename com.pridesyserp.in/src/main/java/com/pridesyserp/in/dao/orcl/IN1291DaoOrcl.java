/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1291Dao;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class IN1291DaoOrcl implements IN1291Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public Map<String, Object> procGetStockQty(Map<String, Object> request) {

		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", request.get("TRN_NO"));
		param.put("P_TRN_DATE", request.get("TRN_DATE"));
		param.put("P_PROGRAM_NO", request.get("PROGRAM_NO"));
		param.put("P_CURR_BU", request.get("CURR_BU"));
		param.put("P_ITEM_NO", request.get("ITEM_NO"));
		param.put("P_SOURCE_NO", request.get("SOURCE_NO"));
		param.put("P_SOURCE_REQUIRED", request.get("SOURCE_REQUIRED"));
		param.put("P_PP_FLAG", request.get("PP_FLAG"));
		param.put("P_SRL_FLAG", request.get("SRL_FLAG"));
		param.put("P_COST_NO", request.get("COST_NO"));
		param.put("P_COST_NAME", request.get("COST_NAME"));

		Map result = spRepo.callFunctionMap("FG_IN1291_STOCK_QTY", param);

		request.put("REQ_QTY", ParserUtils.getDouble(result, "REQ_QTY"));
		request.put("REQ_LIMIT", ParserUtils.getString(result, "REQ_LIMIT"));
		request.put("STOCK_QTY", ParserUtils.getDouble(result, "STOCK_QTY"));

		return request;
	}

	@Override
	public InTrn inTrnPreInsert(Map<String, Object> request, InTrn master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_CURR_BU_NAME", request.get("CURR_BU_NAME"));
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_TRN_BU", master.TRN_BU);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_COST_NO", master.COST_NO);
		param.put("P_TRN_ID", master.TRN_ID);

		Map result = spRepo.callProcedure("PG_IN1291_TRN_PRE_INSERT", param);
		master.TRN_ID = result.get("P_OUT_TRN_ID") != null ? result.get("P_OUT_TRN_ID").toString() : null;
		master.ISSUED_FLAG = result.get("P_OUT_ISSUED_FLAG") != null
				? Long.parseLong(result.get("P_OUT_ISSUED_FLAG").toString())
				: null;

		return master;
	}

	@Override
	public InTrn inTrnPreUpdate(Map<String, Object> request, InTrn master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_CURR_BU_NAME", request.get("CURR_BU_NAME"));
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_TRN_BU", master.TRN_BU);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_COST_NO", master.COST_NO);

		Map result = spRepo.callProcedure("PG_IN1291_TRN_PRE_UPDATE", param);

		return master;
	}

	@Override
	public InTrndtl inTrndtlPreInsert(InTrn master, Map<String, Object> data, InTrndtl dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_STOCK_QTY", data.get("STOCK_QTY"));
		param.put("P_item_name", data.get("ITEM_NAME"));
		param.put("P_REQ_NO", data.get("REQ_NO"));
		param.put("P_REQ_LIMIT", data.get("REQ_LIMIT")); 

		Map result = spRepo.callProcedure("PG_IN1291_TRNDTL_PRE_INSERT", param);
		dtl.ISU_QTY = result.get("P_OUT_ISU_QTY") != null ? Double.parseDouble(result.get("P_OUT_ISU_QTY").toString())
				: null;

		return dtl;
	}

	@Override
	public InTrndtl inTrndtlPreUpdate(InTrn master, Map<String, Object> data, InTrndtl dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_STOCK_QTY", data.get("STOCK_QTY"));
		param.put("P_ITEM_NAME", data.get("ITEM_NAME"));
		param.put("P_REQ_NO", data.get("REQ_NO"));
		param.put("P_REQ_LIMIT", data.get("REQ_LIMIT")); 
		param.put("P_TRND_NO", dtl.TRND_NO);

		Map result = spRepo.callProcedure("PG_IN1291_TRNDTL_PRE_UPDATE", param);
		dtl.ISU_QTY = result.get("P_OUT_ISU_QTY") != null ? Double.parseDouble(result.get("P_OUT_ISU_QTY").toString())
				: null;

		return dtl;
	}

	@Override
	public InTrndtl inTrndtlPreDelete(InTrn master, Map<String, Object> data, InTrndtl dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_ITEM_NAME", data.get("ITEM_NAME"));

		Map result = spRepo.callProcedure("PG_IN1291_TRNDTL_PRE_DELETE", param);

		return dtl;
	}

}
