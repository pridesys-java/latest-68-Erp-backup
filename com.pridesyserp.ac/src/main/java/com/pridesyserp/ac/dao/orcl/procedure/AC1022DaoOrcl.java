/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.dao.AC1022Dao;
import com.pridesyserp.ac.model.CheckSetup;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;

import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class AC1022DaoOrcl implements AC1022Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	private JdbcTemplate dbTemplate;
	@Autowired
	private KeyDao keyDao;
	@Autowired
	AuthService auth;

	@Autowired
	SpRepo spRepo;

	@Autowired
	public AC1022DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;

	}

	@Override
	public Map createChequeSetup(String CheckBookId, String bankAccNo, String CheckCount, String FirstCheckNo,
			Long VtypeNo, Long Status, Long EmpNo, String alias, Long CompanyNo) {

		// SimpleJdbcCall call = new
		// SimpleJdbcCall(dbTemplate).withProcedureName("P_CREATE_CHEQUE_SETUP");
		SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1022_CREATE_CHEQUE_SETUP");
		SqlParameterSource in = new MapSqlParameterSource().addValue("p_checkbook_id", CheckBookId, Types.VARCHAR)
				.addValue("p_bank_acc_no", bankAccNo, Types.VARCHAR)
				.addValue("p_check_count", CheckCount, Types.VARCHAR)
				.addValue("p_first_check_no", FirstCheckNo, Types.VARCHAR).addValue("p_vtype_no", VtypeNo, Types.BIGINT)
				.addValue("p_emp_no", EmpNo, Types.BIGINT).addValue("P_ALIAS", alias, Types.VARCHAR)
				.addValue("p_company_no", CompanyNo, Types.BIGINT).addValue("p_status", Status, Types.BIGINT)
				.addValue("p_msg", null, Types.VARCHAR).addValue("P_OUT_CHECKBOOKID", null, Types.VARCHAR)
				.addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
				.addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT);

		Map<String, Object> result = call.execute(in);
		return result;
	}

	@Override
	@Transactional
	public Map removeChequeSetup(String bankAccNo, String ChecqueBookId) {
		try {
			SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1022_DELETE_CHEQUE_SETUP");
			SqlParameterSource in = new MapSqlParameterSource().addValue("P_BANK_ACC_NO", bankAccNo, Types.VARCHAR)
					.addValue("P_CHECKBOOK_ID", ChecqueBookId, Types.VARCHAR).addValue("P_MSG", null, Types.VARCHAR);

			Map<String, Object> result = call.execute(in);
			return result;

		} catch (DataAccessException ex) {

			Throwable cause = ex.getCause();

			if (cause instanceof SQLException) {
				throw new RuntimeException("Cheque Book cannot Delete. It may value found in child table for "
						+ "Bank Acc No.: "+bankAccNo+ " and Checque Book Id: "+ChecqueBookId);
			}
			throw new RuntimeException("Data Access Exception occurred: " + ex.getMessage());
		}
	}

	@Override
	public CheckSetup saveCheckSetups(CheckSetup checkSetup) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("CHECK_NO", checkSetup.CHECK_NO);
		params.put("CHECK_ID", checkSetup.CHECK_ID);
		params.put("PREPARE_DATE", checkSetup.PREPARE_DATE);
		params.put("STATUS", checkSetup.STATUS);
		params.put("DESCR", checkSetup.DESCR);
		params.put("CHEQUE_TYPE", checkSetup.CHEQUE_TYPE);
		params.put("ACTIVE_STAT", checkSetup.ACTIVE_STAT);
		params.put("BANKDTL_NO", checkSetup.BANKDTL_NO);
		params.put("CHECKBOOK_ID", checkSetup.CHECKBOOK_ID);
		params.put("VTYPE_NO", checkSetup.VTYPE_NO);
		params.put("AUTO_CHECKBOOK_ID", checkSetup.AUTO_CHECKBOOK_ID);
		params.put("ALIAS", checkSetup.ALIAS);
		params.put("BANK_ACC_NO", checkSetup.BANK_ACC_NO);
		params.put("IN_ACTIVE_REASON", checkSetup.IN_ACTIVE_REASON);
		params.put("SS_CREATOR", checkSetup.SS_CREATOR);
		params.put("SS_CREATED_ON", checkSetup.SS_CREATED_ON);

		params.put("SS_OG_NO", checkSetup.SS_OG_NO);
		params.put("SS_CREATOR", checkSetup.SS_CREATOR);
		params.put("SS_OG_NO", checkSetup.SS_OG_NO);
		params.put("SS_MODIFIER", checkSetup.SS_MODIFIER);
		params.put("COMPANY_NO", checkSetup.COMPANY_NO);

		if (checkSetup.SQL_STATE == KEY.SQL_INSERT) {

			// sequence generate
			// Map<String, Object> params1 = new HashMap<>();
			// checkSetup.CHECK_NO = db.queryForObject(" SELECT S_AC_CHECKSETUP.NEXTVAL FROM
			// DUAL ", params1, String.class);
			checkSetup.CHECK_NO = String.valueOf(keyDao.getPk("AC_CHECKSETUP"));
			params.put("CHECK_NO", checkSetup.CHECK_NO);
			sql.append("    INSERT INTO AC_CHECKSETUP (");
			sql.append("    CHECK_NO,");
			sql.append("    CHECK_ID,");
			sql.append("    PREPARE_DATE,");
			sql.append("    STATUS,");
			sql.append("    DESCR,");
			sql.append("    ACTIVE_STAT,");
			sql.append("    BANKDTL_NO,");
			sql.append("    CHECKBOOK_ID,");
			sql.append("    VTYPE_NO,");
			sql.append("    IN_ACTIVE_REASON,");
			sql.append("    SS_CREATOR,");
			sql.append("    SS_CREATED_ON,");
			sql.append("    SS_OG_NO )");
			sql.append("    VALUES ( :CHECK_NO,");
			sql.append("    :CHECK_ID,");
			sql.append("    :PREPARE_DATE,");
			sql.append("    :CHEQUE_TYPE,");
			sql.append("    :STATUS,");
			sql.append("    :DESCR,");
			sql.append("    :ACTIVE_STAT,");
			sql.append("    :BANKDTL_NO,");
			sql.append("    :CHECKBOOK_ID,");
			sql.append("    :VTYPE_NO,");
			sql.append("   :IN_ACTIVE_REASON,");
			sql.append("    :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("    :SS_OG_NO )");

			db.update(sql.toString(), params);
			checkSetup.SQL_STATE = KEY.SQL_UPDATE;

		} else if (checkSetup.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("    UPDATE AC_CHECKSETUP SET ");
			sql.append("    CHECK_ID = :CHECK_ID,");
			sql.append("    PREPARE_DATE = :PREPARE_DATE,");
			// sql.append(" CHEQUE_TYPE = :CHEQUE_TYPE,");
			sql.append("    STATUS = :STATUS,");
			sql.append("    DESCR = :DESCR,");
			sql.append("    ACTIVE_STAT = :ACTIVE_STAT,");
			sql.append("    BANKDTL_NO = :BANKDTL_NO,");
			sql.append("    CHECKBOOK_ID = :CHECKBOOK_ID,");
			sql.append("    VTYPE_NO = :VTYPE_NO,");
			sql.append("    IN_ACTIVE_REASON = :IN_ACTIVE_REASON,");
			sql.append("    SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_CREATED_ON = :SS_CREATED_ON,");
			// sql.append(" SS_OG_NO = :SS_OG_NO");
			sql.append("    WHERE CHECK_NO = :CHECK_NO");
			db.update(sql.toString(), params);

		} else if (checkSetup.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM AC_CHECKSETUP WHERE CHECK_NO = :CHECK_NO");
			db.update(sql.toString(), params);
		}
		return checkSetup;
	}

	@Override
	public String generateChkBookId(CheckSetup master) {

		Map<String, Object> param = new HashMap();
		param.put("P_ALIAS", master.ALIAS);
		param.put("P_BANK_ACC_NO", master.BANK_ACC_NO);

		master.CHECKBOOK_ID = spRepo.callFunctionString("FG_HR_1062_SCHEDULEPOL_COUNT", param);
		return master.CHECKBOOK_ID;

	}

}
