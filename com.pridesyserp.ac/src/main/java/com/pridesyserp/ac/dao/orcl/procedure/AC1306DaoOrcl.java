/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1306Dao;
import com.pridesyserp.ac.jpa.entity.AcMoneyadjustMstr;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Kawshik Banerjee
 */

@RequiredArgsConstructor
@Repository
public class AC1306DaoOrcl implements AC1306Dao {

	private final NamedParameterJdbcTemplate db;
	private final AuthService authService;
	private final SpRepo spRepo;

	@Override
	public boolean deleteByData(AcMoneyadjustMstr data) {
		try {
			boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();

			db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
			Map<String, Object> params = new HashMap<>();
			params.put("MONEYADJUST_MSTR_NO", data.MONEYADJUST_MSTR_NO);
			params.put("COMPANY_NO", data.COMPANY_NO);

			String sqldtlDist = "DELETE FROM AC_MONEYADJUST_DIST WHERE MONEYADJUST_MSTR_NO=:MONEYADJUST_MSTR_NO and COMPANY_NO=:COMPANY_NO";
			try {
				db.update(sqldtlDist, params);
			} catch (Exception e) {
				throw AppEx.get(AppEx.NOT_VALID, e.getMessage());
			}

			String sqldtl = "DELETE FROM AC_MONEYADJUST WHERE MONEYADJUST_MSTR_NO=:MONEYADJUST_MSTR_NO and COMPANY_NO=:COMPANY_NO";
			try {
				db.update(sqldtl, params);
			} catch (Exception e) {
				throw AppEx.get(AppEx.NOT_VALID, e.getMessage());
			}

			String sqlMst = "DELETE FROM AC_MONEYADJUST_MSTR WHERE PENSION_BANK_NO=:PENSION_BANK_NO";
			try {
				db.update(sqlMst, params);
			} catch (Exception e) {
				throw AppEx.get(AppEx.NOT_VALID, e.getMessage());
			}
			db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
			return true;
		} catch (SQLException ex) {
			Logger.getLogger(AC1306DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
			throw AppEx.get(AppEx.SQL_EXCEPTION, ex.getMessage());
		}
	}

	@Override
	public String generateId(AcMoneyadjustMstr data) {
		Map<String, Object> map = new HashMap<String, Object>();

		map.put("P_PK_NO", data.MONEYADJUST_MSTR_NO);
		map.put("P_SUBMENU_ID", "AC_1306");
		map.put("P_SYSDATE", data.MONEYADJUST_MSTR_DATE);
		map.put("P_PREFIX_CHAR", null);
		map.put("G_COMPANY_NO", authService.getCompanyNo());
		map.put("G_USER_NO", authService.getUserNo());

		String result = spRepo.callFunctionString("FG_AC_COMM_GEN_ID", map);
		return result;
	}
}
