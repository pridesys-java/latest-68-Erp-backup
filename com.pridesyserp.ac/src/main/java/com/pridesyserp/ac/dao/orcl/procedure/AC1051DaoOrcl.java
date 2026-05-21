/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1051Dao;
import com.pridesyserp.ac.model.QJournalDtls;
import com.pridesyserp.ac.model.QJournalSetup;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.sql.Types;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Repository
public class AC1051DaoOrcl implements AC1051Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	private JdbcTemplate dbTemplate;

	@Autowired
	@Lazy
	private KeyDao keyDao;
	@Autowired
	AuthService auth;

	@Autowired
	public AC1051DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;

	}

	@Override
	public QJournalSetup saveQJournalSetup(QJournalSetup qJournalSetup) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("QJ_NO", qJournalSetup.QJ_NO);
		params.put("QJ_NAME", qJournalSetup.QJ_NAME);
		params.put("DESCR", qJournalSetup.DESCR);
		params.put("COMPANY_NO", qJournalSetup.COMPANY_NO);
		params.put("VTYPE_NO", qJournalSetup.VTYPE_NO);
		params.put("V_DATE", qJournalSetup.V_DATE);
		params.put("V_ID", qJournalSetup.V_ID);

		params.put("SS_CREATOR", qJournalSetup.SS_CREATOR);
		params.put("SS_OG_NO", qJournalSetup.SS_OG_NO);
		params.put("SS_MODIFIER", qJournalSetup.SS_MODIFIER);
		params.put("SS_CREATED_ON", qJournalSetup.SS_CREATED_ON);
		params.put("BA_NO", qJournalSetup.BA_NO);

		if (qJournalSetup.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// qJournalSetup.QJ_NO = db.queryForObject(" SELECT S_AC_QJOURNAL_SETUP.NEXTVAL
			// FROM DUAL ", params1, String.class);
			qJournalSetup.QJ_NO = String.valueOf(keyDao.getPk("AC_QJOURNAL_SETUP"));
			params.put("QJ_NO", qJournalSetup.QJ_NO);
			sql.append("   INSERT INTO AC_QJOURNAL_SETUP (");
			sql.append("   QJ_NO,");
			sql.append("   QJ_NAME,");
			sql.append("   DESCR,");
			sql.append("   COMPANY_NO,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   SS_OG_NO,");
			sql.append("   BA_NO,");
			sql.append("   VTYPE_NO )");
			sql.append("   VALUES ( :QJ_NO,");
			sql.append("   :QJ_NAME,");
			sql.append("   :DESCR,");
			sql.append("   :COMPANY_NO,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :SS_OG_NO,");
			sql.append("   :BA_NO,");
			sql.append("   :VTYPE_NO )");
			db.update(sql.toString(), params);
			qJournalSetup.SQL_STATE = KEY.SQL_UPDATE;
		} else if (qJournalSetup.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append(" UPDATE AC_QJOURNAL_SETUP SET ");
			sql.append(" QJ_NAME = :QJ_NAME,");
			sql.append(" DESCR = :DESCR,");
			sql.append(" COMPANY_NO = :COMPANY_NO,");
			sql.append(" SS_MODIFIER = :SS_MODIFIER,");
			sql.append(" BA_NO = :BA_NO,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" VTYPE_NO = :VTYPE_NO");
			sql.append(" WHERE QJ_NO = :QJ_NO");

			db.update(sql.toString(), params);
		} else if (qJournalSetup.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_QJOURNAL_SETUP WHERE QJ_NO = :QJ_NO");
			db.update(sql.toString(), params);
		}

		qJournalSetup.QJ_NUMBER = qJournalSetup.QJ_NO;
		return qJournalSetup;
	}

	@Override
	public QJournalDtls saveQJournalDtls(QJournalDtls qJDtls) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("QJDTL_NO", qJDtls.QJDTL_NO);
		params.put("QJ_NO", qJDtls.QJ_NO);
		params.put("ACC_NO", qJDtls.ACC_NO);
		params.put("NARRATION", qJDtls.NARRATION);
		params.put("DR", qJDtls.DR);
		params.put("CR", qJDtls.CR);
		params.put("SS_CREATOR", qJDtls.SS_CREATOR);
		params.put("COMPANY_NO", qJDtls.COMPANY_NO);
		params.put("COST_NO", qJDtls.COST_NO);
		params.put("CUR_NO", qJDtls.CUR_NO);
		params.put("EXCHANG_RATE", qJDtls.EXCHANG_RATE);
		params.put("UPD_REC_FLG", qJDtls.UPD_REC_FLG);
		params.put("REF_NO", qJDtls.REF_NO);
		params.put("BA_NO", qJDtls.BA_NO);
		params.put("ACC_NAME", qJDtls.ACC_NAME);
		params.put("COST_NAME", qJDtls.COST_NAME);
		params.put("CUR_NAME", qJDtls.CUR_NAME);
		params.put("BA_NAME", qJDtls.BA_NAME);
		params.put("REF_NAME", qJDtls.REF_NAME);
		params.put("DR_CR", qJDtls.DR_CR);
		params.put("DR_EX", qJDtls.DR_EX);
		params.put("CR_EX", qJDtls.CR_EX);
		params.put("DUE_DATE", qJDtls.DUE_DATE);
		params.put("INVOICE_NO", qJDtls.INVOICE_NO);

		params.put("SS_MODIFIER", qJDtls.SS_MODIFIER);

		if (qJDtls.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// qJDtls.QJDTL_NO = db.queryForObject(" SELECT S_AC_QJOURNAL_SETUP_DTL.NEXTVAL
			// FROM DUAL ", params1, String.class);
			qJDtls.QJDTL_NO = String.valueOf(keyDao.getPk("AC_QJOURNAL_SETUP_DTL"));
			params.put("QJDTL_NO", qJDtls.QJDTL_NO);
			sql.append("   INSERT INTO AC_QJOURNAL_SETUP_DTL (");
			sql.append("   QJDTL_NO,");
			sql.append("   QJ_NO,");
			sql.append("   ACC_NO,");
			sql.append("   NARRATION,");
			sql.append("   DR,");
			sql.append("   CR,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   COMPANY_NO,");
			sql.append("   COST_NO,");
			sql.append("   CUR_NO,");
			sql.append("   EXCHANG_RATE,");
			sql.append("   UPD_REC_FLG,");
			sql.append("   REF_NO,");
			sql.append("   DUE_DATE,");
			sql.append("   INVOICE_NO,");
			sql.append("   BA_NO )");
			sql.append("   VALUES ( :QJDTL_NO,");
			sql.append("   :QJ_NO,");
			sql.append("   :ACC_NO,");
			sql.append("   :NARRATION,");
			sql.append("   :DR,");
			sql.append("   :CR,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :COMPANY_NO,");
			sql.append("   :COST_NO,");
			sql.append("   :CUR_NO,");
			sql.append("   :EXCHANG_RATE,");
			sql.append("   :UPD_REC_FLG,");
			sql.append("   :REF_NO,");
			sql.append("   :DUE_DATE,");
			sql.append("   :INVOICE_NO,");
			sql.append("   :BA_NO )");

			db.update(sql.toString(), params);
			qJDtls.SQL_STATE = KEY.SQL_UPDATE;

		} else if (qJDtls.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append(" UPDATE AC_QJOURNAL_SETUP_DTL SET ");
			sql.append(" QJ_NO = :QJ_NO,");
			sql.append(" ACC_NO = :ACC_NO,");
			sql.append(" NARRATION = :NARRATION,");
			sql.append(" DR = :DR,");
			sql.append(" CR = :CR,");
			sql.append(" SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			// sql.append(" COMPANY_NO = :COMPANY_NO,");
			sql.append(" COST_NO = :COST_NO,");
			sql.append(" CUR_NO = :CUR_NO,");
			sql.append(" EXCHANG_RATE = :EXCHANG_RATE,");
			sql.append(" UPD_REC_FLG = :UPD_REC_FLG,");
			sql.append(" REF_NO = :REF_NO,");
			sql.append(" DUE_DATE = :DUE_DATE,");
			sql.append(" INVOICE_NO = :INVOICE_NO,");
			sql.append(" BA_NO = :BA_NO");
			sql.append(" WHERE QJDTL_NO = :QJDTL_NO");

			db.update(sql.toString(), params);

		} else if (qJDtls.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_QJOURNAL_SETUP_DTL WHERE QJDTL_NO = :QJDTL_NO");
			db.update(sql.toString(), params);
		}

		return qJDtls;
	}

	@Override
	@Transactional
	public Map createAutoVoucher(Long qjNo, Date postDate, Long vtypeNo, String desc, Long vBaNo, Long empNo,
			Long companyNo) {

		SimpleJdbcCall call_vpd = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA")
				.withProcedureName("P_SET_REPORT_CONTEXT");
		SqlParameterSource in_vpd = new MapSqlParameterSource().addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
		call_vpd.execute(in_vpd);

		SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1051_AUTO_VOUCHER_CREATE");
//        SqlParameterSource in = new MapSqlParameterSource()
		MapSqlParameterSource in = new MapSqlParameterSource().addValue("P_QJ_NO", qjNo, Types.BIGINT)
				.addValue("P_POST_DATE", postDate, Types.DATE).addValue("P_VTYPE_NO", vtypeNo, Types.BIGINT)
				.addValue("P_DESC", desc, Types.VARCHAR).addValue("P_SS_CREATOR", empNo, Types.BIGINT)
				.addValue("P_SS_CREATOR_ON", new Date(Calendar.getInstance().getTimeInMillis()), Types.DATE)
				.addValue("P_SS_OG_NO", companyNo, Types.BIGINT).addValue("P_VOUCHER_CODE", "", Types.VARCHAR)
				.addValue("P_V_BA_NO", vBaNo, Types.BIGINT).addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
				.addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT);

		System.out.println(in.getValues());

		Map<String, Object> result = call.execute(in);
		return result;
	}

	// pro_auto_voucher_create

	@Override
	@Transactional
	public String qJournalDelete(String qjNo) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> parms = new HashMap<>();
		sql = new StringBuilder();
		sql.append(" DELETE FROM  AC_QJOURNAL_SETUP_DTL  WHERE QJ_NO =:QJ_NO ");
		parms.put("QJ_NO", qjNo);
		db.update(sql.toString(), parms);
		sql = new StringBuilder();
		sql.append(" DELETE FROM  AC_QJOURNAL_SETUP   WHERE QJ_NO=:QJ_NO");
		parms.put("QJ_NO", qjNo);
		db.update(sql.toString(), parms);
		return null;
		// return true;
	}

	public void checkInvoiceDuplicate(QJournalSetup setup, QJournalDtls dtl) {

		if (dtl.INVOICE_NO != null && dtl.ACC_NO != null) {

			Map<String, Object> param = new HashMap<>();
			param.put("INVOICE_NO", dtl.INVOICE_NO);
			param.put("ACC_NO", dtl.ACC_NO);
			param.put("VTYPE_NO", setup.VTYPE_NO);

			String sql = "SELECT COUNT(*) FROM AC_QJOURNAL_SETUP V, AC_QJOURNAL_SETUP_DTL VD  WHERE V.QJ_NO = VD.QJ_NO AND VD.ACC_NO = :ACC_NO AND VD.INVOICE_NO = :INVOICE_NO AND V.VTYPE_NO = :VTYPE_NO";

			int count = db.queryForObject(sql, param, Integer.class);

			if (count > 0) {
				throw new IllegalArgumentException("Same ACC_NO and INVOICE_NO already exist!");
			}
		}
	}
}
