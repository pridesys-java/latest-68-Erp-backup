/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1010Dao;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.core.constant.KEY;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import org.springframework.stereotype.Repository;

/**
 *
 * @author Jubayer
 */
@Repository
public class AC1010DaoOrcl implements AC1010Dao {

	private final NamedParameterJdbcTemplate db;
	@Autowired
	private JdbcTemplate dbTemplate;

	@Autowired
	public AC1010DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public List<Voucher> saveUnpostedTransaction(List<Voucher> voucherList, String postDateType, Long unApproveFlag,
			Long empNo) {
		for (Voucher voucher : voucherList) {
			StringBuilder sql = new StringBuilder();
			Map<String, Object> params = new HashMap<>();
			// voucher.POST_FLG=NVL(voucher.POST_FLG,0);
			if (voucher.POST_FLG == null) {
				voucher.POST_FLG = 0L;
			}
			// voucher.POST_FLG = ParserUtils.getLong(params, "VALID").longValue();
			if (voucher.POST_FLG == 1 && postDateType != "A") /* Posting on */ {
				sql.append(" UPDATE AC_VOUCHER");
				sql.append(" SET POST_FLG=1,");
				sql.append(" POST_BY =:EMP_NO,");
				// sql.append(" OLD_V_DATE=V_DATE,");
				sql.append(" POST_DATE=SYSDATE");
				sql.append(" WHERE V_NO=:V_NO");

				params.put("EMP_NO", empNo);
				params.put("V_NO", voucher.V_NO);
				// voucher.POST_DATE = new Date(Calendar.getInstance().getTimeInMillis());
				// voucher.CHECK_DATE = new Date(Calendar.getInstance().getTimeInMillis());
			} else if (voucher.POST_FLG == 1 && postDateType == "A") /* Posting on */ {
				sql.append(" UPDATE AC_VOUCHER");
				sql.append(" SET POST_FLG=1,");
				sql.append(" POST_BY =:EMP_NO,");
				// sql.append(" OLD_V_DATE=V_DATE,");
				sql.append(" POST_DATE=TRUNC(SYSDATE),");
				sql.append(" V_DATE=POST_DATE");
				sql.append(" WHERE V_NO=:V_NO");

				params.put("EMP_NO", empNo);
				params.put("V_NO", voucher.V_NO);
				// voucher.POST_DATE =ParserUtils.getDate(params, "SYSDATE");
				// voucher.POST_DATE = new Date(Calendar.getInstance().getTimeInMillis());
				// voucher.CHECK_DATE = new Date(Calendar.getInstance().getTimeInMillis());

			} else if (voucher.POST_FLG == 0 && unApproveFlag == 1 && voucher.OLD_V_DATE == null) /* Posting on */ {
				sql.append(" UPDATE AC_VOUCHER SET");
				sql.append(" POST_BY = NULL,");
				sql.append(" POST_DATE = NULL,");
				sql.append(" POST_FLG = 0");
				sql.append(" WHERE V_NO=:V_NO");

				params.put("V_NO", voucher.V_NO);

			}

			else if (voucher.POST_FLG == 0 && unApproveFlag == 1 && voucher.OLD_V_DATE != null) /* Posting on */ {
				sql.append(" UPDATE AC_VOUCHER SET");
				sql.append(" POST_BY = NULL,");
				sql.append(" POST_DATE = NULL,");
				sql.append(" V_DATE = OLD_V_DATE,");
				sql.append(" POST_FLG = 0");
				sql.append(" WHERE V_NO=:V_NO");

				params.put("V_NO", voucher.V_NO);

			}

			else if (voucher.POST_FLG == 1 && unApproveFlag == 1 && voucher.OLD_V_DATE != null) /* Posting on */ {

				params.put("POST_DATE", voucher.POST_DATE);
				sql.append(" UPDATE AC_VOUCHER SET");
				sql.append(" POST_BY =:EMP_NO,");
				sql.append(" POST_DATE=TRUNC(SYSDATE),");
				sql.append(" POST_FLG = 1,");
				sql.append(" V_DATE = OLD_V_DATE");
				sql.append(" WHERE V_NO=:V_NO");

				params.put("V_NO", voucher.V_NO);

			}

			else if (voucher.POST_FLG == 1 && unApproveFlag == 1 && voucher.OLD_V_DATE == null) /* Posting on */ {

				params.put("POST_DATE", voucher.POST_DATE);
				sql.append(" UPDATE AC_VOUCHER SET");
				sql.append(" POST_BY =:EMP_NO,");
				sql.append(" POST_DATE=TRUNC(SYSDATE),");
				sql.append(" POST_FLG = 1");
				sql.append(" WHERE V_NO=:V_NO");

				params.put("V_NO", voucher.V_NO);

			}

			db.update(sql.toString(), params);
		}

		return voucherList;
	}

	@Override
	public VoucherDtl saveVoucherDtl(VoucherDtl voucherDtl) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();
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
		params.put("SS_CREATOR", voucherDtl.SS_CREATOR);
		params.put("SS_OG_NO", voucherDtl.SS_OG_NO);
		params.put("SS_MODIFIER", voucherDtl.SS_CREATOR);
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
		params.put("BASE_DR", voucherDtl.BASE_DR);
		params.put("BASE_CR", voucherDtl.BASE_CR);

		if (voucherDtl.SQL_STATE == KEY.SQL_INSERT) {

			// sequence generate
			Map<String, Object> params1 = new HashMap<>();
			voucherDtl.VDTL_NO = db.queryForObject(" SELECT S_AC_VOUCHERDTL.NEXTVAL  FROM DUAL ", params1, Long.class);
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
			sql.append("                          SS_OG_NO)");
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
			sql.append("              :SS_OG_NO)");
			db.update(sql.toString(), params);
			voucherDtl.SQL_STATE = KEY.SQL_UPDATE;

		} else if (voucherDtl.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append(" UPDATE AC_VOUCHERDTL  SET ");
			sql.append(" ACC_NO=:ACC_NO,");
			sql.append(" BA_NO=:BA_NO,");
//            sql.append(" MAP_ACC_NO=:MAP_ACC_NO,");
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
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			sql.append(" where V_NO=:V_NO and VDTL_NO=:VDTL_NO  ");

			db.update(sql.toString(), params);

		} else if (voucherDtl.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" delete from AC_VOUCHERDTL where V_NO=:V_NO and VDTL_NO=:VDTL_NO ");
			db.update(sql.toString(), params);
		}
		return voucherDtl;
	}

}
