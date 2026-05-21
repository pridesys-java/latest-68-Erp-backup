/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.*;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;

import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Jubayer
 */
@Repository
public class AC1004DaoOrcl implements AC1004Dao {

	private NamedParameterJdbcTemplate db;
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private JdbcTemplate dbTemplate;
	@Autowired
	AuthService auth;
	@Autowired
	SpRepo spRepo;

	@Autowired
	public AC1004DaoOrcl(NamedParameterJdbcTemplate _db, JdbcTemplate _jdbcTemplate) {
		this.db = _db;
		this.jdbcTemplate = _jdbcTemplate;
	}

	@Override
	public Voucher saveVoucher(Voucher voucher) {

		if (voucher.SQL_STATE == KEY.SQL_INSERT) {
			StringBuilder sql = new StringBuilder();
			sql.append(" SELECT F_SEQUENCE('S_AC_VOUCHER') V_NO, F_VID (:VTYPE_NO, :V_DATE,'AC') V_ID FROM DUAL ");
			Map<String, Object> parms = new HashMap<String, Object>();
			parms.put("VTYPE_NO", voucher.VTYPE_NO);
			parms.put("V_DATE", voucher.V_DATE);

			Map result = db.queryForMap(sql.toString(), parms);
			parms.putAll(result);
			voucher.V_NO = ParserUtils.getBigDecimal(result, "V_NO").toString();
			voucher.V_ID = ParserUtils.getString(result, "V_ID");
			voucher.SQL_STATE = KEY.SQL_UNCHANGE;

			if (voucher.POST_FLG == 1) {
				voucher.CHECK_DATE = voucher.CHECK_DATE;
				voucher.POST_BY = auth.getUserNo();
				voucher.CHECK_BY = auth.getUserNo();
				voucher.POST_DATE = voucher.POST_DATE;
				// voucher.CHECK_FLAG = voucher.CHECK_FLAG;
			} else if (voucher.POST_FLG == 0) {
				voucher.CHECK_DATE = null;
				voucher.POST_BY = null;
				voucher.CHECK_BY = null;
				voucher.POST_DATE = null;
			}

			sql = new StringBuilder();
			sql.append(" INSERT INTO AC_VOUCHER ");
			sql.append(
					" ( V_NO, V_ID, VTYPE_NO, V_DATE, MODULE, NARRATION, VOID_FLAG, PAID_TO, RECEIVE_FROM,CHECK_DATE,CHECK_BY,POST_FLG,POST_DATE,POST_BY,  SS_CREATOR, SS_CREATED_ON, COMPANY_NO, SS_OG_NO, V_BA_NO, STATUS_NO, NEXT_STATUS_NO) VALUES ");
			sql.append(
					" (:V_NO,:V_ID,:VTYPE_NO,:V_DATE, 'AC',   :NARRATION,:VOID_FLAG,:PAID_TO,:RECEIVE_FROM,:CHECK_DATE,:CHECK_BY,:POST_FLG,:POST_DATE,:POST_BY,:SS_CREATOR,  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),  :SS_OG_NO,:SS_OG_NO, :V_BA_NO, :STATUS_NO, :NEXT_STATUS_NO) ");
			parms.put("NARRATION", voucher.NARRATION);
			parms.put("VOID_FLAG", voucher.VOID_FLAG);
			parms.put("PAID_TO", voucher.PAID_TO);
			parms.put("RECEIVE_FROM", voucher.RECEIVE_FROM);
			parms.put("COST_NO", voucher.COST_NO);

			parms.put("POST_FLG", voucher.POST_FLG);
			parms.put("POST_DATE", voucher.POST_DATE);
			parms.put("POST_BY", voucher.POST_BY);
			parms.put("CHECK_DATE", voucher.CHECK_DATE);
			parms.put("CHECK_BY", voucher.CHECK_BY);
			parms.put("PREPARED_DATE", voucher.PREPARED_DATE);
			parms.put("PREPARED_BY", voucher.PREPARED_BY);
			parms.put("CHECK_BY_NAME", voucher.CHECK_BY_NAME);
			parms.put("CHECK_FLAG", voucher.CHECK_FLAG);
			parms.put("APPROVE_BY", voucher.APPROVE_BY);
			parms.put("APPROVE_DATE", voucher.APPROVE_DATE);

			parms.put("SS_CREATOR", voucher.SS_CREATOR);
			parms.put("SS_OG_NO", voucher.SS_OG_NO);
			parms.put("COMPANY_NO", voucher.COMPANY_NO);
			parms.put("V_BA_NO", voucher.V_BA_NO);
			parms.put("STATUS_NO", voucher.STATUS_NO);
			parms.put("NEXT_STATUS_NO", voucher.NEXT_STATUS_NO);

			db.update(sql.toString(), parms);

		} else if (voucher.SQL_STATE == KEY.SQL_UPDATE) {
			StringBuilder sql = new StringBuilder();
			Map<String, Object> parms = new HashMap<String, Object>();
			sql = new StringBuilder();
			sql.append(" UPDATE AC_VOUCHER SET ");
			sql.append(" V_ID = :V_ID,");
			sql.append(" VTYPE_NO = :VTYPE_NO,");
			sql.append(" V_DATE = :V_DATE,");
			sql.append(" MODULE = :MODULE,");
			sql.append(" NARRATION = :NARRATION,");
			sql.append(" VOID_FLAG = :VOID_FLAG,");
			sql.append(" PAID_TO = :PAID_TO,");
			sql.append(" V_BA_NO = :V_BA_NO,");
			sql.append(" RECEIVE_FROM = :RECEIVE_FROM,");
			sql.append(" POST_FLG = :POST_FLG,");
			sql.append(" SS_MODIFIER = :SS_MODIFIER,");
			sql.append(" STATUS_NO = :STATUS_NO,");
			sql.append(" NEXT_STATUS_NO = :NEXT_STATUS_NO,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			sql.append(" WHERE V_NO = :V_NO");

			parms.put("V_ID", voucher.V_ID);
			parms.put("V_NO", voucher.V_NO);
			parms.put("VTYPE_NO", voucher.VTYPE_NO);
			parms.put("V_DATE", voucher.V_DATE);
			parms.put("MODULE", "AC");
			parms.put("NARRATION", voucher.NARRATION);
			parms.put("VOID_FLAG", voucher.VOID_FLAG);
			parms.put("PAID_TO", voucher.PAID_TO);
			parms.put("RECEIVE_FROM", voucher.RECEIVE_FROM);
			parms.put("POST_FLG", voucher.POST_FLG);
			parms.put("POST_BY", voucher.POST_BY);
			parms.put("CHECK_BY", voucher.CHECK_BY);
			parms.put("CHECK_DATE", voucher.CHECK_DATE);
			parms.put("POST_DATE", voucher.POST_DATE);
			parms.put("COMPANY_NO", voucher.COMPANY_NO);
			parms.put("SS_MODIFIER", voucher.SS_MODIFIER);
			parms.put("SS_OG_NO", voucher.SS_OG_NO);
			parms.put("STATUS_NO", voucher.STATUS_NO);
			parms.put("NEXT_STATUS_NO", voucher.NEXT_STATUS_NO);
			parms.put("V_BA_NO", voucher.V_BA_NO);

			db.update(sql.toString(), parms);

		}
		return voucher;
	}

	@Override
	public Map saveVoucherDtl(Voucher voucher) {
		Map<String, Object> result = new HashMap<>();
		Double comulativeDr = 0d;
		Double comulativeCr = 0d;
		Double dr = 0d;
		Double cr = 0d;

		for (VoucherDtl voucherDtl : voucher.voucherDtlList) {
			Map<String, Object> params = new HashMap<>();
			params.put("V_NO", voucher.V_NO);
			params.put("ACC_NO", voucherDtl.ACC_NO);
			params.put("ACC_CODE", voucherDtl.ACC_CODE);
			params.put("BA_NO", voucherDtl.BA_NO);
			params.put("MAP_ACC_NO", voucherDtl.MAP_ACC_NO);
			params.put("NARRATION", voucherDtl.NARRATION);
			params.put("COST_NO", voucherDtl.COST_NO);
			params.put("REF_NO", voucherDtl.REF_NO);
			params.put("EXCHANG_RATE", voucherDtl.EXCHANG_RATE);
			params.put("CUR_NO", voucherDtl.CUR_NO);
			params.put("VTYPE_NO", voucherDtl.VTYPE_NO);
			params.put("DR", voucherDtl.DR);
			params.put("CR", voucherDtl.CR);
			params.put("CHK_REC_NO", voucherDtl.CHK_REC_NO);
			params.put("CHK_REC_DATE", voucherDtl.CHK_REC_DATE);
			params.put("CHEQUE_NO", voucherDtl.CHEQUE_NO);
			params.put("CHEQUE_DATE", voucherDtl.CHEQUE_DATE);
			params.put("BANK_NAME", voucherDtl.BANK_NAME);
			params.put("BANK_ACCNO", voucherDtl.BANK_ACCNO);
			params.put("CHK_DEP_DATE", voucherDtl.CHK_DEP_DATE);
			params.put("CHK_VOID_DATE", voucherDtl.CHK_VOID_DATE);
			params.put("SS_CREATOR", voucher.SS_CREATOR);
			params.put("SS_OG_NO", voucher.SS_OG_NO);
			params.put("SS_MODIFIER", voucher.SS_CREATOR);
			params.put("VDTL_NO", voucherDtl.VDTL_NO);
			params.put("DR_CR", voucherDtl.DR_CR);
			params.put("ACC_PATH", voucherDtl.ACC_PATH);
			params.put("MAP_ACC_NAME", voucherDtl.MAP_ACC_NAME);
			params.put("BA_NAME", voucherDtl.BA_NAME);
			params.put("COST_NAME", voucherDtl.COST_NAME);
			params.put("REF_NAME", voucherDtl.REF_NAME);
			params.put("CUR_NAME", voucherDtl.CUR_NAME);
			params.put("VOID_FLAG", voucherDtl.VOID_FLAG);

			if (voucherDtl.VOID_FLAG != "Y") {
				voucherDtl.VOID_FLAG = "";

			}

			params.put("C_NAME_RATE", voucherDtl.C_NAME_RATE);
			params.put("DR_EX", voucherDtl.DR_EX);
			params.put("CR_EX", voucherDtl.CR_EX);
			params.put("TYPE_NAME", voucherDtl.TYPE_NAME);
			params.put("CHK_DESCRIPTION", voucherDtl.CHK_DESCRIPTION);
			params.put("INVOICE_NO", voucherDtl.INVOICE_NO);
			params.put("DUE_DATE", voucherDtl.DUE_DATE);

			StringBuilder sql = new StringBuilder();

			if (voucherDtl.SQL_STATE == KEY.SQL_INSERT) {

				checkInvoiceDuplicate(voucher, voucherDtl);

				sql = new StringBuilder();

				voucherDtl.VDTL_NO = db.queryForObject(" SELECT S_AC_VOUCHERDTL.NEXTVAL  FROM DUAL ", params,
						Long.class);
				params.put("VDTL_NO", voucherDtl.VDTL_NO);

				sql.append("  INSERT INTO AC_VOUCHERDTL (VDTL_NO,");
				sql.append("                          V_NO,");
				sql.append("                          ACC_NO,");
				sql.append("                          BA_NO,");
//            sql.append("                          MAP_ACC_NO,");
				sql.append("                          NARRATION,");
				sql.append("                          COST_NO,");
				sql.append("                          REF_NO,");
				sql.append("                          EXCHANG_RATE,");
				sql.append("                          CUR_NO,");
				sql.append("                          DR,");
				sql.append("                          CR,");
				sql.append("                          CHK_REC_NO,");
				sql.append("                          CHK_DESCRIPTION,");
				sql.append("                          CHK_REC_DATE,");
				sql.append("                          CHEQUE_NO,");
				sql.append("                          CHEQUE_DATE,");
				sql.append("                          BANK_NAME,");
				sql.append("                          BANK_ACCNO,");
				sql.append("                          CHK_DEP_DATE,");
				sql.append("                          CHK_VOID_DATE,");
				sql.append("                          VOID_FLAG,");
				sql.append("                          SS_CREATOR,");
				sql.append("                          SS_CREATED_ON,");
				sql.append("                          COMPANY_NO,");
				sql.append("                          SS_OG_NO,");
				sql.append("                          INVOICE_NO,");
				sql.append("                          DUE_DATE)");
				sql.append("      VALUES ( :VDTL_NO,");
				sql.append("              :V_NO,");
				sql.append("              :ACC_NO,");
				sql.append("              :BA_NO,");
//            sql.append("              :MAP_ACC_NO,");
				sql.append("              :NARRATION,");
				sql.append("              :COST_NO,");
				sql.append("              :REF_NO,");
				sql.append("              :EXCHANG_RATE,");
				sql.append("              :CUR_NO,");
				sql.append("              :DR,");
				sql.append("              :CR,");
				sql.append("              :CHK_REC_NO,");
				sql.append("              :CHK_DESCRIPTION,");
				sql.append("              :CHK_REC_DATE,");
				sql.append("              :CHEQUE_NO,");
				sql.append("              :CHEQUE_DATE,");
				sql.append("              :BANK_NAME,");
				sql.append("              :BANK_ACCNO,");
				sql.append("              :CHK_DEP_DATE,");
				sql.append("              :CHK_VOID_DATE,");
				sql.append("               :VOID_FLAG,");
				sql.append("              :SS_CREATOR,");
				sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
				sql.append("              :SS_OG_NO,");
				sql.append("              :SS_OG_NO,");
				sql.append("              :INVOICE_NO,");
				sql.append("              :DUE_DATE)");

				if (voucherDtl.EXCHANG_RATE == null) {
					voucherDtl.EXCHANG_RATE = 1d;
				}
				if (voucherDtl.DR == null) {
					voucherDtl.DR = 0d;
				}
				if (voucherDtl.CR == null) {
					voucherDtl.CR = 0d;
				}

				dr = voucherDtl.DR * voucherDtl.EXCHANG_RATE;
				cr = voucherDtl.CR * voucherDtl.EXCHANG_RATE;

				comulativeDr = comulativeDr + dr;
				comulativeCr = comulativeCr + cr;
			} else if (voucherDtl.SQL_STATE == KEY.SQL_UPDATE) {
				sql = new StringBuilder();
				sql.append(" UPDATE AC_VOUCHERDTL  SET ");
				sql.append(" ACC_NO=:ACC_NO,");
				sql.append(" BA_NO=:BA_NO,");
				sql.append(" NARRATION=:NARRATION,");
				sql.append(" COST_NO=:COST_NO,");
				sql.append(" REF_NO=:REF_NO,");
				sql.append(" EXCHANG_RATE=:EXCHANG_RATE,");
				sql.append(" CUR_NO=:CUR_NO,");
				sql.append(" DR=:DR,");
				sql.append(" CR=:CR,");
				sql.append(" CHK_REC_NO=:CHK_REC_NO,");
				sql.append(" CHK_DESCRIPTION=:CHK_DESCRIPTION,");
				sql.append(" CHK_REC_DATE=:CHK_REC_DATE,");
				sql.append(" CHEQUE_NO=:CHEQUE_NO,");
				sql.append(" CHEQUE_DATE=:CHEQUE_DATE,");
				sql.append(" BANK_NAME=:BANK_NAME,");
				sql.append(" BANK_ACCNO=:BANK_ACCNO,");
				sql.append(" CHK_DEP_DATE=:CHK_DEP_DATE,");
				sql.append(" CHK_VOID_DATE=:CHK_VOID_DATE,");
				sql.append(" VOID_FLAG=:VOID_FLAG,");
				sql.append(" SS_MODIFIER=:SS_MODIFIER,");
				sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
				sql.append(" INVOICE_NO=:INVOICE_NO,");
				sql.append("  DUE_DATE = :DUE_DATE");
				sql.append(" where V_NO=:V_NO and VDTL_NO=:VDTL_NO  ");

			} else if (voucherDtl.SQL_STATE == KEY.SQL_DELETE) {
				sql = new StringBuilder();
				sql.append(" delete from AC_VOUCHERDTL where V_NO=:V_NO and VDTL_NO=:VDTL_NO ");
			}

			db.update(sql.toString(), params);
			voucherDtl.SQL_STATE = KEY.SQL_UNCHANGE;
		}

		result.put("voucher", voucher);
		result.put("comulativeDr", comulativeDr);
		result.put("comulativeCr", comulativeCr);

		return result;
	}

	private void checkInvoiceDuplicate(Voucher voucher, VoucherDtl vDtl) {

		if (vDtl.INVOICE_NO != null && vDtl.ACC_NO != null) {

			Map<String, Object> param = new HashMap<>();
			param.put("INVOICE_NO", vDtl.INVOICE_NO);
			param.put("ACC_NO", vDtl.ACC_NO);
			param.put("VTYPE_NO", voucher.VTYPE_NO);

			String sql = "SELECT COUNT(*) FROM AC_VOUCHER V, AC_VOUCHERDTL VD  WHERE V.V_NO = VD.V_NO AND VD.ACC_NO = :ACC_NO AND VD.INVOICE_NO = :INVOICE_NO AND V.VTYPE_NO = :VTYPE_NO";

			int count = db.queryForObject(sql, param, Integer.class);

			if (count > 0) {
				throw new IllegalArgumentException("Same ACC_NO and INVOICE_NO already exist!");
			}
		}
	}

	@Override
	@Transactional
	public Map<String, Object> postVoucherClearing(Long COMPANY_NO, Long USER_NO, Long EMP_NO,
			Map<String, Object> params) {

		StringBuilder sql = new StringBuilder();

		SimpleJdbcCall call_vpd = new SimpleJdbcCall(jdbcTemplate).withCatalogName("K_SA")
				.withProcedureName("P_SET_REPORT_CONTEXT");
		SqlParameterSource in_vpd = new MapSqlParameterSource().addValue("P_COMPANY_NO", COMPANY_NO, Types.BIGINT);
		call_vpd.execute(in_vpd);

		Date date1 = ParserUtils.getDate(params, "POST_DATE");
		Date attnDate = ParserUtils.getDate(params, "POST_DATE");

		Long vtypeno = ParserUtils.getLong(params, "VTYPE_NO");

		SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withCatalogName("k_accounts")
				.withProcedureName("P_CREATE_VOUCHER");
		SqlParameterSource in = new MapSqlParameterSource()
				.addValue("p_voucher_type_no", ParserUtils.getLong(params, "VTYPE_NO"), Types.BIGINT)
				.addValue("p_voucher_code", null, Types.VARCHAR)
				.addValue("p_date", ParserUtils.getDate(params, "POST_DATE"), Types.DATE)
				.addValue("p_vno", null, Types.BIGINT).addValue("p_module", "AC", Types.VARCHAR)
				.addValue("p_descr", ParserUtils.getString(params, "V_NARRATION"), Types.VARCHAR)
				.addValue("p_creator", EMP_NO, Types.BIGINT).addValue("p_createon", null, Types.VARCHAR)
				.addValue("p_og_no", COMPANY_NO, Types.BIGINT).addValue("p_err", null, Types.BIGINT)
				.addValue("p_v_id", null, Types.VARCHAR);
		Map<String, Object> map = call.execute(in);

		sql.append(" UPDATE AC_VOUCHER");
		sql.append(" SET REF_V_NO = :V_NO");
		sql.append(" WHERE V_NO = :V_VNO");

		Map<String, Object> paramsObj = new HashMap<String, Object>();
		paramsObj.put("V_NO", ParserUtils.getLong(params, "V_NO"));
		paramsObj.put("V_VNO", ParserUtils.getLong(map, "p_vno"));

		db.update(sql.toString(), paramsObj);

		if (ParserUtils.getLong(params, "DR") > 0) {
			SimpleJdbcCall call_1 = new SimpleJdbcCall(jdbcTemplate).withProcedureName("p_create_voucherdtl");
			SqlParameterSource in_1 = new MapSqlParameterSource().addValue("p_vno", ParserUtils.getLong(map, "p_vno"))
					.addValue("p_acc_no", ParserUtils.getString(params, "ACC_NO"))
					.addValue("p_acc_cost_no", ParserUtils.getString(params, "cost_no"))
					.addValue("p_descr", ParserUtils.getString(params, "NARRATION"))
					.addValue("pp_amt_cr",
							(ParserUtils.getLong(params, "DR") * ParserUtils.getLong(params, "EXCHANG_RATE")))
					.addValue("pp_amt_dr", null).addValue("p_cheque_no", null).addValue("p_cheque_date", null)
					.addValue("p_bank_name", null).addValue("p_bank_accno", null).addValue("p_credit_card_no", null)
					.addValue("p_creator", EMP_NO).addValue("p_createon", null).addValue("p_og_no", COMPANY_NO)
					.addValue("p_err", null).addValue("p_cur_no", ParserUtils.getString(params, "CUR_NO"))
					.addValue("p_ex_rate", ParserUtils.getString(params, "EXCHANG_RATE"))
					.addValue("del_protect_flg", null).addValue("p_acc_ba_no", ParserUtils.getString(params, "ba_no"))
					.addValue("p_ref_no", ParserUtils.getString(params, "REF_NO")).addValue("p_cheque_rec_no", null)
					.addValue("p_cheque_rec_date", null).addValue("p_cheque_dep_date", null)
					.addValue("p_cheque_void_date", null);
			call_1.execute(in_1);
		} else {
			SimpleJdbcCall call_2 = new SimpleJdbcCall(jdbcTemplate).withProcedureName("p_create_voucherdtl");
			SqlParameterSource in_2 = new MapSqlParameterSource().addValue("p_vno", ParserUtils.getLong(map, "p_vno"))
					.addValue("p_acc_no", ParserUtils.getString(params, "ACC_NO"))
					.addValue("p_acc_cost_no", ParserUtils.getString(params, "cost_no"))
					.addValue("p_descr", ParserUtils.getString(params, "NARRATION"))
					.addValue("pp_amt_cr",
							(ParserUtils.getLong(params, "CR") * ParserUtils.getLong(params, "EXCHANG_RATE")))
					.addValue("pp_amt_dr", null).addValue("p_cheque_no", null).addValue("p_cheque_date", null)
					.addValue("p_bank_name", null).addValue("p_bank_accno", null).addValue("p_credit_card_no", null)
					.addValue("p_creator", EMP_NO).addValue("p_createon", null).addValue("p_og_no", COMPANY_NO)
					.addValue("p_err", null).addValue("p_cur_no", ParserUtils.getString(params, "CUR_NO"))
					.addValue("p_ex_rate", ParserUtils.getString(params, "EXCHANG_RATE"))
					.addValue("del_protect_flg", null).addValue("p_acc_ba_no", ParserUtils.getString(params, "ba_no"))
					.addValue("p_ref_no", ParserUtils.getString(params, "REF_NO")).addValue("p_cheque_rec_no", null)
					.addValue("p_cheque_rec_date", null).addValue("p_cheque_dep_date", null)
					.addValue("p_cheque_void_date", null);
			call_2.execute(in_2);
		}
		return map;
	}

	@Override
	@Transactional
	public String voucherDelete(String vNo) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> parms = new HashMap<>();
		sql = new StringBuilder();
		sql.append(" DELETE FROM  AC_VOUCHERDTL  WHERE V_NO =:V_NO ");
		parms.put("V_NO", vNo);
		db.update(sql.toString(), parms);
		sql = new StringBuilder();
		sql.append(" DELETE FROM  AC_VOUCHER   WHERE V_NO=:V_NO");
		parms.put("V_NO", vNo);
		db.update(sql.toString(), parms);
		return null;
		// return true;
	}

	@Override
	@Transactional
	public VoucherDtl clearingVoucherDTl(VoucherDtl params) {

		StringBuilder sql = new StringBuilder();

		SimpleJdbcCall call_vpd = new SimpleJdbcCall(jdbcTemplate).withCatalogName("K_SA")
				.withProcedureName("P_SET_REPORT_CONTEXT");
		SqlParameterSource in_vpd = new MapSqlParameterSource().addValue("P_COMPANY_NO", auth.getCompanyNo(),
				Types.BIGINT);
		call_vpd.execute(in_vpd);

		SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withCatalogName("k_accounts")
				.withProcedureName("P_CREATE_VOUCHER");
		SqlParameterSource in = new MapSqlParameterSource().addValue("p_voucher_type_no", params.VTYPE_NO, Types.BIGINT)
				.addValue("p_voucher_code", null, Types.VARCHAR).addValue("p_date", params.POST_DATE, Types.DATE)
				.addValue("p_vno", null, Types.BIGINT).addValue("p_module", "AC", Types.VARCHAR)
				.addValue("p_descr", params.V_NARRATION, Types.VARCHAR)
				.addValue("p_creator", auth.getUserNo(), Types.BIGINT).addValue("p_createon", null, Types.VARCHAR)
				.addValue("p_og_no", auth.getCompanyNo(), Types.BIGINT).addValue("p_err", null, Types.BIGINT)
				.addValue("p_v_id", null, Types.VARCHAR);
		Map<String, Object> map = call.execute(in);
// pram.put("G_COMPANY_NO", auth.getCompanyNo());
//            pram.put("G_USER_NO", auth.getUserNo());
		sql.append(" UPDATE AC_VOUCHER");
		sql.append(" SET REF_V_NO = :V_NO");
		sql.append(" WHERE V_NO = :V_VNO");

		Map<String, Object> paramsObj = new HashMap<String, Object>();
		paramsObj.put("V_NO", params.V_NO);
		paramsObj.put("V_VNO", ParserUtils.getLong(map, "p_vno"));
		params.N_VNO = ParserUtils.getLong(map, "p_vno");
		params.V_ERROR = ParserUtils.getString(map, "p_err");
		db.update(sql.toString(), paramsObj);

		if (params.V_NO > 0) {
			SimpleJdbcCall call_1 = new SimpleJdbcCall(jdbcTemplate).withProcedureName("p_create_voucherdtl");
			SqlParameterSource in_1 = new MapSqlParameterSource().addValue("p_vno", ParserUtils.getLong(map, "p_vno"))
					.addValue("p_acc_no", params.ACC_NO).addValue("p_acc_cost_no", params.COST_NO)
					.addValue("p_descr", params.NARRATION).addValue("pp_amt_cr", params.DR * params.EXCHANG_RATE)// (ParserUtils.getLong(params,
																													// "DR")
																													// *
																													// ParserUtils.getLong(params,
																													// "EXCHANG_RATE")))
					.addValue("pp_amt_dr", null).addValue("p_cheque_no", null).addValue("p_cheque_date", null)
					.addValue("p_bank_name", null).addValue("p_bank_accno", null).addValue("p_credit_card_no", null)
					.addValue("p_creator", auth.getEmpNo()).addValue("p_createon", null)
					.addValue("p_og_no", auth.getCompanyNo()).addValue("p_err", null)
					.addValue("p_cur_no", params.CUR_NO)// ParserUtils.getString(params, "CUR_NO"))
					.addValue("p_ex_rate", params.EXCHANG_RATE)// ParserUtils.getString(params, "EXCHANG_RATE"))
					.addValue("del_protect_flg", null).addValue("p_acc_ba_no", params.BA_NO)// ParserUtils.getString(params,
																							// "ba_no"))
					.addValue("p_ref_no", params.REF_NO)// ParserUtils.getString(params, "REF_NO"))
					.addValue("p_cheque_rec_no", null).addValue("p_cheque_rec_date", null)
					.addValue("p_cheque_dep_date", null).addValue("p_cheque_void_date", null);
			call_1.execute(in_1);
		} else {
			SimpleJdbcCall call_2 = new SimpleJdbcCall(jdbcTemplate).withProcedureName("p_create_voucherdtl");
			SqlParameterSource in_2 = new MapSqlParameterSource().addValue("p_vno", ParserUtils.getLong(map, "p_vno"))
					.addValue("p_acc_no", params.ACC_NO).addValue("p_acc_cost_no", params.COST_NO)
					.addValue("p_descr", params.NARRATION).addValue("pp_amt_cr", params.CR * params.EXCHANG_RATE)// (ParserUtils.getLong(params,
																													// "CR")
																													// *
																													// ParserUtils.getLong(params,
																													// "EXCHANG_RATE")))
					.addValue("pp_amt_dr", null).addValue("p_cheque_no", null).addValue("p_cheque_date", null)
					.addValue("p_bank_name", null).addValue("p_bank_accno", null).addValue("p_credit_card_no", null)
					.addValue("p_creator", auth.getEmpNo()).addValue("p_createon", null)
					.addValue("p_og_no", auth.getCompanyNo()).addValue("p_err", null)
					.addValue("p_cur_no", params.CUR_NO)// ParserUtils.getString(params, "CUR_NO"))
					.addValue("p_ex_rate", params.EXCHANG_RATE)// ParserUtils.getString(params, "EXCHANG_RATE"))
					.addValue("del_protect_flg", null).addValue("p_acc_ba_no", params.BA_NO)// ParserUtils.getString(params,
																							// "ba_no"))
					.addValue("p_ref_no", params.REF_NO)// ParserUtils.getString(params, "REF_NO"))
					.addValue("p_cheque_rec_no", null).addValue("p_cheque_rec_date", null)
					.addValue("p_cheque_dep_date", null).addValue("p_cheque_void_date", null);
			call_2.execute(in_2);
		}
		Map<String, Object> param01 = new HashMap();
		param01.put("P_V_NO", params.N_VNO);

		Map result01 = spRepo.callFunctionMap(null, "FG_AC1004_GET_VOUCHER_DETAIL", param01);

		params.N_VID = ParserUtils.getString(result01, "V_ID");

		return params;
	}

	@Override
	@Transactional
	public VoucherDtl clearing(VoucherDtl params) {

		SimpleJdbcCall call_vpd = new SimpleJdbcCall(jdbcTemplate).withCatalogName("K_SA")
				.withProcedureName("P_SET_REPORT_CONTEXT");
		SqlParameterSource in_vpd = new MapSqlParameterSource().addValue("P_COMPANY_NO", auth.getCompanyNo(),
				Types.BIGINT);
		call_vpd.execute(in_vpd);

		SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withProcedureName("PS_AC1004_CHEQUE_VOUCHER");
		SqlParameterSource in = new MapSqlParameterSource().addValue("P_GL_POST_DATE", params.POST_DATE, Types.DATE)
				.addValue("P_VTYPE_NO", params.VTYPE_NO, Types.BIGINT)
				.addValue("P_NARRATION", params.V_NARRATION, Types.VARCHAR)
				.addValue("P_V_NO", params.V_NO, Types.BIGINT).addValue("P_DR", params.DR, Types.DOUBLE)
				.addValue("P_CR", params.CR, Types.DOUBLE).addValue("P_EXCHANG_RATE", params.EXCHANG_RATE, Types.DOUBLE)
				.addValue("P_ACC_NO", params.ACC_NO, Types.BIGINT).addValue("P_COST_NO", params.COST_NO, Types.BIGINT)
				.addValue("P_CUR_NO", params.CUR_NO, Types.BIGINT).addValue("P_BA_NO", params.BA_NO, Types.BIGINT)
				.addValue("P_REF_NO", params.REF_NO, Types.BIGINT)
				.addValue("P_MAP_ACC_NO", params.MAP_ACC_NO, Types.BIGINT)
				.addValue("P_DTL_NARRATION", params.NARRATION, Types.VARCHAR)
				.addValue("P_VOUCHER_ID", null, Types.VARCHAR).addValue("P_V_VNO", null, Types.BIGINT)
				.addValue("p_err", null, Types.BIGINT).addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
				.addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT);

		Map<String, Object> map = call.execute(in);

		params.N_VNO = ParserUtils.getLong(map, "P_V_VNO");
		params.V_ERROR = ParserUtils.getString(map, "p_err");
		params.VOUCHER_ID = ParserUtils.getString(map, "P_VOUCHER_ID");
		// map.put("VTYPE_NO", params.VTYPE_NO);
		return params;
	}

	@Override
	@Transactional
	public VoucherDtl saveVoidVoucher(VoucherDtl voucherDtl) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();
		sql = new StringBuilder();
		sql.append(" UPDATE AC_VOUCHER SET VOID_FLAG=:VOID_FLAG  WHERE V_NO =:V_NO ");
		params.put("V_NO", voucherDtl.V_NO);
		params.put("VOID_FLAG", voucherDtl.VOID_FLAG);
		params.put("V_NO", voucherDtl.V_NO);
		params.put("ACC_NO", voucherDtl.ACC_NO);
		params.put("ACC_CODE", voucherDtl.ACC_CODE);
		params.put("BA_NO", voucherDtl.BA_NO);
		params.put("MAP_ACC_NO", voucherDtl.MAP_ACC_NO);
		params.put("NARRATION", voucherDtl.NARRATION);
		params.put("COST_NO", voucherDtl.COST_NO);
		params.put("REF_NO", voucherDtl.REF_NO);
		params.put("EXCHANG_RATE", voucherDtl.EXCHANG_RATE);
		params.put("CUR_NO", voucherDtl.CUR_NO);
		params.put("VTYPE_NO", voucherDtl.VTYPE_NO);
		params.put("DR", voucherDtl.DR);
		params.put("CR", voucherDtl.CR);
		params.put("CHK_REC_NO", voucherDtl.CHK_REC_NO);
		params.put("CHK_REC_DATE", voucherDtl.CHK_REC_DATE);
		params.put("CHEQUE_NO", voucherDtl.CHEQUE_NO);
		params.put("CHEQUE_DATE", voucherDtl.CHEQUE_DATE);
		params.put("BANK_NAME", voucherDtl.BANK_NAME);
		params.put("BANK_ACCNO", voucherDtl.BANK_ACCNO);
		params.put("CHK_DEP_DATE", voucherDtl.CHK_DEP_DATE);
		params.put("CHK_VOID_DATE", voucherDtl.CHK_VOID_DATE);

		params.put("VDTL_NO", voucherDtl.VDTL_NO);
		params.put("DR_CR", voucherDtl.DR_CR);
		params.put("ACC_PATH", voucherDtl.ACC_PATH);
		params.put("MAP_ACC_NAME", voucherDtl.MAP_ACC_NAME);
		params.put("BA_NAME", voucherDtl.BA_NAME);
		params.put("COST_NAME", voucherDtl.COST_NAME);
		params.put("REF_NAME", voucherDtl.REF_NAME);
		params.put("CUR_NAME", voucherDtl.CUR_NAME);
		params.put("VOID_FLAG", voucherDtl.VOID_FLAG);

		db.update(sql.toString(), params);
		return voucherDtl;
		// return true;
	}

	@Override
	@Transactional
	public List saveVoidVoucher(Long vNo) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();
		sql = new StringBuilder();
		sql.append(" UPDATE AC_VOUCHER SET VOID_FLAG='Y'  WHERE V_NO =:V_NO ");
		params.put("V_NO", vNo);

		db.update(sql.toString(), params);

		Map<String, Object> param = new HashMap();
		param.put("P_V_NO", vNo);

		// Map result = spRepo.callFunctionMap(null, "FG_AC1004_GET_VOUCHER_DETAIL",
		// param);
		List result = spRepo.callFunctionForList("FG_AC1004_GET_VOUCHER_DETAIL", param);

		return result;
		// return true;
	}

	@Override
	public void processVoucherMailGenerate(Voucher voucher, Double dr, Double cr) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_REVISE_MAIL_FLAG", voucher.VOUCHER_DTL_CHANGE_FLAG);
		param.put("P_V_ID", voucher.V_ID);
		param.put("P_V_DATE", voucher.V_DATE);
		param.put("P_V_BA_NO", voucher.V_BA_NO);
		param.put("P_VTYPE_NO", voucher.VTYPE_NO);
		param.put("P_BASE_CR", dr);
		param.put("p_BASE_DR", cr);
		param.put("P_V_NO", voucher.V_NO);
		param.put("P_V_NO", voucher.V_NO);

		spRepo.callProcedure("PS_AC1004_VOUCHER_MAIL_GENERATE", param);
	}
}
