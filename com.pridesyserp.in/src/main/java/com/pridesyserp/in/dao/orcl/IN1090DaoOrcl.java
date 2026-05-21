/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1090Dao;
import com.pridesyserp.in.jpa.entity.InReq;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1090DaoOrcl implements IN1090Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1090DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map saveApproved(InReq master) {

		Map<String, Object> param = new HashMap();
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);

		Map result = spRepo.callProcedure(null, "PS_IN1090_APPROVE", param);
		return result;

	}

	@Override
	public Map procCreated(InReq master) {

		Map<String, Object> param = new HashMap();
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_REQ_TO", master.REQ_TO);

		param.put("P_COST_NO", master.COST_NO);
		param.put("P_REQ_BY", master.REQ_BY);

		Map result = spRepo.callProcedure(null, "PS_IN1090_CREATE_FORWARDREQ", param);
		return result;

	}

	@Override
	public Map procSettlement(InReq master) {

		Map<String, Object> param = new HashMap();
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_SETTELMENT_OPTION", master.SETTELMENT_OPTION);

		Map result = spRepo.callProcedure(null, "PS_IN1090_SETTELMENT", param);
		return result;

	}

	@Override
	public void preDelete(Long reqNo) {
		Map<String, Object> param = new HashMap<>();
		param.put("REQ_NO", reqNo);
		param.put("COMPANY_NO", auth.getCompanyNo());

		String query1 = "DELETE FROM IN_REQACTION\r\n" + "    WHERE REQ_NO = :REQ_NO\r\n"
				+ "    AND COMPANY_NO = :COMPANY_NO\r\n"
				+ "    AND NOT EXISTS (SELECT * FROM IN_TRN WHERE REQ_NO = :REQ_NO)";

		String query2 = "DELETE FROM IN_REQAPPROVAL\r\n" + "    WHERE REQ_NO = :REQ_NO\r\n"
				+ "    AND COMPANY_NO = :COMPANY_NO\r\n"
				+ "    AND NOT EXISTS (SELECT * FROM IN_TRN WHERE REQ_NO = :REQ_NO)";

		db.update(query1, param);
		db.update(query2, param);

	}

	public void setVpd(Long pCompanyNo) {
		SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_VPD_CONTEXT") // Oracle
																											// package
																											// name
				.withProcedureName("P_SET_CONTEXT"); // Procedure name

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("p_company_no", pCompanyNo);

		jdbcCall.execute(params);
	}

	@Override
	public String getInReqId(InReq master) {
		Map<String, Object> param = new HashMap();
		param.put("P_REQ_ID", master.REQ_ID);
		param.put("P_SUBMENU_ID", "IN_1090");
		param.put("P_REQ_DATE", master.REQ_DATE);

		String id = spRepo.callFunctionString("FG_IN_COMM_GENERATE_REQ_ID", param);
		return id;
	}

}
