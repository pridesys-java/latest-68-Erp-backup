/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1027Dao;
import com.pridesyserp.in.dto.IN1027AssetDto;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Date;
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
public class IN1027DaoOrcl implements IN1027Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1027DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public void procCreatewoByPreq(InTrn master) {

		Map<String, Object> params = new HashMap();
		params.put("P_PUR_CON_NO", master.PUR_CON_NO);
		params.put("P_WO_NO_AV", master.WO_NO_AV);
		params.put("P_PREQ_NO", master.PREQ_NO);
		params.put("P_SUPPOFFER_NO", master.SUPPOFFER_NO);
		params.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
		params.put("P_BU_NO", master.CURR_BU);
		params.put("P_APPROVE_BY", auth.getUserNo());
		params.put("P_CREATOR", auth.getUserNo());
		params.put("P_WO_TYPE", master.WO_TYPE);
		params.put("P_WO_DATE", master.TRN_DATE);
		params.put("P_COST_NO", master.COST_NO);
		params.put("P_CUR_NO", master.CUR_NO);
		params.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		params.put("P_SL_CONTRACT_NO", master.SL_CONTRACT_NO);
		params.put("P_DESCRIPTION", master.DESCRIPTION);
		params.put("P_SS_OG_NO", 101);
		params.put("P_LC_REQUIRED", 0);

		spRepo.callProcedure(null, "PS_IN1027_CREATE_WO_BY_PREQ", params);

	}

	@Override
	public Map procDataDelete(InTrndtl dtlTrn) {

		Map<String, Object> params = new HashMap();
		params.put("P_TRN_NO", dtlTrn.TRN_NO);
		params.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		params.put("P_CURR_BU", dtlTrn.CURR_BU);
		params.put("P_QTY", dtlTrn.QTY);
		params.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		params.put("P_FLAG", dtlTrn.FLAG);// 1
		params.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PG_IN1027_PRC_DATA_DELETE", params);

		return result;

	}

	@Override
	public Map processItemSrlRangeChk(InTrn master) {

		Map<String, Object> param = new HashMap();
		param.put("P_ITEM", master.ITEM);
		param.put("P_ITEM_NO", master.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_BATCH_NO", master.BATCH_NO);
		param.put("P_SRL_RANGE_FLAG", master.SRL_RANGE_FLAG);

		Map result = spRepo.callProcedure(null, "PS_IN1027_SRL_RANGE_CHK", param);
		return result;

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

	@Override
	public Map procLocDataDelete(InLocation master) {

		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", master.ITEM_NO);
		param.put("P_LOC_NO", master.LOC_NO);
		param.put("P_SOURCE_NO", master.SOURCE_NO);
		param.put("P_QTY", master.QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", master.FLAG);// 1
		param.put("P_IR_FLAG", "R");

		Map result = spRepo.callProcedure(null, "PG_IN1027_PRC_LOCDATA_DELETE", param);

		return result;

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

	@Override
	public Map processDefaultLocQtySave(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();

		param.put("P_TRN_NO", Long.parseLong(data.get("P_TRN_NO").toString()));
		param.put("P_CURR_BU", Long.parseLong(data.get("P_CURR_BU").toString()));

		Map result = spRepo.callProcedure(null, "PS_IN1027_DEFAULT_LOC_QTY_SAVE", param);
		return result;
	}

	@Override
	public Map procInsertAsset(IN1027AssetDto asset) {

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
		params.put("P_SERIAL_NO", asset.SERIAL_NO);
		params.put("P_ITEM_NO", asset.ITEM_NO);
		params.put("P_TRN_DATE", asset.TRN_DATE);
		params.put("P_TRN_NO", asset.TRN_NO);
		params.put("P_INIT_BOOK_VALUE", asset.INIT_BOOK_VALUE);
		params.put("P_OPENING_DEPRICIATED_VALUE", asset.OPENING_DEPRICIATED_VALUE);

		return spRepo.callProcedure(null, "PS_IN1027_INS_ASSET", params);

	}

	@Override
	public Map procUpdateAsset(IN1027AssetDto asset) {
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
		params.put("P_INIT_BOOK_VALUE", asset.INIT_BOOK_VALUE);
		params.put("P_OPENING_DEPRICIATED_VALUE", asset.OPENING_DEPRICIATED_VALUE);

		return spRepo.callProcedure(null, "PS_IN1027_UPD_ASSET", params);

	}

	@Override
	public Map procDeleteAsset(IN1027AssetDto asset) {

		Map<String, Object> params = new HashMap();
		params.put("P_ASSET_NO", asset.ASSET_NO);
		params.put("P_ITEMSRL_NO", asset.ITEMSRL_NO);
		return spRepo.callProcedure(null, "PS_IN1027_DEL_ASSET", params);
	}

	@Override
	public String customAttributeData() {

		Map<String, Object> params = new HashMap<>();
		params.put("P_TABLE_NAME", "SA_CONFIG");
		params.put("P_COLUMN_NAME", "IN_TRN_ID_REGENARATE");
		params.put("P_DATA_ROW_ID", 1);
		params.put("P_COMPANY_NO", 1);

		return spRepo.callFunctionString("FG_CUSTOM_ATTRIBUTE_DATA", params);
	}

	@Override
	public Date getTrnDate(long trnNo) {

		String sql = "SELECT TRN_DATE from IN_TRN WHERE TRN_NO = :trnNo";
		Map<String, Object> params = new HashMap<>();
		params.put("trnNo", trnNo);

		return db.queryForObject(sql, params, Date.class);
	}

	@Override
	public Map<String, Object> getTrnIdAndTrnType(InTrn master) {
		Map<String, Object> param = new HashMap<>();

		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_TRN_ID", master.TRN_ID);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1027_GENERATE_TRNID", param);
		return result;
	}

	@Override
	public void locRcvQtyUpdate(Long trndNo, Double locQty) {
		Map<String, Object> param = new HashMap<>();

		param.put("P_TRND_NO", trndNo);
		param.put("P_RCV_QTY", locQty);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1027_LOC_RCV_QTY_UPDATE", param);
	}

	@Override
	public void srlRcvQtyUpdate(Long trndNo, Double batchQty) {
		Map<String, Object> param = new HashMap<>();

		param.put("P_TRND_NO", trndNo);
		param.put("P_RCV_QTY", batchQty);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1027_SRL_RCV_QTY_UPDATE", param);
	}
}
