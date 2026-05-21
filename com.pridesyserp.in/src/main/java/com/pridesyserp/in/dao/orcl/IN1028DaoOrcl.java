/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1028Dao;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1028DaoOrcl implements IN1028Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;

	@Autowired
	private ModelService modelService;

	@Autowired
	public IN1028DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map procDataDelete(InTrndtl dtlTrn) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", dtlTrn.TRN_NO);
		param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param01.put("P_CURR_BU", dtlTrn.CURR_BU);
		param01.put("P_QTY", dtlTrn.QTY);
		param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		param01.put("P_FLAG", dtlTrn.FLAG);// 1
		param01.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PG_IN1028_DATA_DELETE", param01);

		return result;

	}

	@Override
	public Map procItemSrlRangeStock(InTrndtl data) {

		Map<String, Object> param = new HashMap();

		param.put("P_START_NO", data.START_NO);
		param.put("P_END_NO", data.END_NO);
		param.put("P_ITEMSRL_NO", data.ITEMSRL_NO);
		param.put("P_SL_NO", data.SL_NO);
		param.put("P_ISU_ITEMSRL_NO", data.ISU_ITEMSRL_NO);
		param.put("P_DML_TYPE", data.DML_TYPE);

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_ITEMSRL_RANGE_STOCK", param);

		return result;

	}

	@Override
	public Map procgetTrnNoValidation(InTrn master) {

		Map<String, Object> param = new HashMap();
		param.put("P_OLD_TRN_NO", master.OLD_TRN_NO);
		param.put("P_NEW_TRN_NO", master.NEW_TRN_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1028_TRN_NO_VALIDATION", param);
		return result;

	}

	@Override
	public Map<String, Object> procGetStockQty(Map<String, Object> request) {

		Map<String, Object> param = new HashMap();
		param.put("P_PP_FLAG", request.get("PP_FLAG"));
		param.put("P_SRL_FLAG", request.get("SRL_FLAG"));
		param.put("P_ITEM_NO", request.get("ITEM_NO"));
		param.put("P_CURR_BU", request.get("CURR_BU"));
		param.put("P_COST_NO", request.get("COST_NO"));
		param.put("P_BATCH", request.get("BATCH"));
		param.put("P_TRN_DATE", request.get("TRN_DATE"));
		param.put("P_TRN_NO", request.get("TRN_NO"));
		param.put("P_SOURCE_NO", request.get("SOURCE_NO"));
		param.put("P_SOURCE_REQUIRED", request.get("SOURCE_REQUIRED"));

		Map result = spRepo.callProcedure("PG_IN_COMM_SOURCE_STOCK_QTY", param);

		request.put("STOCK_LIMIT", ParserUtils.getDouble(result, "P_STOCK_QTY"));
		request.put("STOCK_LIMIT_COLOR", ParserUtils.getString(result, "P_COLOR"));
		request.put("SOURCE_STOCK_QTY", ParserUtils.getDouble(result, "P_SOURCE_STOCK_QTY"));
		request.put("GROUP_STOCK_QTY", ParserUtils.getLong(result, "P_GROUP_STOCK_QTY"));

		return request;
	}

	@Override
	public Map procGetBatchInfo(InTrn master) {

		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", master.ITEM_NO);
		param.put("P_SRL_RANGE_FLAG", master.SRL_RANGE_FLAG);
		param.put("P_SRL_FLAG", master.SRL_FLAG);
		param.put("P_COST_PP_FLAG", master.COST_PP_FLAG);
		param.put("P_SOURCE_NO", master.SOURCE_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1028_LOV_BATCH_INFO", param);
		return result;

	}

	@Override
	public Map procUpdateGatePassFlag(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();

		param.put("P_TRN_NO", Long.parseLong(data.get("TRN_NO").toString()));
		param.put("P_GATE_PASS_FLAG", Long.parseLong(data.get("GATE_PASS_FLAG").toString()));

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_GATE_PASS_FLAG", param);
		return result;
	}

	@Override
	public void procReqSettlement(Map<String, Object> data) {

		Map<String, Object> param = new HashMap();

		param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
		param.put("P_SETTLEMENT_FLAG", Long.parseLong(data.get("SETTLEMENT_FLAG").toString()));

		spRepo.callProcedure(null, "PS_IN1028_REQ_SETTLEMENT", param);
	}

	@Override
	public Map procDfaultLocQtySave(Long TRN_NO) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", TRN_NO);

		Map result = spRepo.callProcedure(null, "PS_IN1028_DEFAULT_LOC_QTY_SAVE", param);
		return result;
	}

	@Override
	public Map in1028TrndtlPreInsert(InTrn master, InTrndtl dtl, Map<String, Object> dtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_REQDTL_NO", dtl.REQDTL_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_trn_no", master.TRN_NO);
		param.put("P_curr_bu", master.CURR_BU);
		param.put("P_item_name", dtlData.get("ITEM_NAME"));
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_STOCK_QTY", dtlData.get("STOCK_QTY"));
		param.put("P_REQ_LIMIT", dtlData.get("REQ_LIMIT"));

		Map result = spRepo.callProcedure("PG_IN1028_TRNDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map in1028TrndtlPreUpdate(InTrn master, InTrndtl dtl, Map<String, Object> dtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_REQDTL_NO", dtl.REQDTL_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_trn_no", master.TRN_NO);
		param.put("P_curr_bu", master.CURR_BU);
		param.put("P_item_name", dtlData.get("ITEM_NAME"));
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_STOCK_QTY", dtlData.get("STOCK_QTY"));
		param.put("P_REQ_LIMIT", dtlData.get("REQ_LIMIT"));

		Map result = spRepo.callProcedure("PG_IN1028_TRNDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public void in1028TrndtlPreDelete(InTrn master, InTrndtl dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);

		spRepo.callProcedure("PG_IN1028_TRNDTL_PRE_DELETE", param);
	}

}
