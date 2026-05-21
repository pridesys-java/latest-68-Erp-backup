/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1069Dao;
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
public class IN1069DaoOrcl implements IN1069Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1069DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map procDataDelete(InTrndtl dtlTrn) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", dtlTrn.TRN_NO);
		param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param01.put("P_CURR_BU", dtlTrn.CURR_BU);
		param01.put("P_QTY", dtlTrn.ISU_QTY);
		param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		param01.put("P_FLAG", dtlTrn.FLAG);// QUERY4=2 & QUERY7=1
		param01.put("P_IR_FLAG", "I");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param01);

		return result;

		// QUERY4
//P_FLAG(NUMBER) = 2
//P_IR_FLAG(CHAR) = 'I'

		// QUERY7
//P_FLAG(NUMBER) = 1
//P_IR_FLAG(CHAR) = 'I'

	}

	@Override
	public InTrndtl procPopulatedBatch(InTrndtl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_REQDTL_NO", master.REQDTL_NO);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_SOURCE_NO", master.SOURCE_NO);
		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1069_POPULATE_BATCH", param01);
		master.BATCH_NO = ParserUtils.getString(result, "P_BATCH_NO");
		master.OUT_ITEM_NO = ParserUtils.getLong(result, "P_OUT_ITEM_NO");
		master.SERIAL_NO = ParserUtils.getLong(result, "P_SERIAL_NO");
		master.SERIAL_TO = ParserUtils.getString(result, "P_SERIAL_TO");
		master.BATCH_QTY = ParserUtils.getDouble(result, "P_BATCH_QTY");
		master.ISU_QTY = ParserUtils.getDouble(result, "P_ISU_QTY");

		return master;
	}

	@Override
	public InTrndtl procGetStockQty(InTrndtl master) {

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

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1069_SOURCE_STOCK_QTY", param01);
		master.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
		master.STOCK_LIMIT_COLOR = ParserUtils.getString(result, "P_COLOR");

		return master;
	}

	@Override
	public void trndtlReqChk(InTrndtl dtlTrn) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRND_NO", dtlTrn.TRND_NO);
		param.put("P_REQ_NO", dtlTrn.REQ_NO);
		param.put("P_REQDTL_NO", dtlTrn.REQDTL_NO);
		param.put("P_ISU_QTY", dtlTrn.ISU_QTY);

		Map result = spRepo.callProcedure("PG_IN1069_TRNDTL_REQ_CHK", param);
	}

}
