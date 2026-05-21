/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1002Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;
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
public class IN1002DaoOrcl implements IN1002Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1002DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map procApproval(InPurreq master) {

		Map<String, Object> param = new HashMap();
		param.put("P_PREQ_NO", master.PREQ_NO);
		param.put("P_PREQ_STAT", master.PREQ_STAT);
		param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
		Map result = spRepo.callProcedure(null, "PS_IN1113_APPROVE", param);
		return result;

	}

	@Override
	public Map procSubmitPurReq(Map<String, Object> data) {

		Map<String, Object> param01 = new HashMap();

		param01.put("P_PREQ_NO", Long.parseLong(data.get("PREQ_NO").toString()));
		param01.put("P_APRV_SUBMIT", Long.parseLong(data.get("APRV_SUBMIT").toString()));

		Map result = spRepo.callProcedure(null, "PS_IN1113_SUBMIT", param01);

		return result;
	}

	@Override
	public Map procPostInsert(Map<String, Object> data) {

		Map<String, Object> param = new HashMap();
		param.put("P_PREQ_NO", Long.parseLong(data.get("PREQ_NO").toString()));
		param.put("P_BU_NO", Long.parseLong(data.get("PREQ_FROM").toString()));

		Map result = spRepo.callProcedure(null, "PS_IN1113_POST_INSERT", param);
		return result;

	}

	@Override
	public boolean checkIfChildExist(Map<String, Object> data) {

		StringBuilder sql = new StringBuilder();
		sql.append("SELECT APPROVAL_NO FROM IN_PURREQ_APPROVAL WHERE PREQ_NO = :PREQ_NO");

		try {
			Map res = db.queryForMap(sql.toString(), data);

			if (!res.isEmpty()) {
				return true;
			} else
				return false;

		} catch (Exception e) {
			return false;
		}

	}

	@Override
	public Map<String, Object> getInLastPurchaseList(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		Long itemNo = 0L;
		if (data.get("ITEM_NO") != null) {
			itemNo = Long.parseLong(data.get("ITEM_NO").toString());

			param.put("P_ITEM_NO", itemNo);
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());

			Map result = spRepo.callFunctionMap("FG_IN1002_GET_LAST_PURCHASE", param);

			if (result != null) {
				data.put("LAST_PUR_QTY", result.get("LAST_PUR_QTY"));
				data.put("LAST_UNIT_PRICE", result.get("LAST_UNIT_PRICE"));
				data.put("LAST_PUR_DATE", result.get("LAST_PUR_DATE"));
				data.put("LAST_PUR_CURRENCY", result.get("LAST_PUR_CURRENCY"));
				data.put("LAST_SUPPLIER_NO", result.get("LAST_SUPPLIER_NO"));
				data.put("LAST_STORE_NAME", result.get("LAST_STORE_NAME"));
				data.put("LAST_RCV_STORE_NO", result.get("LAST_RCV_STORE_NO"));
			}
		}
		return data;
	}

//	@Override
//	public String getPreqComPkId(String companyAlias, InPurreq master, String activeFlag) {
//		
//		
//		if (activeFlag.equalsIgnoreCase("Y")) {
//			Map<String, Object> param = new HashMap<>();
//			param.put("P_SUBMENU_ID", "IN_1002");
//			param.put("P_TAB_NAME", "IN_PURREQ");
//			param.put("P_COL_NAME", "PREQ_ID");
//			param.put("P_PK_NO", master.pickNo());
//			param.put("P_PREFIX_CHAR", companyAlias + "/");
//
//			if (master.PREQ_DATE != null) {
//				param.put("P_SYSDATE", java.sql.Date.valueOf(master.PREQ_DATE.toLocalDate()));
//			} else {
//				param.put("P_SYSDATE", java.sql.Date.valueOf(LocalDate.now()));
//			}
//
//			param.put("P_KEY_VAL", null);
//
//			String result = spRepo.callFunctionString("F_PREQ_COM_PKID", param);
//			return result;
//
//		} else {
//			Map<String, Object> param = new HashMap();
//			param.put("P_PUR_DATE", master.PREQ_DATE);
//			param.put("P_COMPANY_NO", auth.getCompanyNo());
//
//			if (master.PREQ_DATE == null) {
//				param.put("P_PUR_DATE", LocalDate.now());
//			}
//
//			String result = spRepo.callFunctionString("K_PURCHASE", "F_GEN_PUR_ID", param);
//			return result;
//		}
//	}

	@Override
	public InPurreqdtl purreqdtlPreInsert(InPurreq master, InPurreqdtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_PREQ_DATE", master.PREQ_DATE);
		param.put("P_PREQ_TO", master.PREQ_TO);
		param.put("P_RECEIVE_STORE_NO", master.RECEIVE_STORE_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_PREQ_QTY", dtl.PREQ_QTY);
		param.put("P_IN_REQ_NO", master.IN_REQ_NO);
		param.put("P_PREQDTL_NO", dtl.PREQDTL_NO);

		Map result = spRepo.callProcedure("PG_IN1002_PURREQDTL_PRE_INSERT", param);

		if (result.get("P_OUT_CODE") != "000") {
			dtl.GROUP_STOCK = result.get("P_OUT_GROUP_STOCK") != null
					? Double.parseDouble(result.get("P_OUT_GROUP_STOCK").toString())
					: 0D;
			dtl.STOCK_QTY = result.get("P_OUT_STOCK_QTY") != null
					? Double.parseDouble(result.get("P_OUT_STOCK_QTY").toString())
					: 0D;
			dtl.LAST_PUR_QTY = result.get("P_OUT_LAST_PUR_QTY") != null
					? Double.parseDouble(result.get("P_OUT_LAST_PUR_QTY").toString())
					: 0D;
			dtl.LAST_UNIT_PRICE = result.get("P_OUT_LAST_UNIT_PRICE") != null
					? Double.parseDouble(result.get("P_OUT_LAST_UNIT_PRICE").toString())
					: 0D;
			dtl.GROUP_LAST_UNIT_PRICE = result.get("P_OUT_GROUP_LAST_UNIT_PRICE") != null
					? Double.parseDouble(result.get("P_OUT_GROUP_LAST_UNIT_PRICE").toString())
					: 0D;

			Object outDate = result.get("P_OUT_LAST_PUR_DATE");

			if (outDate != null) {
				if (outDate instanceof Timestamp) {
					dtl.LAST_PUR_DATE = new Date(((Timestamp) outDate).getTime());
				} else if (outDate instanceof java.sql.Date) {
					dtl.LAST_PUR_DATE = new Date(((java.sql.Date) outDate).getTime());
				} else if (outDate instanceof String) {
					dtl.LAST_PUR_DATE = java.sql.Date.valueOf(outDate.toString());
				}
			}

			dtl.LAST_PUR_CURRENCY = result.get("P_OUT_LAST_PUR_CURRENCY") != null
					? String.valueOf((result.get("P_OUT_LAST_PUR_CURRENCY")))
					: null;

			dtl.LAST_SUPPLIER_NO = result.get("P_OUT_LAST_SUPPLIER_NO") != null
					? Long.parseLong(result.get("P_OUT_LAST_SUPPLIER_NO").toString())
					: 0L;

			dtl.LAST_RCV_STORE_NO = result.get("P_OUT_LAST_RCV_STORE_NO") != null
					? Long.parseLong(result.get("P_OUT_LAST_RCV_STORE_NO").toString())
					: 0L;
		}

		return dtl;
	}

	@Override
	public InPurreqdtl purreqdtlPreUpdate(InPurreq master, InPurreqdtl dtl, Map dtlData) {
		Map<String, Object> param = new HashMap();
		param.put("P_PREQ_DATE", master.PREQ_DATE);
		param.put("P_PREQ_TO", master.PREQ_TO);
		param.put("P_RECEIVE_STORE_NO", master.RECEIVE_STORE_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_PREQ_QTY", dtl.PREQ_QTY);
		param.put("P_IN_REQ_NO", master.IN_REQ_NO);
		param.put("P_PREQDTL_NO", dtl.PREQDTL_NO);

		Map result = spRepo.callProcedure("PG_IN1002_PURREQDTL_PRE_UPDATE", param);
		if (result.get("P_OUT_CODE") != "000") {
			dtl.GROUP_STOCK = result.get("P_OUT_GROUP_STOCK") != null
					? Double.parseDouble(result.get("P_OUT_GROUP_STOCK").toString())
					: 0D;
			dtl.STOCK_QTY = result.get("P_OUT_STOCK_QTY") != null
					? Double.parseDouble(result.get("P_OUT_STOCK_QTY").toString())
					: 0D;
			dtl.LAST_PUR_QTY = result.get("P_OUT_LAST_PUR_QTY") != null
					? Double.parseDouble(result.get("P_OUT_LAST_PUR_QTY").toString())
					: 0D;
			dtl.LAST_UNIT_PRICE = result.get("P_OUT_LAST_UNIT_PRICE") != null
					? Double.parseDouble(result.get("P_OUT_LAST_UNIT_PRICE").toString())
					: 0D;
			dtl.GROUP_LAST_UNIT_PRICE = result.get("P_OUT_GROUP_LAST_UNIT_PRICE") != null
					? Double.parseDouble(result.get("P_OUT_GROUP_LAST_UNIT_PRICE").toString())
					: 0L;

			Object outDate = result.get("P_OUT_LAST_PUR_DATE");

			if (outDate != null) {
				if (outDate instanceof Timestamp) {
					dtl.LAST_PUR_DATE = new Date(((Timestamp) outDate).getTime());
				} else if (outDate instanceof java.sql.Date) {
					dtl.LAST_PUR_DATE = new Date(((java.sql.Date) outDate).getTime());
				} else if (outDate instanceof String) {
					dtl.LAST_PUR_DATE = java.sql.Date.valueOf(outDate.toString());
				}
			}

			dtl.LAST_PUR_CURRENCY = result.get("P_OUT_LAST_PUR_CURRENCY") != null
					? String.valueOf((result.get("P_OUT_LAST_PUR_CURRENCY")))
					: null;

			dtl.LAST_SUPPLIER_NO = result.get("P_OUT_LAST_SUPPLIER_NO") != null
					? Long.parseLong(result.get("P_OUT_LAST_SUPPLIER_NO").toString())
					: 0L;

			dtl.LAST_RCV_STORE_NO = result.get("P_OUT_LAST_RCV_STORE_NO") != null
					? Long.parseLong(result.get("P_OUT_LAST_RCV_STORE_NO").toString())
					: 0L;
		}

		return dtl;
	}

	@Override
	public Map in1002PurreqPreInsert(InPurreq master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_CUR_NO", master.CUR_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_PREQ_DATE", master.PREQ_DATE);
		param.put("P_PREQ_TO", master.PREQ_TO);
		param.put("P_REQ_BY", master.REQ_BY);
		param.put("P_PREQ_ID", master.PREQ_ID);
		param.put("P_RECEIVE_STORE_NO", master.RECEIVE_STORE_NO);
		param.put("P_START_DATE", master.START_DATE);

		Map result = spRepo.callProcedure("PG_IN1002_PURREQ_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map in1002PurreqPreUpdate(InPurreq master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_PREQ_DATE", master.PREQ_DATE);
		param.put("P_PREQ_TO", master.PREQ_TO);
		param.put("P_REQ_BY", master.REQ_BY);
		param.put("P_RECEIVE_STORE_NO", master.RECEIVE_STORE_NO);
		param.put("P_START_DATE", master.START_DATE);

		Map result = spRepo.callProcedure("PG_IN1002_PURREQ_PRE_UPDATE", param);
		return result;
	}

}
