/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1043Dao;
import com.pridesyserp.in.jpa.entity.InWorkorder;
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
public class IN1043DaoOrcl implements IN1043Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;

	@Autowired
	AuthService auth;

	@Autowired
	public IN1043DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map procApproval(InWorkorder master) {

		Map<String, Object> param = new HashMap();
		param.put("P_WO_NO", master.WO_NO);
		param.put("P_STATUS_NO", master.STATUS_NO);
		param.put("P_SUBMENU_ID", "IN_1043");
		param.put("P_REMARKS", master.REMARKS);
		param.put("P_BU_NO", master.BU_NO);
		param.put("P_APP_PROCESSTYPE_NO", master.APP_PROCESSTYPE_NO);
		param.put("P_COMPANY_NO", master.P_COMPANY_NO);

		Map result = spRepo.callProcedure(null, "PS_IN1043_APPROVE", param);
		return result;

	}

	@Override
	public Map procUpdateWorkOrderStatus(Map<String, Object> data) {

		Map<String, Object> params = new HashMap();
		params.put("P_WO_NO", Long.parseLong(data.get("WO_NO").toString()));
		params.put("P_BU_NO", Long.parseLong(data.get("BU_NO").toString()));
		params.put("P_STATUS_NO", Double.parseDouble(data.get("STATUS_NO").toString()));
		params.put("P_REMARKS", data.get("REMARKS"));
		params.put("P_COMPANY_NO", Long.parseLong(data.get("COMPANY_NO").toString()));

		params.put("G_COMPANY_NO", auth.getCompanyNo());
		params.put("G_USER_NO ", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1043_WO_STATUS_UPDATE", params);

		return result;
	}
}
