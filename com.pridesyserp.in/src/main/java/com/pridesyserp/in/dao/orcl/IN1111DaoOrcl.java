/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1111Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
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
public class IN1111DaoOrcl implements IN1111Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1111DaoOrcl(NamedParameterJdbcTemplate _db) {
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

		Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param01);

		return result;

	}

	@Override
	public Map procPreDataDelete(InTrndtl dtlTrn) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRND_NO", dtlTrn.TRND_NO);
		param01.put("P_TRN_NO", dtlTrn.TRN_NO);
		param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param01.put("P_DISCOUNT_TOTAL", dtlTrn.DISCOUNT_TOTAL);
		param01.put("P_GRAND_TOTAL", dtlTrn.GRAND_TOTAL);
		param01.put("P_SALES_TOTAL", dtlTrn.SALES_TOTAL);
		param01.put("P_ROUND_DIFF", dtlTrn.ROUND_DIFF);
		param01.put("P_DISCOUNT_INVOICE", dtlTrn.DISCOUNT_INVOICE);
		param01.put("P_DISCOUNT_ITEM", dtlTrn.DISCOUNT_ITEM);

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_PRE_DELETE_TRNDTL", param01);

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

	public Map procGetStockQty(InTrndtl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_PP_FLAG", master.PP_FLAG);
		param01.put("P_SRL_FLAG", master.SRL_FLAG);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_COST_NO", master.COST_NO);
		param01.put("P_BATCH", master.BATCH);

		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_SOURCE_NO", master.SOURCE_NO);
		param01.put("P_SOURCE_REQUIRED", master.SOURCE_REQUIRED);

		Map result = spRepo.callProcedure(null, "PG_IN1111_SOURCE_STOCK_QTY", param01);

		return result;
	}

	@Override
	public void inTrnPreInsert(Map<String, Object> masterData) {
		Map<String, Object> param = new HashMap();
		param.put("P_CURR_BU", masterData.get("CURR_BU"));
		param.put("P_TRN_DATE", masterData.get("TRN_DATE"));
		param.put("P_CUSTOMER_NO", masterData.get("CUSTOMER_NO"));
		param.put("P_SUPPLIER_NO", masterData.get("SUPPLIER_NO"));
		param.put("P_CURR_BU_NAME", masterData.get("CURR_BU_NAME"));
		param.put("P_LO_FLAG", masterData.get("LO_FLAG"));
		param.put("P_LO_NO", masterData.get("LO_NO"));
		param.put("P_ITEM_LIST_TYPE", masterData.get("ITEM_LIST_TYPE"));

		spRepo.callProcedure("PG_IN1111_PRE_INSERT_TRN", param);

	}

	@Override
	public void inTrnPreDelete(InTrn master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);

		spRepo.callProcedure("PG_IN1111_PRE_DELETE_TRN", param);
	}

	@Override
	public void inTrndtlPreInsert(InTrn master, Map<String, Object> trndtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_ITEM_NO", trndtlData.get("ITEM_NO"));
		param.put("P_ISU_QTY", trndtlData.get("ISU_QTY"));
		param.put("P_SALE_PRICE", trndtlData.get("SALE_PRICE"));
		param.put("P_POST_FLAG", trndtlData.get("POST_FLAG"));

		spRepo.callProcedure("PG_IN1111_PRE_INSERT_TRNDTL", param);
	}

	@Override
	public void inTrndtlPreUpdate(InTrn master, Map<String, Object> inTrndtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRN_DATE", master.TRN_DATE);

		param.put("P_ITEM_NO", inTrndtlData.get("ITEM_NO"));
		param.put("P_ISU_QTY", inTrndtlData.get("ISU_QTY"));
		param.put("P_SALE_PRICE", inTrndtlData.get("SALE_PRICE"));
		param.put("P_POST_FLAG", inTrndtlData.get("POST_FLAG"));

		spRepo.callProcedure("PG_IN1111_PRE_UPDATE_TRNDTL", param);
	}

	@Override
	public void inTrndtlPreDelete(InTrn master, Map<String, Object> trndtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_ITEM_NO", trndtlData.get("ITEM_NO"));
		param.put("P_DISCOUNT_TOTAL", trndtlData.get("DISCOUNT_TOTAL"));
		param.put("P_GRAND_TOTAL", trndtlData.get("GRAND_TOTAL"));
		param.put("P_SALES_TOTAL", trndtlData.get("SALES_TOTAL"));
		param.put("P_DISCOUNT_ITEM", trndtlData.get("DISCOUNT_ITEM"));
		param.put("P_DISCOUNT_INVOICE", trndtlData.get("DISCOUNT_INVOICE"));
		param.put("P_ROUND_DIFF", trndtlData.get("ROUND_DIFF"));

		spRepo.callProcedure("PG_IN1111_PRE_DELETE_TRNDTL", param);
	}

	@Override
	public void inItemSrlPreDelete(Map<String, Object> trndtlData, Map<String, Object> srlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_ITEMSRL_NO", srlData.get("ITEMSRL_NO"));
		param.put("P_SERIAL_NO", srlData.get("SERIAL_NO"));
		param.put("P_ITEM_NO", srlData.get("ITEM_NO"));
		param.put("P_TRN_NO", trndtlData.get("TRN_NO"));
		param.put("P_SRL_RANGE_FLAG", srlData.get("SRL_RANGE_FLAG"));

		spRepo.callProcedure("PG_IN1111_PRE_DELETE_ITEMSRL", param);
	}

	@Override
	public void inLocationPreDelete(Map<String, Object> trndtlData, Map<String, Object> locData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_LOCATION_NO", locData.get("LOCATION_NO"));
		param.put("P_ITEM_NO", locData.get("ITEM_NO"));
		param.put("P_TRN_NO", trndtlData.get("TRN_NO"));

		spRepo.callProcedure("PG_IN1111_PRE_DELETE_LOCATION", param);
	}

}
