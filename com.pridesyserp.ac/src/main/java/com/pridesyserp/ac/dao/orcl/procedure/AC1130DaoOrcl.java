/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1130Dao;
import com.pridesyserp.ac.model.Moneyreq;
import com.pridesyserp.ac.model.Moneyreqdtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1130DaoOrcl implements AC1130Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	SpRepo spRepo;
	@Autowired
	private JdbcTemplate dbTemplate;

	@Autowired
	public AC1130DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;

	}

	@Override
	public String getPkId(String prefix, Date date) {
		Map<String, Object> param = new HashMap();
		param.put("P_JOIN_DATE", null);
		param.put("P_EMP_TYPE", null);
		param.put("P_COMPANY_NO", null);
		param.put("P_SUBMENU_ID", null);
		param.put("P_TAB_NAME", "AC_MONEYREQ");
		param.put("P_COL_NAME", null);
		param.put("P_PK_NO", null);
		param.put("P_PREFIX_CHAR", prefix);
		param.put("P_SYSDATE", date);
		param.put("P_KEY_VAL", null);

		String pkId = spRepo.callFunctionString("FG_COM_PKID", param).toString();
		return pkId;
	}

	@Override
	public String getcompanyAlias() {

		Map<String, Object> param = new HashMap();
		Map result01 = spRepo.callFunctionMap("FG_SA_COMM_REF_COMPANY_LIST", param);
		String companyAlias = ParserUtils.getString(result01, "COMPANY_ALIAS");
		return companyAlias;
	}

	@Override
	public Moneyreq saveMoneyreq(Moneyreq data) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("MONEYREQ_NO", data.MONEYREQ_NO);
		params.put("MONEYREQ_ID", data.MONEYREQ_ID);
		params.put("REQ_DATE", data.REQ_DATE);
		params.put("REQ_FROM", data.REQ_FROM);
		params.put("REQ_TO", data.REQ_TO);
		params.put("REQ_BY", data.REQ_BY);

		params.put("STAT", data.STAT);
		params.put("DESCRIPTION", data.DESCRIPTION);
		params.put("EXPECTED_DATE", data.EXPECTED_DATE);
		params.put("POSSIBLE_ADJDATE", data.POSSIBLE_ADJDATE);
		params.put("COST_NO", data.COST_NO);
		params.put("APPROVE_BY", data.APPROVE_BY);

		params.put("APPROVE_DATE", data.APPROVE_DATE);
		params.put("SETTLEMENT_FLAG", data.SETTLEMENT_FLAG);
		params.put("APPROVE_FLAG", data.APPROVE_FLAG);
		params.put("PRIORITY_LEVEL", data.PRIORITY_LEVEL);
		params.put("STATUS_NO", data.STATUS_NO);
		params.put("PAYMENT_DATE", data.PAYMENT_DATE);

		params.put("PAYMENT_TYPE", data.PAYMENT_TYPE);
		params.put("PAYMENT_DAYS", data.PAYMENT_DAYS);
		params.put("EXPIRED_DATE", data.EXPIRED_DATE);
		params.put("CONDITIONS", data.CONDITIONS);
		params.put("CUR_NO", data.CUR_NO);
		params.put("EXCHANGE_RATE", data.EXCHANGE_RATE);

		params.put("GRAND_TOTAL", data.GRAND_TOTAL);

		params.put("PREV_GRAND_TOTAL", data.PREV_GRAND_TOTAL);
		params.put("NEXT_STATUS_NO", data.NEXT_STATUS_NO);
		params.put("APPSET_NO", data.APPSET_NO);

		// NDB
		params.put("BU_NAME", data.BU_NAME);
		params.put("EMP_NAME_ID", data.EMP_NAME_ID);
		params.put("DESIGNATION", data.DESIGNATION);
		params.put("REQ_BY_NAME", data.REQ_BY_NAME);
		params.put("CUR_NAME", data.CUR_NAME);

		params.put("PHONE_MOBILE", data.PHONE_MOBILE);
		params.put("COST_NAME", data.COST_NAME);
		params.put("CUR_NAM", data.CUR_NAM);
		params.put("C_NAM", data.C_NAM);
		params.put("PREQ_LIST", data.PREQ_LIST);
		params.put("TO_BU_NAME", data.TO_BU_NAME);
		params.put("FROM_BU_NAME", data.FROM_BU_NAME);

		// END //NDB

		params.put("SS_CREATOR", data.SS_CREATOR);
		params.put("SS_OG_NO", data.SS_OG_NO);
		params.put("SS_CREATOR", data.SS_CREATOR);
		params.put("SS_OG_NO", data.SS_OG_NO);
		params.put("SS_MODIFIER", data.SS_MODIFIER);
		params.put("COMPANY_NO", data.COMPANY_NO);

		if (data.SQL_STATE == KEY.SQL_INSERT) {

			Map<String, Object> params1 = new HashMap<>();
			data.MONEYREQ_NO = db.queryForObject(" SELECT S_AC_MONEYREQ.NEXTVAL  FROM DUAL ", params1, Long.class);
			params.put("MONEYREQ_NO", data.MONEYREQ_NO);
			// data.MONEYREQ_ID = keyDao.getId("AC_MONEYREQ", "MONEYREQ_ID", null ,
			// data.REQ_DATE, "MRN-", "Money_Req");
			DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
			String keyDate = formatter.format(data.REQ_DATE);
			data.PREQ_LIST = data.MONEYREQ_ID + " " + "(" + keyDate + ")";

			params.put("MONEYREQ_ID", data.MONEYREQ_ID);
			sql.append("    INSERT INTO AC_MONEYREQ (");
			sql.append("    MONEYREQ_NO,");
			sql.append("    MONEYREQ_ID,");
			sql.append("    REQ_DATE,");
			sql.append("    REQ_FROM,");
			sql.append("    REQ_TO,");
			sql.append("    REQ_BY,");
			sql.append("    STAT,");
			sql.append("    DESCRIPTION,");
			sql.append("    EXPECTED_DATE,");
			sql.append("    POSSIBLE_ADJDATE,");
			sql.append("    COST_NO,");
			sql.append("    APPROVE_BY,");
			sql.append("    APPROVE_DATE,");
			sql.append("    SETTLEMENT_FLAG,");
			sql.append("    APPROVE_FLAG,");
			sql.append("    PRIORITY_LEVEL,");
			sql.append("    STATUS_NO,");
			sql.append("    PAYMENT_DATE,");
			sql.append("    PAYMENT_TYPE,");
			sql.append("    PAYMENT_DAYS,");
			sql.append("    EXPIRED_DATE,");
			sql.append("    CONDITIONS,");
			sql.append("    CUR_NO,");
			sql.append("    EXCHANGE_RATE,");
			sql.append("    GRAND_TOTAL,");
			sql.append("    PREV_GRAND_TOTAL,");
			sql.append("    NEXT_STATUS_NO,");
			sql.append("    APPSET_NO,");
			sql.append("    COMPANY_NO,");
			sql.append("    SS_CREATOR,");
			sql.append("    SS_CREATED_ON,");
			sql.append("    SS_OG_NO )");
			sql.append("    VALUES ( :MONEYREQ_NO,");
			sql.append("    :MONEYREQ_ID,");
			sql.append("    :REQ_DATE,");
			sql.append("    :REQ_FROM,");
			sql.append("    :REQ_TO,");
			sql.append("    :REQ_BY,");
			sql.append("    :STAT,");
			sql.append("    :DESCRIPTION,");
			sql.append("    :EXPECTED_DATE,");
			sql.append("    :POSSIBLE_ADJDATE,");
			sql.append("    :COST_NO,");
			sql.append("    :APPROVE_BY,");
			sql.append("    :APPROVE_DATE,");
			sql.append("    :SETTLEMENT_FLAG,");
			sql.append("    :APPROVE_FLAG,");
			sql.append("    :PRIORITY_LEVEL,");
			sql.append("    :STATUS_NO,");
			sql.append("    :PAYMENT_DATE,");
			sql.append("    :PAYMENT_TYPE,");
			sql.append("    :PAYMENT_DAYS,");
			sql.append("    :EXPIRED_DATE,");
			sql.append("    :CONDITIONS,");
			sql.append("    :CUR_NO,");
			sql.append("    :EXCHANGE_RATE,");
			sql.append("    :GRAND_TOTAL,");
			sql.append("    :PREV_GRAND_TOTAL,");
			sql.append("    :NEXT_STATUS_NO,");
			sql.append("    :APPSET_NO,");
			sql.append("    :COMPANY_NO,");
			sql.append("    :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("    :SS_OG_NO )");

			db.update(sql.toString(), params);
			data.SQL_STATE = KEY.SQL_UPDATE;
		} else if (data.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("    UPDATE AC_MONEYREQ SET ");
			sql.append("    REQ_DATE=:REQ_DATE,");
			sql.append("    REQ_FROM=:REQ_FROM,");
			sql.append("   REQ_TO= :REQ_TO,");
			sql.append("    REQ_BY=:REQ_BY,");
			sql.append("   STAT= :STAT,");
			sql.append("   DESCRIPTION= :DESCRIPTION,");
			sql.append("   EXPECTED_DATE= :EXPECTED_DATE,");
			sql.append("   POSSIBLE_ADJDATE= :POSSIBLE_ADJDATE,");
			sql.append("    COST_NO=:COST_NO,");
			sql.append("  APPROVE_BY=  :APPROVE_BY,");
			sql.append("   APPROVE_DATE= :APPROVE_DATE,");
			sql.append("   SETTLEMENT_FLAG= :SETTLEMENT_FLAG,");
			sql.append("  APPROVE_FLAG=  :APPROVE_FLAG,");
			sql.append("   PRIORITY_LEVEL= :PRIORITY_LEVEL,");
			sql.append("   STATUS_NO= :STATUS_NO,");
			sql.append("   PAYMENT_DATE= :PAYMENT_DATE,");
			sql.append("   PAYMENT_TYPE= :PAYMENT_TYPE,");
			sql.append("  PAYMENT_DAYS=  :PAYMENT_DAYS,");
			sql.append("   EXPIRED_DATE= :EXPIRED_DATE,");
			sql.append("  CONDITIONS=  :CONDITIONS,");
			sql.append("  CUR_NO=  :CUR_NO,");
			sql.append("  EXCHANGE_RATE=  :EXCHANGE_RATE,");
			sql.append("   GRAND_TOTAL= :GRAND_TOTAL,");
			sql.append("   PREV_GRAND_TOTAL= :PREV_GRAND_TOTAL,");
			sql.append("   NEXT_STATUS_NO= :NEXT_STATUS_NO,");
			sql.append("   APPSET_NO= :APPSET_NO,");

			sql.append("    SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

			sql.append("    WHERE MONEYREQ_NO = :MONEYREQ_NO");
			db.update(sql.toString(), params);

		} else if (data.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM AC_MONEYREQ WHERE MONEYREQ_NO = :MONEYREQ_NO");
			db.update(sql.toString(), params);
		}
		return data;
	}

	@Override
	public Moneyreqdtl saveMoneyreqdtl(Moneyreqdtl data) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("MONEYREQDTL_NO", data.MONEYREQDTL_NO);
		params.put("MONEYREQ_NO", data.MONEYREQ_NO);
		params.put("SUPPLIER_NO", data.SUPPLIER_NO);
		params.put("WO_NO", data.WO_NO);
		params.put("UOM_NO", data.UOM_NO);
		params.put("MONEYREQ_QTY", data.MONEYREQ_QTY);

		params.put("APPROVED_QTY", data.APPROVED_QTY);
		params.put("TOTAL_AMT", data.TOTAL_AMT);
		params.put("NOTE", data.NOTE);
		params.put("PARTICULAR_NO", data.PARTICULAR_NO);
		params.put("RATE", data.RATE);
		// NON DB
		params.put("PARTICULAR", data.PARTICULAR);
		params.put("SUPPLIER", data.SUPPLIER);
		params.put("WO_ID", data.WO_ID);

		// END NON DB

		params.put("SS_CREATOR", data.SS_CREATOR);
		params.put("SS_OG_NO", data.SS_OG_NO);
		params.put("SS_CREATOR", data.SS_CREATOR);
		params.put("SS_OG_NO", data.SS_OG_NO);
		params.put("SS_MODIFIER", data.SS_MODIFIER);
		params.put("COMPANY_NO", data.COMPANY_NO);

		if (data.SQL_STATE == KEY.SQL_INSERT) {

			Map<String, Object> params1 = new HashMap<>();
			data.MONEYREQDTL_NO = db.queryForObject(" SELECT S_AC_MONEYREQDTL.NEXTVAL  FROM DUAL ", params1,
					Long.class);

			params.put("MONEYREQDTL_NO", data.MONEYREQDTL_NO);

			sql.append("    INSERT INTO AC_MONEYREQDTL (");
			sql.append("    MONEYREQDTL_NO,");
			sql.append("    MONEYREQ_NO,");
			sql.append("    SUPPLIER_NO,");
			sql.append("    WO_NO,");
			sql.append("    UOM_NO,");
			sql.append("    MONEYREQ_QTY,");
			sql.append("    APPROVED_QTY,");
			sql.append("    TOTAL_AMT,");
			sql.append("    NOTE,");
			sql.append("    PARTICULAR_NO,");
			sql.append("    RATE,");
			sql.append("    COMPANY_NO,");
			sql.append("    SS_CREATOR,");
			sql.append("    SS_CREATED_ON,");
			sql.append("    SS_OG_NO )");
			sql.append("    VALUES ( :MONEYREQDTL_NO,");
			sql.append("    :MONEYREQ_NO,");
			sql.append("    :SUPPLIER_NO,");
			sql.append("    :WO_NO,");
			sql.append("    :UOM_NO,");
			sql.append("    :MONEYREQ_QTY,");
			sql.append("    :APPROVED_QTY,");
			sql.append("    :TOTAL_AMT,");
			sql.append("    :NOTE,");
			sql.append("    :PARTICULAR_NO,");
			sql.append("    :RATE,");
			sql.append("    :COMPANY_NO,");
			sql.append("    :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("    :SS_OG_NO )");

			db.update(sql.toString(), params);
			data.SQL_STATE = KEY.SQL_UPDATE;
		} else if (data.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("    UPDATE AC_MONEYREQDTL SET ");
			sql.append("   SUPPLIER_NO= :SUPPLIER_NO,");
			sql.append("   WO_NO= :WO_NO,");
			sql.append("   UOM_NO= :UOM_NO,");
			sql.append("  MONEYREQ_QTY = :MONEYREQ_QTY,");
			sql.append("    APPROVED_QTY=:APPROVED_QTY,");
			sql.append("   TOTAL_AMT =:TOTAL_AMT,");
			sql.append("   NOTE =:NOTE,");
			sql.append("  PARTICULAR_NO = :PARTICULAR_NO,");
			sql.append("   RATE= :RATE,");
			sql.append("  SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

			sql.append("    WHERE MONEYREQDTL_NO = :MONEYREQDTL_NO");
			db.update(sql.toString(), params);

		} else if (data.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM AC_MONEYREQDTL WHERE MONEYREQDTL_NO = :MONEYREQDTL_NO");
			db.update(sql.toString(), params);
		}
		return data;
	}

	@Override

	public String moneyReqDelete(Long moneReqNo) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> parms = new HashMap<>();
		sql = new StringBuilder();
		sql.append(" DELETE FROM AC_MONEYREQDTL WHERE MONEYREQ_NO = :MONEYREQ_NO");
		parms.put("MONEYREQ_NO", moneReqNo);
		db.update(sql.toString(), parms);

		sql = new StringBuilder();
		sql.append(" DELETE FROM AC_MONEYREQ WHERE MONEYREQ_NO = :MONEYREQ_NO");
		parms.put("MONEYREQ_NO", moneReqNo);
		db.update(sql.toString(), parms);
		return null;
		// return true;
	}

}
