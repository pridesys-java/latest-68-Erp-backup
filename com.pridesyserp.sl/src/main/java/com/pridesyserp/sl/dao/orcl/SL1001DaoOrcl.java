/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1001Dao;
import com.pridesyserp.sl.dao.SL1002Dao;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlOrder;
import com.pridesyserp.sl.jpa.entity.SlOrderdtl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 28th August 2025
 */

@Repository
public class SL1001DaoOrcl implements SL1001Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public Map orderPreInsert(SlOrder master) {
		Map<String, Object> param = new HashMap();
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_BU_NO", master.BU_NO);
		param.put("P_CUSTOMER_ID", master.CUSTOMER_ID);
		param.put("P_ORDER_DATE", master.ORDER_DATE);
		param.put("P_REQUIRED_BY", master.REQUIRED_BY);
		param.put("P_RATE_SHOW_FLAG", master.RATE_SHOW_FLAG);
		param.put("P_ORDER_FORM", master.ORDER_FORM);
		param.put("P_ORDER_TYPE", master.ORDER_TYPE);
		param.put("P_SO_ID", master.SO_ID);

		Map result = spRepo.callProcedure("PG_SL1001_ORDER_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map orderPreUpdate(SlOrder master) {
		Map<String, Object> param = new HashMap();
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_ORDER_DATE", master.ORDER_DATE);
		param.put("P_REQUIRED_BY", master.REQUIRED_BY);
		param.put("P_SO_ID", master.SO_ID);

		Map result = spRepo.callProcedure("PG_SL1001_ORDER_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map orderDtlPreInsert(SlOrderdtl dtlOrder, Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_PIDTL_NO", dtlOrder.PIDTL_NO);
		param.put("P_SO_DTL_NO", dtlOrder.SO_DTL_NO);
		param.put("P_SI_DTL_NO", dtlOrder.SI_DTL_NO);
		param.put("P_REQ_QNTY", dtlOrder.REQ_QNTY);
		param.put("P_DOQNTY", data.get("DOQNTY"));
		param.put("P_QNTY", dtlOrder.QNTY);
		param.put("P_ITEM_NO", dtlOrder.ITEM_NO);
		param.put("P_RATE", data.get("RATE"));
		param.put("P_ORDER_FORM", data.get("ORDER_FORM"));

		Map result = spRepo.callProcedure("PG_SL1001_ORDERDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map orderDtlPreUpdate(SlOrderdtl dtlOrder, Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_SO_DTL_NO", dtlOrder.SO_DTL_NO);
		param.put("P_REQ_QNTY", dtlOrder.REQ_QNTY);
		param.put("P_DOQNTY", data.get("DOQNTY"));
		param.put("P_QNTY", dtlOrder.QNTY);
		param.put("P_ITEM_NO", dtlOrder.ITEM_NO);
		param.put("P_RATE", data.get("RATE"));

		Map result = spRepo.callProcedure("PG_SL1001_ORDERDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map orderDtlPreDelete(SlOrderdtl dtlOrder) {
		Map<String, Object> param = new HashMap();
		param.put("P_SO_DTL_NO", dtlOrder.SO_DTL_NO);
		param.put("P_QNTY", dtlOrder.QNTY);

		Map result = spRepo.callProcedure("PG_SL1001_ORDERDTL_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map orderPreDelete(SlOrder master, Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_AMENDMENT_NO", master.AMENDMENT_NO);
		param.put("P_STATUS_NO", data.get("STATUS_NO"));
		param.put("P_SO_NO", master.SO_NO);
		param.put("P_ORDER_STATUS", master.ORDER_STATUS);

		Map result = spRepo.callProcedure("PG_SL1001_ORDER_PRE_DELETE", param);
		return result;
	}

}
