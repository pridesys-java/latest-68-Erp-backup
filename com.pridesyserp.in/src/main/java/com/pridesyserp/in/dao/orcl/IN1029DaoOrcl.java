/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1029Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.HashMap;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1029DaoOrcl implements IN1029Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	public IN1029DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

//QUERY3
//QUERY4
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

	// QUERY5
	@Override
	public InTrndtl getUnitPrice(InTrndtl data) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_TRN_BU", data.TRN_BU);
		pram_01.put("P_ITEM_NO", data.ITEM_NO);
		pram_01.put("P_REF_TRN_NO", data.REF_TRN_NO);

		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		data.UNIT_PRICE = spRepo.callFunctionNumber("FG_IN_COMM_GET_UNIT_PRICE", pram_01).doubleValue();

		return data;
	}

	// QUERY6
	// QUERY7
	@Override
	public Map processLocSrlDat0Delete(InLocation master) {

		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", master.ITEM_NO);
		param.put("P_LOC_NO", master.LOC_NO);
		param.put("P_SOURCE_NO", master.SOURCE_NO);
		param.put("P_QTY", master.QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", master.FLAG); // 0 for QUERY6// 1 for QUERY7
		param.put("P_IR_FLAG", 'R');

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_LOCSRL0_DATA_DELETE", param);
		master.P_NO = ParserUtils.getLong(result, "P_NO");
		return result;

	}

	// QUERY8
	@Override
	public void procfabSrl3DataDelete(InItemsrl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_PATTERN", master.PATTERN);
		param01.put("P_WIDTH", master.WIDTH);
		param01.put("P_BATCH_NO", master.BATCH_NO);
		param01.put("P_ROLE", master.ROLE);
		param01.put("P_SHADE", master.BATCH_NO);
		param01.put("P_SHRINKAGE", master.SHRINKAGE);
		param01.put("P_FALL_POINT", master.FALL_POINT);
		param01.put("P_QTY", master.QTY);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_FLAG", 1);
		param01.put("P_IR_FLAG", "I");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", param01);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY9
	@Override
	public void procfabSrl2DataDelete(InItemsrl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_PATTERN", master.PATTERN);
		param01.put("P_WIDTH", master.WIDTH);
		param01.put("P_BATCH_NO", master.BATCH_NO);
		param01.put("P_ROLE", master.ROLE);
		param01.put("P_SHADE", master.BATCH_NO);
		param01.put("P_SHRINKAGE", master.SHRINKAGE);
		param01.put("P_FALL_POINT", master.FALL_POINT);
		param01.put("P_SOURCE_NO", master.SOURCE_NO);
		param01.put("P_QTY", master.QTY);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_FLAG", 1);
		param01.put("P_IR_FLAG", "I");

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", param01);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY10
	@Override
	public void procFabSrl3DataDelete(InItemsrl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_PATTERN", master.PATTERN);
		param01.put("P_WIDTH", master.WIDTH);
		param01.put("P_BATCH_NO", master.BATCH_NO);
		param01.put("P_ROLE", master.ROLE);
		param01.put("P_SHADE", master.BATCH_NO);
		param01.put("P_SHRINKAGE", master.SHRINKAGE);
		param01.put("P_FALL_POINT", master.FALL_POINT);
		param01.put("P_QTY", master.QTY);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_FLAG", 0);
		param01.put("P_IR_FLAG", "R");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", param01);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

	}

	// QUERY11
	@Override
	public void procfabSrl2DataDelete_11(InItemsrl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_PATTERN", master.PATTERN);
		param01.put("P_WIDTH", master.WIDTH);
		param01.put("P_BATCH_NO", master.BATCH_NO);
		param01.put("P_ROLE", master.ROLE);
		param01.put("P_SHADE", master.BATCH_NO);
		param01.put("P_SHRINKAGE", master.SHRINKAGE);
		param01.put("P_FALL_POINT", master.FALL_POINT);
		param01.put("P_SOURCE_NO", master.SOURCE_NO);
		param01.put("P_QTY", master.QTY);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_FLAG", 0);
		param01.put("P_IR_FLAG", "R");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", param01);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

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
	@Transactional
	public Map<String, Object> procGetStockQty(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrndtl.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrndtl trndtl = objectMapper.convertValue(masterData, InTrndtl.class);

		Map<String, Object> param01 = new HashMap();
		param01.put("P_PP_FLAG", trndtl.PP_FLAG);
		param01.put("P_SRL_FLAG", trndtl.SRL_FLAG);
		param01.put("P_ITEM_NO", trndtl.ITEM_NO);
		param01.put("P_CURR_BU", trndtl.CURR_BU);
		param01.put("P_COST_NO", trndtl.COST_NO);
		param01.put("P_BATCH", trndtl.BATCH);

		param01.put("P_TRN_DATE", trndtl.TRN_DATE);
		param01.put("P_TRN_NO", trndtl.TRN_NO);
		param01.put("P_SOURCE_NO", trndtl.SOURCE_NO);
		param01.put("P_SOURCE_REQUIRED", trndtl.SOURCE_REQUIRED);

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param01);

		trndtl.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
		trndtl.STOCK_LIMIT_COLOR = ParserUtils.getString(result, "P_COLOR");

		request.put("STOCK_LIMIT", trndtl.STOCK_LIMIT);
		request.put("STOCK_LIMIT_COLOR", trndtl.STOCK_LIMIT_COLOR);

		return request;
	}

	// chk 3
	@Override
	public Map procFabSrl3DataDeleteChk(InItemsrl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_PATTERN", master.PATTERN);
		param01.put("P_WIDTH", master.WIDTH);
		param01.put("P_BATCH_NO", master.BATCH_NO);
		param01.put("P_ROLE", master.ROLE);
		param01.put("P_SHADE", master.BATCH_NO);
		param01.put("P_SHRINKAGE", master.SHRINKAGE);
		param01.put("P_FALL_POINT", master.FALL_POINT);
		param01.put("P_QTY", master.QTY);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_FLAG", 0);
		param01.put("P_IR_FLAG", "R");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL3_DATA_DELETE", param01);

		return result;
	}

	@Override
	public Map procfabSrl2DataDelete2(InItemsrl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_PATTERN", master.PATTERN);
		param01.put("P_WIDTH", master.WIDTH);
		param01.put("P_BATCH_NO", master.BATCH_NO);
		param01.put("P_ROLE", master.ROLE);
		param01.put("P_SHADE", master.BATCH_NO);
		param01.put("P_SHRINKAGE", master.SHRINKAGE);
		param01.put("P_FALL_POINT", master.FALL_POINT);
		param01.put("P_SOURCE_NO", master.SOURCE_NO);
		param01.put("P_QTY", master.QTY);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_FLAG", 0);
		param01.put("P_IR_FLAG", "R");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN_COMM_FABSRL2_DATA_DELETE", param01);
		return result;

	}

	@Override
	public String getInTrnId(InTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);

		String result = spRepo.callFunctionString(null, "FG_COMM_TRNID_GENERATE", param);
		return result;
	}

	@Override
	public void in1029LocationPreDelete(InTrn master, InTrndtl dtlTrn, InLocation dtlLoc) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_LOCATION_NO", dtlLoc.LOCATION_NO);
		param.put("P_SOURCE_NO", dtlLoc.SOURCE_NO);
		param.put("P_LOC_QTY", dtlLoc.LOC_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);

		spRepo.callProcedure("PG_IN1029_LOCATION_PRE_DELETE", param);
		
	}

	@Override
	public void in1029LocationPreUpdate(InTrn master, InTrndtl dtlTrn, InLocation dtlLoc) {

		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_LOCATION_NO", dtlLoc.LOCATION_NO);
		param.put("P_SOURCE_NO", dtlLoc.SOURCE_NO);
		param.put("P_LOC_QTY", dtlLoc.LOC_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);

		spRepo.callProcedure("PG_IN1029_LOCATION_PRE_UPDATE", param);

	}

	@Override
	public Map in1029TurnPreInsert(InTrn master, Map<String, Object> request) {

//		P_OUT_CODE OUT VARCHAR2,/ omit
//		P_OUT_MSG OUT VARCHAR2,/omit
// done

		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_ID", master.TRN_ID);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_REF_TRN_NO", master.REF_TRN_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_CURR_BU_NAME", request.get("CURR_BU_NAME"));


		Map result = spRepo.callProcedure("PG_IN1029_TRN_PRE_INSERT", param);
		return result;

	}

	@Override
	public Map in1029TurnPreUpdate(InTrn master, Map<String, Object> request) {

		//done

		Map<String, Object> param = new HashMap<>();

		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_REF_TRN_NO", master.REF_TRN_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);


		Map result = spRepo.callProcedure("PG_IN1029_TRN_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map in1029TurndtlPreUpdate(InTrn master, InTrndtl dtlTrn, Map<String, Object> request) {


		Map<String, Object> param = new HashMap<>();

		//done

		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_RCV_QTY", dtlTrn.RCV_QTY);
		param.put("P_REF_TRND_NO", dtlTrn.REF_TRND_NO);
		param.put("P_trn_no", master.TRN_NO); //master.TRN_NO
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);  //master.ITEM_NO
		param.put("P_curr_bu", master.CURR_BU);
		param.put("P_TRND_NO", dtlTrn.TRND_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);//master.TRN_DATE
		param.put("P_REF_TRN_NO", dtlTrn.REF_TRN_NO);//master.TRN_DATE
		param.put("P_ACT_UNIT_PRICE", dtlTrn.ACT_UNIT_PRICE);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_POST_FLAG", master.POST_FLAG);
		param.put("P_WASTAGETRANSFER_NO", master.WASTAGETRANSFER_NO);

		Map result = spRepo.callProcedure("PG_IN1029_TRNDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map in1029TurndtlPreInsert(InTrn master, InTrndtl dtlTrn, Map<String, Object> request) {

		Map<String, Object> param = new HashMap<>();
		//done

		param.put("P_RCV_QTY", dtlTrn.RCV_QTY);
		param.put("P_REF_TRND_NO", dtlTrn.REF_TRND_NO);
		param.put("P_TRNTYPE_NO", dtlTrn.TRNTYPE_NO);
		param.put("P_WASTAGETRANSFER_NO", master.WASTAGETRANSFER_NO);
		param.put("P_TRND_NO", dtlTrn.TRND_NO);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);  //master.ITEM_NO
		param.put("P_trn_bu_NO", master.TRN_BU); //master.TRN_NO
		param.put("P_REF_TRN_NO", dtlTrn.REF_TRN_NO);//master.TRN_DATE
		param.put("P_ACT_UNIT_PRICE", dtlTrn.ACT_UNIT_PRICE);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);

		Map result = spRepo.callProcedure("PG_IN1029_TRNDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public void in1029InCommItemSrlPreDelete(InTrn master, Map<String, Object> data, InItemsrl dtlSrl, InTrndtl dtlTrn) {

		Map<String, Object> param = new HashMap<>();

		//done

		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_BATCH_NO", data.get("BATCH_NO"));
		param.put("P_ITEMBATCH_NO", data.get("ITEMBATCH_NO"));
		param.put("P_SOURCE_NO", dtlTrn.SOURCE_NO);
		param.put("P_QTY", data.get("BATCH_QTY"));
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_ITEMSRL_PRE_DELETE", param);

	}

	@Override
	public void in1029InCommItemSrlPreUpdate(InTrn master, Map<String, Object> data, InItemsrl dtlSrl, InTrndtl dtlTrn) {

		Map<String, Object> param = new HashMap<>();

		//done
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_BATCH_NO", data.get("BATCH_NO"));
		param.put("P_ITEMBATCH_NO", data.get("ITEMBATCH_NO"));
		param.put("P_SOURCE_NO", dtlTrn.SOURCE_NO);
		param.put("P_QTY", data.get("BATCH_QTY"));
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_ITEMSRL_PRE_UPDATE", param);

	}

}
