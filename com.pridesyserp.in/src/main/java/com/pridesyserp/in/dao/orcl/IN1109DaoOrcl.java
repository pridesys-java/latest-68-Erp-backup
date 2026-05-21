/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1109Dao;
import com.pridesyserp.in.jpa.entity.InLoanorder;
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
public class IN1109DaoOrcl implements IN1109Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1109DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map procCreateAmentment(Long loNo) {

		Map<String, Object> param = new HashMap();
		param.put("P_LO_NO", loNo);

		Map result = spRepo.callProcedure(null, "PS_IN1109_CREATE_AMENDMENT", param);
		return result;

	}

	@Override
	public Map getPrice(InLoanorder master) {

		Map<String, Object> param = new HashMap();
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_ITEM_NO", master.ITEM_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1109_GET_PRICE", param);
		return result;

	}

	@Override
	public String getLoId(InLoanorder master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_LO_ID", null);
		param.put("P_CUSTOMER_ID", master.CUSTOMER_ID);
		param.put("P_ORDER_DATE", master.ORDER_DATE);
		param.put("P_LREQ_NO", master.LREQ_NO);

		String id = spRepo.callFunctionString("FG_IN1109_GENENERATE_LO_ID", param);
		return id;
	}
}