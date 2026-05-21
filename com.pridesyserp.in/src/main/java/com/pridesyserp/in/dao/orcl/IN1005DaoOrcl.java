/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1005Dao;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1005DaoOrcl implements IN1005Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;
	@Autowired
	KeyDao keyDao;

	@Autowired
	public IN1005DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Autowired
	EntityManager em;

	@Override
	public Map procPostInsertWoDtl(Map<String, Object> request, InWorkorder master, InWorkorderdtl dtl,
			Map<String, Object> dtlMap) {

		Map<String, Object> param = new HashMap();
		param.put("P_WO_NO", master.WO_NO);
		param.put("P_WODTL_NO", dtl.WODTL_NO);
		param.put("P_ORDER_QTY", dtl.ORDER_QTY);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_PREQDTL_NO", dtl.PREQDTL_NO);
		param.put("P_PREQ_NO", dtlMap.get("PREQ_NO"));
		param.put("P_DESCRIPTION", master.DESCRIPTION == "" || master.DESCRIPTION == null ? null : master.DESCRIPTION);
		param.put("P_REFERENCE_STAT",
				request.get("REFERENCE_STAT") == "" || request.get("REFERENCE_STAT") == null ? null
						: request.get("REFERENCE_STAT"));
		param.put("P_SETTLED", dtlMap.get("SETTLED"));

		Map result = new HashMap();
		try {
			result = spRepo.callProcedure(null, "PS_IN1005_POST_INSERT_WODTL", param);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public Map procPostUpdateWoDtl(Map<String, Object> request, InWorkorder master, InWorkorderdtl dtl) {

		Map<String, Object> param = new HashMap();
		param.put("P_WO_NO", master.WO_NO);
		param.put("P_WODTL_NO", dtl.WODTL_NO);
		param.put("P_ORDER_QTY", dtl.ORDER_QTY);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_PREQDTL_NO", dtl.PREQDTL_NO);
		param.put("P_REFERENCE_STAT", request.get("REFERENCE_STAT"));

		Map result = spRepo.callProcedure(null, "PS_IN1005_POST_UPDATE_WODTL", param);
		return result;

	}

	@Override
	public Map procGetVatTaxVal(InWorkorderdtl master) {

		Map<String, Object> param = new HashMap();

		param.put("P_ACT_UNIT_PRICE", master.ACT_UNIT_PRICE);
		param.put("P_VAT_INCLUDED_FLAG", master.VAT_INCLUDED_FLAG);
		param.put("P_TAX_INCLUDED_FLAG", master.TAX_INCLUDED_FLAG);
		param.put("P_TAX_PCT", master.TAX_PCT);
		param.put("P_VAT_PCT", master.VAT_PCT);
		param.put("P_UNIT_CONVERSION", master.UNIT_CONVERSION);
		param.put("P_CTRL_DISCOUNT_PCT", master.CTRL_DISCOUNT_PCT);
		param.put("P_ITEM_DISCOUNT", master.ITEM_DISCOUNT);
		param.put("P_ORDER_QTY", master.ORDER_QTY);
		param.put("P_PACK_QTY", master.PACK_QTY);

		Map result = spRepo.callProcedure(null, "PS_WO_VAT_TAX_VALUE_GET", param);
		return result;

	}

	@Override
	public Map procPostInsert(Map<String, Object> data) {

		Map<String, Object> params = new HashMap();

		params.put("P_WO_NO", data.get("WO_NO"));
		params.put("P_BU_NO", data.get("BU_NO"));

		Map result = spRepo.callProcedure(null, "PS_IN1160_POST_INSERT", params);

		return result;
	}

	@Override
	public Map procSubmit(Map<String, Object> data) {

		Map<String, Object> params = new HashMap();
		params.put("P_WO_NO", Long.parseLong(data.get("WO_NO").toString()));
		params.put("P_APRV_SUBMIT", Long.parseLong(data.get("APRV_SUBMIT").toString()));
		params.put("P_BU_NO", Long.parseLong(data.get("BU_NO").toString()));
		params.put("P_COMPANY_NO", Long.parseLong(data.get("COMPANY_NO").toString()));
		params.put("G_COMPANY_NO", auth.getCompanyNo());
		params.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1160_SUBMIT", params);

		return result;
	}

	@Override
	public boolean checkIfChildExist(Map<String, Object> data) {

		StringBuilder sql = new StringBuilder();
		sql.append("SELECT APPROVAL_NO FROM IN_WOAPPROVAL WHERE WO_NO = :WO_NO");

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
	public void PreDeleteWoMaster(Long woNo) {
		Map<String, Object> params = new HashMap();
		params.put("P_WO_NO", woNo);
		params.put("G_COMPANY_NO", auth.getCompanyNo());
		params.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1005_WORKORDER_PRE_DELETE", params);
	}

	@Override
	public void preDeleteWoDtl(InWorkorder master, InWorkorderdtl dtl) {
		Map<String, Object> params = new HashMap();
		params.put("P_WO_NO", master.WO_NO);
		params.put("P_WODTL_NO", dtl.WODTL_NO);
		params.put("G_COMPANY_NO", auth.getCompanyNo());
		params.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1005_WORKORDERDTL_PRE_DELETE", params);
	}

	@Override
	public Map workorderdtlPreInsert(Map<String, Object> request, Map<String, Object> data) {
		Map<String, Object> params = new HashMap();
		params.put("P_WO_NO", request.get("WO_NO"));
		params.put("P_CSDTL_NO", data.get("CSDTL_NO"));
		params.put("P_ITEM_NO", data.get("ITEM_NO"));
		params.put("P_ORDER_QTY", data.get("ORDER_QTY"));
		params.put("P_ACT_UNIT_PRICE", data.get("ACT_UNIT_PRICE"));
		params.put("P_EXCHANGE_RATE", request.get("EXCHANGE_RATE"));
		params.put("P_ITEM_DISCOUNT", data.get("ITEM_DISCOUNT"));
		params.put("P_VAT_PCT", data.get("VAT_PCT"));
		params.put("P_VAT_INCLUDED_FLAG", data.get("VAT_INCLUDED_FLAG"));
		params.put("P_TAX_INCLUDED_FLAG", data.get("TAX_INCLUDED_FLAG"));
		params.put("P_TAX_PCT", data.get("TAX_PCT"));
		params.put("P_UNIT_CONVERSION", data.get("UNIT_CONVERSION"));
		
		Map result = spRepo.callProcedure("PG_IN1005_WORKORDERDTL_PRE_INSERT", params);
		return result;
	}

	@Override
	public Map workorderdtlPreUpdate(Map<String, Object> request, Map<String, Object> data) {
		Map<String, Object> params = new HashMap();
		params.put("P_WO_NO", request.get("WO_NO"));
		params.put("P_WODTL_NO", data.get("WODTL_NO"));
		params.put("P_CSDTL_NO", data.get("CSDTL_NO"));
		params.put("P_ITEM_NO", data.get("ITEM_NO"));
		params.put("P_ORDER_QTY", data.get("ORDER_QTY"));
		params.put("P_ACT_UNIT_PRICE", data.get("ACT_UNIT_PRICE"));
		params.put("P_EXCHANGE_RATE", request.get("EXCHANGE_RATE"));
		params.put("P_ITEM_DISCOUNT", data.get("ITEM_DISCOUNT"));
		params.put("P_VAT_PCT", data.get("VAT_PCT"));
		params.put("P_VAT_INCLUDED_FLAG", data.get("VAT_INCLUDED_FLAG"));
		params.put("P_TAX_INCLUDED_FLAG", data.get("TAX_INCLUDED_FLAG"));
		params.put("P_TAX_PCT", data.get("TAX_PCT"));
		params.put("P_UNIT_CONVERSION", data.get("UNIT_CONVERSION"));
		
		Map result = spRepo.callProcedure("PG_IN1005_WORKORDERDTL_PRE_UPDATE", params);
		return result;
	}

}
