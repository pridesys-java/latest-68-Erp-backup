/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1024Dao;
import com.pridesyserp.in.dto.IN1024AssetDto;
import com.pridesyserp.in.dto.IN1027AssetDto;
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
public class IN1024DaoOrcl implements IN1024Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;

	@Autowired
	public IN1024DaoOrcl(NamedParameterJdbcTemplate _db) {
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
		param01.put("P_FLAG", dtlTrn.FLAG);
		param01.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PG_IN1024_DATA_DELETE", param01);

		return result;

	}

	@Override
	public Map procDataDeleteLocation(InLocation data) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", data.TRN_NO);
		param01.put("P_ITEM_NO", data.ITEM_NO);
		param01.put("P_CURR_BU", data.CURR_BU);
		param01.put("P_QTY", data.QTY);
		param01.put("P_TRN_DATE", data.TRN_DATE);
		param01.put("P_FLAG", data.FLAG);
		param01.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PG_IN1024_DATA_DELETE", param01);

		return result;
	}

	@Override
	public Map procInsertAsset(IN1024AssetDto asset) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRND_NO", asset.TRND_NO);
		params.put("P_ASSET_ID", asset.ASSET_ID);
		params.put("P_ASSET_SL", asset.ASSET_SL);
		params.put("P_CURR_BU", asset.CURR_BU);
		params.put("P_ASSET_LIFE", asset.ASSET_LIFE);
		params.put("P_ASSET_STATUS", asset.ASSET_STATUS);
		params.put("P_BOOK_VALUE", asset.BOOK_VALUE);
		params.put("P_DESCR", asset.DESCR);
		params.put("P_SERVICE_BEGIN_DATE", asset.SERVICE_BEGIN_DATE);
		params.put("P_ITEM_NO", asset.ITEM_NO);
		params.put("P_SERIAL_NO", asset.SERIAL_NO);
		params.put("P_TRN_DATE", asset.TRN_DATE);
		params.put("P_TRN_NO", asset.TRN_NO);
		params.put("P_INIT_BOOK_VALUE", asset.INIT_BOOK_VALUE);
		params.put("P_OPENING_DEPRICIATED_VALUE", asset.OPENING_DEPRICIATED_VALUE);

		return spRepo.callProcedure(null, "PS_IN1027_INS_ASSET", params);

	}

	@Override
	public Map procUpdateAsset(IN1024AssetDto asset) {
		Map<String, Object> params = new HashMap();
		params.put("P_ASSET_NO", asset.ASSET_NO);
		params.put("P_TRND_NO", asset.TRND_NO);
		params.put("P_ASSET_ID", asset.ASSET_ID);
		params.put("P_ASSET_SL", asset.ASSET_SL);
		params.put("P_CURR_BU", asset.CURR_BU);
		params.put("P_ASSET_LIFE", asset.ASSET_LIFE);
		params.put("P_ASSET_STATUS", asset.ASSET_STATUS);
		params.put("P_BOOK_VALUE", asset.BOOK_VALUE);
		params.put("P_DESCR", asset.DESCR);
		params.put("P_SERVICE_BEGIN_DATE", asset.SERVICE_BEGIN_DATE);
		params.put("P_ITEM_NO", asset.ITEM_NO);
		params.put("P_ITEMSRL_NO", asset.ITEMSRL_NO);
		params.put("P_SERIAL_NO", asset.SERIAL_NO);
		params.put("P_UNIT_RATE", asset.UNIT_RATE);

		return spRepo.callProcedure(null, "PS_IN1027_UPD_ASSET", params);

	}

	@Override
	public Map procDeleteAsset(IN1024AssetDto asset) {

		Map<String, Object> params = new HashMap();
		params.put("P_ASSET_NO", asset.ASSET_NO);
		params.put("P_ITEMSRL_NO", asset.ITEMSRL_NO);
		return spRepo.callProcedure(null, "PS_IN1027_DEL_ASSET", params);
	}

	// QUERY12
	@Override
	public void procfabSrl3DataDelete(InItemsrl master) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", master.ITEM_NO);
		params.put("P_PATTERN", master.PATTERN);
		params.put("P_WIDTH", master.WIDTH);
		params.put("P_BATCH_NO", master.BATCH_NO);
		params.put("P_ROLE", master.ROLE);
		params.put("P_SHADE", master.BATCH_NO);
		params.put("P_SHRINKAGE", master.SHRINKAGE);
		params.put("P_FALL_POINT", master.FALL_POINT);
		params.put("P_QTY", master.QTY);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 0);
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", params);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY15
	@Override
	public void procFabSrl3DataDelete(InItemsrl master) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", master.ITEM_NO);
		params.put("P_PATTERN", master.PATTERN);
		params.put("P_WIDTH", master.WIDTH);
		params.put("P_BATCH_NO", master.BATCH_NO);
		params.put("P_ROLE", master.ROLE);
		params.put("P_SHADE", master.BATCH_NO);
		params.put("P_SHRINKAGE", master.SHRINKAGE);
		params.put("P_FALL_POINT", master.FALL_POINT);
		params.put("P_QTY", master.QTY);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 1);
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", params);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY16
	@Override
	public void procFabSrl2DataDelete(InItemsrl master) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", master.ITEM_NO);
		params.put("P_PATTERN", master.PATTERN);
		params.put("P_WIDTH", master.WIDTH);
		params.put("P_BATCH_NO", master.BATCH_NO);
		params.put("P_ROLE", master.ROLE);
		params.put("P_SHADE", master.BATCH_NO);
		params.put("P_SHRINKAGE", master.SHRINKAGE);
		params.put("P_FALL_POINT", master.FALL_POINT);
		params.put("P_QTY", master.QTY);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 1);
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", params);
		master.P_NO = ParserUtils.getLong(result, "P_NO");
	}

	// QUERY13
	@Override
	public void procfabSrl2DataDelete(InItemsrl master) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", master.ITEM_NO);
		params.put("P_PATTERN", master.PATTERN);
		params.put("P_WIDTH", master.WIDTH);
		params.put("P_BATCH_NO", master.BATCH_NO);
		params.put("P_ROLE", master.ROLE);
		params.put("P_SHADE", master.BATCH_NO);
		params.put("P_SHRINKAGE", master.SHRINKAGE);
		params.put("P_FALL_POINT", master.FALL_POINT);
		params.put("P_SOURCE_NO", master.SOURCE_NO);
		params.put("P_QTY", master.QTY);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 0);
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", params);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY17
	@Override
	public void procLocSrl1DataDelete(InLocation master) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", master.ITEM_NO);
		params.put("P_LOC_NO", master.LOC_NO);
		params.put("P_SOURCE_NO", master.SOURCE_NO);
		params.put("P_QTY", master.QTY);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 1);
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_LOCSRL0_DATA_DELETE", params);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY14
	@Override
	public void procLocSrl0DataDelete(InLocation master) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", master.ITEM_NO);
		params.put("P_LOC_NO", master.LOC_NO);
		params.put("P_SOURCE_NO", master.SOURCE_NO);
		params.put("P_QTY", master.QTY);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 0);
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_LOCSRL0_DATA_DELETE", params);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	@Override
	public Map in1024TrnPreInsert(InTrn master, Map<String, Object> request) {
		Map<String, Object> params = new HashMap<>();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_CURR_BU_NAME", request.get("CURR_BU_NAME"));
		params.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		params.put("P_CURRENCY_NO", master.CURRENCY_NO);

		Map result = spRepo.callProcedure("PG_IN1024_TRN_PRE_INSERT", params);
		return result;
	}

	@Override
	public void in1024TrnPreUpdate(InTrn master, Map<String, Object> request) {
		Map<String, Object> params = new HashMap<>();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_CURR_BU_NAME", request.get("CURR_BU_NAME"));
		params.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		params.put("P_CURRENCY_NO", master.CURRENCY_NO);

		spRepo.callProcedure("PG_IN1024_TRN_PRE_UPDATE", params);

	}

	@Override
	public Map in1024TrnDtlPreUpdate(InTrn master, Map<String, Object> data) {
		Map<String, Object> params = new HashMap<>();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ACT_UNIT_PRICE", data.get("ACT_UNIT_PRICE"));
		params.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		params.put("P_ITEM_NO", data.get("ITEM_NO"));
		params.put("P_RCV_QTY", data.get("RCV_QTY"));
		params.put("P_ITEM_NAME", data.get("ITEM_NAME"));

		return spRepo.callProcedure("PG_IN1024_TRNDTL_PRE_UPDATE", params);
	}

	@Override
	public void in1024TrnDtlPreDelete(InTrn master, Map<String, Object> data) {
		Map<String, Object> params = new HashMap<>();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", data.get("ITEM_NO"));
		params.put("P_RCV_QTY", data.get("RCV_QTY"));
		params.put("P_ITEM_NAME", data.get("ITEM_NAME"));

		spRepo.callProcedure("PG_IN1024_TRNDTL_PRE_DELETE", params);
	}

	@Override
	public void in1024comItemsrlPreUpdate(InTrn master, Map<String, Object> trnDtlData, Map<String, Object> data) {
		Map<String, Object> params = new HashMap<>();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", trnDtlData.get("ITEM_NO"));
		params.put("P_BATCH_NO", data.get("BATCH_NO"));
		params.put("P_ITEMBATCH_NO", data.get("ITEMBATCH_NO"));
		params.put("P_SOURCE_NO", trnDtlData.get("SOURCE_NO"));
		params.put("P_QTY", data.get("BATCH_QTY"));
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 1);
		params.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_ITEMSRL_PRE_UPDATE", params);
	}

	@Override
	public void in1024comItemsrlPreDelete(InTrn master, Map<String, Object> trnDtlData, Map<String, Object> data) {
		Map<String, Object> params = new HashMap<>();
		params.put("P_TRN_NO", master.TRN_NO);
		params.put("P_CURR_BU", master.CURR_BU);
		params.put("P_ITEM_NO", trnDtlData.get("ITEM_NO"));
		params.put("P_BATCH_NO", data.get("BATCH_NO"));
		params.put("P_ITEMBATCH_NO", data.get("ITEMBATCH_NO"));
		params.put("P_SOURCE_NO", trnDtlData.get("SOURCE_NO"));
		params.put("P_QTY", data.get("BATCH_QTY"));
		params.put("P_TRN_DATE", master.TRN_DATE);
		params.put("P_FLAG", 0);
		params.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_ITEMSRL_PRE_DELETE", params);
	}

}
