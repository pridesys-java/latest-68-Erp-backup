/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1022Dao;
import com.pridesyserp.sl.dao.SL1027Dao;
import com.pridesyserp.sl.dto.SL1027PostUnpostValidaton;
import com.pridesyserp.sl.dto.SL1027PostVaoucher;
import com.pridesyserp.sl.jpa.entity.SlReturn;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.SqlInOutParameter;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
@RequiredArgsConstructor
public class SL1027DaoOrcl implements SL1027Dao {

	private static Logger logger = LoggerFactory.getLogger(SL1027DaoOrcl.class);
	private final NamedParameterJdbcTemplate db;

	private final SpRepo spRepo;

	private final AuthService auth;

	@Override
	public Map<String, Object> generateSlPostVoucher(SL1027PostVaoucher dto) {
		long startTime = System.currentTimeMillis();
		Map<String, Object> result;

		try {
			SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate())
					.withProcedureName("PS_SL1027_POST_VOUCHER")
					.declareParameters(new SqlOutParameter("P_OUT_CODE", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_OUT_MSG", java.sql.Types.VARCHAR),
							new SqlOutParameter("P_V_ID", java.sql.Types.VARCHAR), // OUT parameter
							new SqlInOutParameter("P_V_NO", java.sql.Types.NUMERIC), // IN OUT
							new SqlInOutParameter("P_AC_POST_FLAG", java.sql.Types.NUMERIC), // IN OUT
							new SqlInOutParameter("P_GL_POSTDATE", java.sql.Types.DATE), // IN OUT
							new SqlParameter("P_VOID_POST_FLAG", java.sql.Types.NUMERIC),
							new SqlParameter("P_CASH_POST_FLAG", java.sql.Types.NUMERIC),
							new SqlParameter("P_SC_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_CUSTOMER_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_ACC_NO", java.sql.Types.NUMERIC),
							new SqlParameter("P_SUBMIT_BU_NO", java.sql.Types.NUMERIC),
							new SqlParameter("G_COMPANY_NO", java.sql.Types.NUMERIC),
							new SqlParameter("G_USER_NO", java.sql.Types.NUMERIC));

			MapSqlParameterSource paramSource = new MapSqlParameterSource()
					.addValue("P_V_NO", dto.P_V_NO != null ? dto.P_V_NO : null)
					.addValue("P_AC_POST_FLAG", dto.P_AC_POST_FLAG != null ? dto.P_AC_POST_FLAG : null)
					.addValue("P_GL_POSTDATE",
							dto.P_GL_POSTDATE != null ? new java.sql.Date(dto.P_GL_POSTDATE.getTime()) : null)
					.addValue("P_VOID_POST_FLAG", dto.P_VOID_POST_FLAG != null ? dto.P_VOID_POST_FLAG : null)
					.addValue("P_CASH_POST_FLAG", dto.P_CASH_POST_FLAG != null ? dto.P_CASH_POST_FLAG : null)
					.addValue("P_SC_NO", dto.P_SC_NO != null ? dto.P_SC_NO : null)
					.addValue("P_CUSTOMER_NO", dto.P_CUSTOMER_NO != null ? dto.P_CUSTOMER_NO : null)
					.addValue("P_ACC_NO", dto.P_ACC_NO != null ? dto.P_ACC_NO : null)
					.addValue("P_SUBMIT_BU_NO", dto.P_SUBMIT_BU_NO != null ? dto.P_SUBMIT_BU_NO : null)
					.addValue("G_COMPANY_NO", auth.getCompanyNo()).addValue("G_USER_NO", auth.getUserNo());

			System.out.println(paramSource.getValues());
			result = jdbcCall.execute(paramSource);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error executing stored procedure: " + e.getMessage(), e);
		} finally {
			long endTime = System.currentTimeMillis();
			System.out.println("Execution time: " + (endTime - startTime) + " ms");
		}
		return result;
	}

	@Override
	public Map postUnpostValidation(SL1027PostUnpostValidaton dto) {
		Map<String, Object> param = new HashMap();
		Map result = new HashMap();

		param.put("P_OUT_CODE", null);
		param.put("P_OUT_MSG", null);
		param.put("P_OUT_POST_FLAG", null);

		param.put("P_AC_POST_FLAG", dto.P_AC_POST_FLAG);
		param.put("P_VOID_POST_FLAG", dto.P_VOID_POST_FLAG);
		param.put("P_CASH_POST_FLAG", dto.P_CASH_POST_FLAG);
		param.put("P_GL_POSTDATE", dto.P_GL_POSTDATE != null ? new java.sql.Date(dto.P_GL_POSTDATE.getTime()) : null);
		param.put("P_SC_NO", dto.P_SC_NO);
		param.put("P_CUSTOMER_NO", dto.P_CUSTOMER_NO);
		param.put("P_ACC_NO", dto.P_ACC_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		try {
			result = spRepo.callProcedure(null, "PS_SL1027_POST_UNPOST_VALIDATION", param);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;

	}

	public void setVpd(Long pCompanyNo) {
		SimpleJdbcCall jdbcCall = new SimpleJdbcCall(db.getJdbcTemplate()).withCatalogName("K_VPD_CONTEXT") // Oracle
																											// package
																											// name
				.withProcedureName("P_SET_CONTEXT"); // Procedure name

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("p_company_no", pCompanyNo);

		jdbcCall.execute(params);
	}

}
