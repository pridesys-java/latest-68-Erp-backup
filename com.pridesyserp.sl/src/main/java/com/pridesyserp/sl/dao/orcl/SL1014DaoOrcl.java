/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1014Dao;
import com.pridesyserp.sl.dto.SL1014Dto;
import com.pridesyserp.sl.dto.SlCollectionDto;
import com.pridesyserp.sl.dto.SlInvoicedtlDto;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.jpa.entity.SlInvoicedtl;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
public class SL1014DaoOrcl implements SL1014Dao {

	private final NamedParameterJdbcTemplate db;
	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;
	@Autowired
	private KeyDao keyDao;

	@Autowired
	public SL1014DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public SL1014Dto saveSlInvoice(SL1014Dto slInvoice) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("SI_NO", slInvoice.SI_NO);
		params.put("SI_ID", slInvoice.SI_ID);
		params.put("INVOICE_DATE", slInvoice.INVOICE_DATE);
		params.put("SO_NO", slInvoice.SO_NO);
		params.put("CUSTOMER_NO", slInvoice.CUSTOMER_NO);
		params.put("MATURITY_DATE", slInvoice.MATURITY_DATE);
		params.put("DESCRIPTION", slInvoice.DESCRIPTION);
		params.put("SALES_TYPE", slInvoice.SALES_TYPE);

		params.put("GRAND_TOTAL", slInvoice.GRAND_TOTAL);
		params.put("SALES_TOTAL", slInvoice.SALES_TOTAL);
		params.put("VAT", slInvoice.VAT);

		params.put("DISCOUNT", slInvoice.DISCOUNT);
		params.put("EMP_NO", slInvoice.EMP_NO);
		params.put("COST_NO", slInvoice.COST_NO);
		params.put("INST_CHARGE", slInvoice.INST_CHARGE);
		params.put("VAT_PCT", slInvoice.VAT_PCT);

		params.put("DISCOUNT_PCT", slInvoice.DISCOUNT_PCT);
		params.put("BU_NO", slInvoice.BU_NO);

		params.put("AGINGPERIOD_NO", slInvoice.AGINGPERIOD_NO);
		params.put("CUSTTYPE_INSTPOL_NO", slInvoice.CUSTTYPE_INSTPOL_NO);
		params.put("INSTPOL_NO", slInvoice.INSTPOL_NO);

		params.put("AC_VOUCHER_NO", slInvoice.AC_VOUCHER_NO);
		params.put("DISCOUNT_COST_NO", slInvoice.DISCOUNT_COST_NO);
		params.put("VAT_COST_NO", slInvoice.VAT_COST_NO);

		params.put("VOID_FLAG", slInvoice.VOID_FLAG);
		params.put("COMMISSION", slInvoice.COMMISSION);
		params.put("AIT", slInvoice.AIT);

		params.put("OTHER", slInvoice.OTHER);
		params.put("AC_POST_FLAG", slInvoice.AC_POST_FLAG);
		params.put("CURRENCY_NO", slInvoice.CURRENCY_NO);
		params.put("EXCHANGE_RATE", slInvoice.EXCHANGE_RATE);
		params.put("GL_POSTDATE", slInvoice.GL_POSTDATE);
		params.put("SHIFT_ORDER_DATE", slInvoice.SHIFT_ORDER_DATE);
		params.put("SUBMISSION_DATE", slInvoice.SUBMISSION_DATE);
		params.put("CONTRACT_NO", slInvoice.CONTRACT_NO);
		params.put("BL_DATE", slInvoice.BL_DATE);
		params.put("EXP_NO", slInvoice.EXP_NO);

		params.put("PA_DATE", slInvoice.PA_DATE);
		params.put("SHIPMENT_MODE", slInvoice.SHIPMENT_MODE);
		params.put("INVOICE_TYPE", slInvoice.INVOICE_TYPE);
		params.put("INVOICE_DATE_TO", slInvoice.INVOICE_DATE_TO);

		params.put("SLA_NO", slInvoice.SLA_NO);
		params.put("INVOICE_DATE_FROM", slInvoice.INVOICE_DATE_FROM);
		params.put("SLA_AMENDMENT_NO", slInvoice.SLA_AMENDMENT_NO);
		params.put("ACC_NO", slInvoice.ACC_NO);

		params.put("DISCOUNT_ACC_NO", slInvoice.DISCOUNT_ACC_NO);
		params.put("VAT_ACC_NO", slInvoice.VAT_ACC_NO);
		params.put("SALES_ACC_NO", slInvoice.SALES_ACC_NO);
		params.put("SALES_RET_ACC", slInvoice.SALES_RET_ACC);
		params.put("AIT_ACC", slInvoice.AIT_ACC);

		params.put("OTHERS_ACC", slInvoice.OTHERS_ACC);
		params.put("COM_ACC", slInvoice.COM_ACC);
		params.put("OTHERS_CLEARING_ACC", slInvoice.OTHERS_CLEARING_ACC);
		params.put("VAT_CLEARING_ACC", slInvoice.VAT_CLEARING_ACC);
		params.put("ROUND_DIFF_ACC_NO", slInvoice.ROUND_DIFF_ACC_NO);
		params.put("APPROVE_BY", slInvoice.APPROVE_BY);
		params.put("DISCOUNT_ITEM", slInvoice.DISCOUNT_ITEM);
		params.put("DISCOUNT_INVOICE", slInvoice.DISCOUNT_INVOICE);
		params.put("ROUND_DIFF", slInvoice.ROUND_DIFF);
		params.put("SALES_TYPE_NO", slInvoice.SALES_TYPE_NO);
		params.put("FILE_NO", slInvoice.FILE_NO);
		params.put("FILE_SIZE", slInvoice.FILE_SIZE);
		params.put("FILE_NAME", slInvoice.FILE_NAME);

		params.put("FILE_EXT", slInvoice.FILE_EXT);
		params.put("TC_CHECKED_BY", slInvoice.TC_CHECKED_BY);
		params.put("TC_CHECKED_DATE", slInvoice.TC_CHECKED_DATE);
		params.put("TC_CHECKED_FLAG", slInvoice.TC_CHECKED_FLAG);
		params.put("SALES_EMP_NO", slInvoice.SALES_EMP_NO);
		params.put("APPROVE_DATE", slInvoice.APPROVE_DATE);
		params.put("LO_NO", slInvoice.LO_NO);
		params.put("LOAN_TRND_NO", slInvoice.LOAN_TRND_NO);
		params.put("NEGOTIATOR", slInvoice.NEGOTIATOR);
		params.put("REF_CUSTOMER_NAME", slInvoice.REF_CUSTOMER_NAME);
		params.put("CUST_CONTACT_PERSON_DTL_NO", slInvoice.CUST_CONTACT_PERSON_DTL_NO);
		params.put("NOTE", slInvoice.NOTE);

		params.put("COMPANY_NO", slInvoice.COMPANY_NO);
		params.put("SS_CREATOR", slInvoice.SS_CREATOR);
		params.put("SS_CREATED_ON", slInvoice.SS_CREATED_ON);
		params.put("SS_MODIFIER", slInvoice.SS_MODIFIER);
		params.put("SS_MODIFIED_ON", slInvoice.SS_MODIFIED_ON);
		params.put("SS_OG_NO", slInvoice.SS_OG_NO);
		params.put("PS_NODE_ID", slInvoice.PS_NODE_ID);

		params.put("CUSTOMER_NAME", slInvoice.CUSTOMER_NAME);
		params.put("BU_NAME", slInvoice.BU_NAME);
		params.put("ACC_NAME", slInvoice.ACC_NAME);
		params.put("TRN_NO", slInvoice.TRN_NO);
		params.put("TRN_ID", slInvoice.TRN_ID);

		params.put("TRN_DATE", slInvoice.TRN_DATE);
		params.put("DEL_TYPE", slInvoice.DEL_TYPE);
		params.put("CURR_BU", slInvoice.CURR_BU);
		params.put("ORDER_TYPE", slInvoice.ORDER_TYPE);

		params.put("ORDER_FORM", slInvoice.ORDER_FORM);
		params.put("NARATION", slInvoice.NARATION);
		params.put("POST_FLAG", slInvoice.POST_FLAG);
		params.put("V_NO", slInvoice.V_NO);
		params.put("V_NO", slInvoice.V_NO);

		params.put("EXP_DATE", slInvoice.EXP_DATE);

		if (slInvoice.SQL_STATE == KEY.SQL_INSERT) {

			slInvoice.MATURITY_DATE = slInvoice.INVOICE_DATE;
			params.put("MATURITY_DATE", slInvoice.MATURITY_DATE);

			// sequence generate
			Map<String, Object> params1 = new HashMap<>();
			slInvoice.SI_NO = db.queryForObject(" SELECT S_BM_SI_NO.NEXTVAL  FROM DUAL ", params1, Long.class);
			params.put("SI_NO", slInvoice.SI_NO);
			slInvoice.SI_ID = String.valueOf(keyDao.getId("SL_INVOICE", "SI_ID", null));
			params.put("SI_ID", slInvoice.SI_ID);

			sql.append("  INSERT INTO SL_INVOICE  (SI_NO,");
			sql.append("  SI_ID,");
			sql.append("  INVOICE_DATE,");
			sql.append("  SO_NO,");
			sql.append("  CUSTOMER_NO,");
			sql.append("  MATURITY_DATE,");
			sql.append("  DESCRIPTION,");
			sql.append("  SALES_TYPE,");
			sql.append("  SS_CREATOR,");
			sql.append("  SS_CREATED_ON,");
			sql.append("  GRAND_TOTAL,");
			sql.append("  SALES_TOTAL,");
			sql.append("  VAT,");
			sql.append("  DISCOUNT,");
			sql.append("  EMP_NO,");
			sql.append("  COST_NO,");
			sql.append("  INST_CHARGE,");
			sql.append("  VAT_PCT,");
			sql.append("  DISCOUNT_PCT,");
			sql.append("  BU_NO,");
			sql.append("  AGINGPERIOD_NO,");
			sql.append("  CUSTTYPE_INSTPOL_NO,");
			sql.append("  INSTPOL_NO,");
			sql.append("  AC_VOUCHER_NO,");
			sql.append("  DISCOUNT_COST_NO,");
			sql.append("  COMPANY_NO,");
			sql.append("  VAT_COST_NO,");
			sql.append("  COMMISSION,");
			sql.append("  AIT,");
			sql.append("  OTHER,");
			sql.append("  AC_POST_FLAG,");
			sql.append("  CURRENCY_NO,");
			sql.append("  EXCHANGE_RATE,");
			sql.append("  GL_POSTDATE,");
			sql.append("  SHIFT_ORDER_DATE,");
			sql.append("  SUBMISSION_DATE,");
			sql.append("  CONTRACT_NO,");
			sql.append("  BL_DATE,");
			sql.append("  EXP_NO,");
			sql.append("  EXP_DATE,");
			sql.append("  PA_DATE,");
			sql.append("  SHIPMENT_MODE,");
			sql.append("  INVOICE_TYPE,");
			sql.append("  INVOICE_DATE_TO,");
			sql.append("  SLA_NO,");
			sql.append("  INVOICE_DATE_FROM,");
			sql.append("  SLA_AMENDMENT_NO,");
			sql.append("  ACC_NO,");
			sql.append("  DISCOUNT_ACC_NO,");
			sql.append("  VAT_ACC_NO,");
			sql.append("  SALES_ACC_NO,");
			sql.append("  SALES_RET_ACC,");
			sql.append("  AIT_ACC,");
			sql.append("  OTHERS_ACC,");
			sql.append("  COM_ACC,");
			sql.append("  OTHERS_CLEARING_ACC,");
			sql.append("  VAT_CLEARING_ACC,");
			sql.append("  ROUND_DIFF_ACC_NO,");
			sql.append("  APPROVE_BY,");
			sql.append("  DISCOUNT_ITEM,");
			sql.append("  DISCOUNT_INVOICE,");
			sql.append("  ROUND_DIFF,");
			sql.append("  SALES_TYPE_NO,");
			sql.append("  FILE_NO,");
			sql.append("  FILE_SIZE,");
			sql.append("  FILE_NAME,");
			sql.append("  FILE_EXT,");
			sql.append("  TC_CHECKED_BY,");
			sql.append("  TC_CHECKED_DATE,");
			sql.append("  TC_CHECKED_FLAG,");
			sql.append("  SALES_EMP_NO,");
			sql.append("  APPROVE_DATE,");
			sql.append("  LO_NO,");
			sql.append("  LOAN_TRND_NO,");
			sql.append("  NEGOTIATOR,");
			sql.append("  REF_CUSTOMER_NAME,");
			sql.append("  CUST_CONTACT_PERSON_DTL_NO,");
			sql.append("  NOTE,");
			sql.append("   SS_OG_NO,");
			sql.append("  VOID_FLAG)");

			sql.append("  VALUES (:SI_NO,");
			sql.append(" :SI_ID,");
			sql.append("  :INVOICE_DATE,");
			sql.append("  :SO_NO,");
			sql.append("  :CUSTOMER_NO,");
			sql.append("  :MATURITY_DATE,");
			sql.append("  :DESCRIPTION,");
			sql.append("  :SALES_TYPE,");
			sql.append("  :SS_CREATOR,");
			sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :GRAND_TOTAL,");
			sql.append("  :SALES_TOTAL,");
			sql.append("  :VAT,");
			sql.append("  :DISCOUNT,");
			sql.append("  :EMP_NO,");
			sql.append("  :COST_NO,");
			sql.append("  :INST_CHARGE,");
			sql.append("  :VAT_PCT,");
			sql.append("  :DISCOUNT_PCT,");
			sql.append(" :BU_NO,");
			sql.append("  :AGINGPERIOD_NO,");
			sql.append("  :CUSTTYPE_INSTPOL_NO,");
			sql.append("  :INSTPOL_NO,");
			sql.append("  :AC_VOUCHER_NO,");
			sql.append("  :DISCOUNT_COST_NO,");
			sql.append("  :COMPANY_NO,");
			sql.append("  :VAT_COST_NO,");
			sql.append("  :COMMISSION,");
			sql.append("  :AIT,");
			sql.append("  :OTHER,");
			sql.append("  :AC_POST_FLAG,");
			sql.append("  :CURRENCY_NO,");
			sql.append("  :EXCHANGE_RATE,");
			sql.append("  :GL_POSTDATE,");
			sql.append("  :SHIFT_ORDER_DATE,");
			sql.append(" :SUBMISSION_DATE,");
			sql.append("  :CONTRACT_NO,");
			sql.append("  :BL_DATE,");
			sql.append("  :EXP_NO,");
			sql.append("  :EXP_DATE,");
			sql.append("  :PA_DATE,");
			sql.append("  :SHIPMENT_MODE,");
			sql.append("  :INVOICE_TYPE,");
			sql.append("  :INVOICE_DATE_TO,");
			sql.append(" :SLA_NO,");
			sql.append("  :INVOICE_DATE_FROM,");
			sql.append("  :SLA_AMENDMENT_NO,");
			sql.append("  :ACC_NO,");
			sql.append("  :DISCOUNT_ACC_NO,");
			sql.append("  :VAT_ACC_NO,");
			sql.append("  :SALES_ACC_NO,");
			sql.append("  :SALES_RET_ACC,");
			sql.append("  :AIT_ACC,");
			sql.append("  :OTHERS_ACC,");
			sql.append("  :COM_ACC,");
			sql.append("  :OTHERS_CLEARING_ACC,");
			sql.append("  :VAT_CLEARING_ACC,");
			sql.append("  :ROUND_DIFF_ACC_NO,");
			sql.append("  :APPROVE_BY,");
			sql.append("  :DISCOUNT_ITEM,");
			sql.append("  :DISCOUNT_INVOICE,");
			sql.append("  :ROUND_DIFF,");
			sql.append("  :SALES_TYPE_NO,");
			sql.append("  :FILE_NO,");
			sql.append("  :FILE_SIZE,");
			sql.append("  :FILE_NAME,");
			sql.append("  :FILE_EXT,");
			sql.append("  :TC_CHECKED_BY,");
			sql.append("  :TC_CHECKED_DATE,");
			sql.append("  :TC_CHECKED_FLAG,");
			sql.append("  :SALES_EMP_NO,");
			sql.append("  :APPROVE_DATE,");
			sql.append("  :LO_NO,");
			sql.append("  :LOAN_TRND_NO,");
			sql.append("  :NEGOTIATOR,");
			sql.append("  :REF_CUSTOMER_NAME,");
			sql.append("  :CUST_CONTACT_PERSON_DTL_NO,");
			sql.append("  :NOTE,");
			sql.append("  :SS_OG_NO,");
			sql.append("  :VOID_FLAG)");
			db.update(sql.toString(), params);
			slInvoice.SQL_STATE = KEY.SQL_UPDATE;

		} else if (slInvoice.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append(" UPDATE SL_INVOICE");
			sql.append(" SET INVOICE_DATE=:INVOICE_DATE,");
			sql.append(" SO_NO= :SO_NO,");
			sql.append(" CUSTOMER_NO= :CUSTOMER_NO,");
			sql.append(" MATURITY_DATE= :MATURITY_DATE,");
			sql.append("  DESCRIPTION=:DESCRIPTION,");
			sql.append("  SALES_TYPE=:SALES_TYPE,");
			sql.append(" GRAND_TOTAL= :GRAND_TOTAL,");
			sql.append(" SALES_TOTAL= :SALES_TOTAL,");
			sql.append("  VAT=:VAT,");
			sql.append(" DISCOUNT= :DISCOUNT,");
			sql.append("  EMP_NO=:EMP_NO,");
			sql.append(" COST_NO= :COST_NO,");
			sql.append(" INST_CHARGE= :INST_CHARGE,");
			sql.append(" VAT_PCT= :VAT_PCT,");
			sql.append("  DISCOUNT_PCT=:DISCOUNT_PCT,");
			sql.append(" BU_NO=:BU_NO,");
			sql.append("  AGINGPERIOD_NO=:AGINGPERIOD_NO,");
			sql.append(" CUSTTYPE_INSTPOL_NO= :CUSTTYPE_INSTPOL_NO,");
			sql.append("  INSTPOL_NO=:INSTPOL_NO,");
			sql.append("  AC_VOUCHER_NO=:AC_VOUCHER_NO,");
			sql.append("  DISCOUNT_COST_NO=:DISCOUNT_COST_NO,");

			sql.append(" VAT_COST_NO= :VAT_COST_NO,");
			sql.append(" COMMISSION= :COMMISSION,");
			sql.append("  AIT=:AIT,");
			sql.append("  OTHER=:OTHER,");
			sql.append("  AC_POST_FLAG=:AC_POST_FLAG,");
			sql.append("  CURRENCY_NO=:CURRENCY_NO,");
			sql.append(" EXCHANGE_RATE= :EXCHANGE_RATE,");
			sql.append(" GL_POSTDATE= :GL_POSTDATE,");
			sql.append(" SHIFT_ORDER_DATE= :SHIFT_ORDER_DATE,");
			sql.append(" SUBMISSION_DATE=:SUBMISSION_DATE,");
			sql.append("  CONTRACT_NO=:CONTRACT_NO,");
			sql.append(" BL_DATE= :BL_DATE,");
			sql.append("  EXP_NO=:EXP_NO,");
			sql.append(" EXP_DATE= :EXP_DATE,");
			sql.append(" PA_DATE= :PA_DATE,");
			sql.append("  SHIPMENT_MODE=:SHIPMENT_MODE,");
			sql.append("  INVOICE_TYPE=:INVOICE_TYPE,");
			sql.append("  INVOICE_DATE_TO=:INVOICE_DATE_TO,");
			sql.append("SLA_NO= :SLA_NO,");
			sql.append(" INVOICE_DATE_FROM= :INVOICE_DATE_FROM,");
			sql.append("  SLA_AMENDMENT_NO=:SLA_AMENDMENT_NO,");
			sql.append("  ACC_NO=:ACC_NO,");
			sql.append(" DISCOUNT_ACC_NO= :DISCOUNT_ACC_NO,");
			sql.append("  VAT_ACC_NO=:VAT_ACC_NO,");
			sql.append("  SALES_ACC_NO=:SALES_ACC_NO,");
			sql.append("  SALES_RET_ACC=:SALES_RET_ACC,");
			sql.append("  AIT_ACC=:AIT_ACC,");
			sql.append("  OTHERS_ACC=:OTHERS_ACC,");
			sql.append("  COM_ACC=:COM_ACC,");
			sql.append(" OTHERS_CLEARING_ACC= :OTHERS_CLEARING_ACC,");
			sql.append("  VAT_CLEARING_ACC=:VAT_CLEARING_ACC,");
			sql.append("  ROUND_DIFF_ACC_NO=:ROUND_DIFF_ACC_NO,");
			sql.append("  APPROVE_BY=:APPROVE_BY,");
			sql.append("  DISCOUNT_ITEM=:DISCOUNT_ITEM,");
			sql.append("  DISCOUNT_INVOICE=:DISCOUNT_INVOICE,");
			sql.append(" ROUND_DIFF= :ROUND_DIFF,");
			sql.append("  SALES_TYPE_NO=:SALES_TYPE_NO,");
			sql.append(" FILE_NO= :FILE_NO,");
			sql.append("  FILE_SIZE=:FILE_SIZE,");
			sql.append("  FILE_NAME=:FILE_NAME,");
			sql.append("  FILE_EXT=:FILE_EXT,");
			sql.append("  TC_CHECKED_BY=:TC_CHECKED_BY,");
			sql.append(" TC_CHECKED_DATE= :TC_CHECKED_DATE,");
			sql.append(" TC_CHECKED_FLAG= :TC_CHECKED_FLAG,");
			sql.append("  SALES_EMP_NO=:SALES_EMP_NO,");
			sql.append(" APPROVE_DATE= :APPROVE_DATE,");
			sql.append(" LO_NO= :LO_NO,");
			sql.append("  LOAN_TRND_NO=:LOAN_TRND_NO,");
			sql.append("  NEGOTIATOR=:NEGOTIATOR,");
			sql.append("  REF_CUSTOMER_NAME=:REF_CUSTOMER_NAME,");
			sql.append("  CUST_CONTACT_PERSON_DTL_NO=:CUST_CONTACT_PERSON_DTL_NO,");
			sql.append(" NOTE= :NOTE,");

			sql.append(" VOID_FLAG =:VOID_FLAG,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

			sql.append(" WHERE SI_NO = :SI_NO");

			// sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO = :SUBBANK_OF");
			db.update(sql.toString(), params);
		} else if (slInvoice.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM SL_INVOICE WHERE SI_NO = :SI_NO");
			db.update(sql.toString(), params);
		}

		return slInvoice;

	}

	@Override
	public SlInvoicedtlDto saveSlInvoicedtl(SlInvoicedtlDto invDtl) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("SI_DTL_NO", invDtl.SI_DTL_NO);
		params.put("SI_NO", invDtl.SI_NO);
		params.put("ITEM_NO", invDtl.ITEM_NO);
		params.put("QNTY", invDtl.QNTY);
		params.put("RATE", invDtl.RATE);
		params.put("DISCOUNT", invDtl.DISCOUNT);
		params.put("DESCRIPTION", invDtl.DESCRIPTION);
		params.put("TRND_NO", invDtl.TRND_NO);
		params.put("DISCOUNT_PCT", invDtl.DISCOUNT_PCT);
		params.put("RATE_WITH_DISC", invDtl.RATE_WITH_DISC);
		params.put("COST_NO", invDtl.COST_NO);
		params.put("DISCOUNT_AMT", invDtl.DISCOUNT_AMT);

		params.put("COM_PCT", invDtl.COM_PCT);
		params.put("COM_AMT", invDtl.COM_AMT);
		params.put("VAT_PCT", invDtl.VAT_PCT);
		params.put("VAT_AMT", invDtl.VAT_AMT);
		params.put("OTHER_PCT", invDtl.OTHER_PCT);
		params.put("OTHER_AMT", invDtl.OTHER_AMT);

		params.put("AIT_PCT", invDtl.AIT_PCT);
		params.put("AIT_AMT", invDtl.AIT_AMT);
		params.put("COM_RATE", invDtl.COM_RATE);
		params.put("AIT_RATE", invDtl.AIT_RATE);
		params.put("OTHER_RATE", invDtl.OTHER_RATE);
		params.put("VAT_RATE", invDtl.VAT_RATE);

		params.put("PER_PACK_UOC_QNTY", invDtl.PER_PACK_UOC_QNTY);
		params.put("REMARKS", invDtl.REMARKS);
		params.put("ITEM_NAME_DISPLAY", invDtl.ITEM_NAME_DISPLAY);
		params.put("COLOR_NAME", invDtl.COLOR_NAME);
		params.put("ITEM_QUALITY", invDtl.ITEM_QUALITY);
		params.put("ITEM_REF_CODE", invDtl.ITEM_REF_CODE);

		params.put("ORDER_REF", invDtl.ORDER_REF);
		params.put("DISCOUNT_QTY", invDtl.DISCOUNT_QTY);
		params.put("PACK_UOM_NO", invDtl.PACK_UOM_NO);
		params.put("UNIT_CONVERSION", invDtl.UNIT_CONVERSION);
		params.put("PACK_QTY", invDtl.PACK_QTY);
		params.put("CONTRACTDTL_NO", invDtl.CONTRACTDTL_NO);

		params.put("PROCESSTYPE_NO", invDtl.PROCESSTYPE_NO);
		params.put("PACK_RATE", invDtl.PACK_RATE);
		params.put("ALTERNET_UOM", invDtl.ALTERNET_UOM);
		params.put("ALTERNET_QTY", invDtl.ALTERNET_QTY);

		params.put("COMPANY_NO", invDtl.COMPANY_NO);
		params.put("SS_CREATOR", invDtl.SS_CREATOR);
		params.put("SS_CREATED_ON", invDtl.SS_CREATED_ON);
		params.put("SS_MODIFIER", invDtl.SS_MODIFIER);
		params.put("SS_MODIFIED_ON", invDtl.SS_MODIFIED_ON);
		params.put("SS_OG_NO", invDtl.SS_OG_NO);
		params.put("PS_NODE_ID", invDtl.PS_NODE_ID);

		if (invDtl.SQL_STATE == KEY.SQL_INSERT) {

			// sequence generate
			Map<String, Object> params1 = new HashMap<>();
			invDtl.SI_DTL_NO = db.queryForObject(" SELECT S_BM_SI_DTL_NO.NEXTVAL  FROM DUAL ", params1, Long.class);
			params.put("SI_DTL_NO", invDtl.SI_DTL_NO);
			sql.append("  INSERT INTO SL_INVOICEDTL (SI_DTL_NO,");
			sql.append("  SI_NO,");
			sql.append("  ITEM_NO,");
			sql.append("  QNTY,");
			sql.append("  RATE,");
			sql.append("  DISCOUNT,");
			sql.append("  DESCRIPTION,");
			sql.append("  TRND_NO,");
			sql.append("  DISCOUNT_PCT,");
			sql.append("  RATE_WITH_DISC,");
			sql.append("  COST_NO,");
			sql.append("  DISCOUNT_AMT,");
			sql.append("  COM_PCT,");
			sql.append("  COM_AMT,");
			sql.append("  VAT_PCT,");
			sql.append("  VAT_AMT,");
			sql.append("  OTHER_PCT,");
			sql.append("  OTHER_AMT,");
			sql.append("  AIT_PCT,");
			sql.append("  AIT_AMT,");
			sql.append("  COM_RATE,");
			sql.append("  AIT_RATE,");
			sql.append("  OTHER_RATE,");
			sql.append("  VAT_RATE,");
			sql.append("  PER_PACK_UOC_QNTY,");
			sql.append("  REMARKS,");
			sql.append("  ITEM_NAME_DISPLAY,");
			sql.append(" COLOR_NAME,");
			sql.append("  ITEM_QUALITY,");
			sql.append("  ITEM_REF_CODE,");
			sql.append("  ORDER_REF,");
			sql.append("  DISCOUNT_QTY,");
			sql.append("  PACK_UOM_NO,");
			sql.append("  UNIT_CONVERSION,");
			sql.append("  PACK_QTY,");
			sql.append("  CONTRACTDTL_NO,");

			sql.append(" PROCESSTYPE_NO,");
			sql.append("  PACK_RATE,");
			sql.append("  ALTERNET_UOM,");
			sql.append("  ALTERNET_QTY,");

			sql.append("  SS_CREATOR,");
			sql.append("  SS_CREATED_ON,");
			sql.append("  SS_OG_NO,");
			sql.append("  COMPANY_NO)");
			sql.append("  VALUES (:SI_DTL_NO,");
			sql.append("  :SI_NO,");
			sql.append("  :ITEM_NO,");
			sql.append("  :QNTY,");
			sql.append("  :RATE,");
			sql.append("  :DISCOUNT,");
			sql.append("  :DESCRIPTION,");
			sql.append("  :TRND_NO,");
			sql.append("  :DISCOUNT_PCT,");
			sql.append("  :RATE_WITH_DISC,");
			// sql.append(" ACTIVE_STAT,");
			sql.append("  :COST_NO,");
			sql.append("  :DISCOUNT_AMT,");
			sql.append("  :COM_PCT,");
			sql.append("  :COM_AMT,");
			sql.append("  :VAT_PCT,");
			sql.append("  :VAT_AMT,");
			sql.append("  :OTHER_PCT,");
			sql.append("  :OTHER_AMT,");
			sql.append("  :AIT_PCT,");

			sql.append(" :COST_NO,");
			sql.append("  :AIT_AMT,");

			sql.append("  :AIT_RATE,");
			sql.append("  :OTHER_RATE,");
			sql.append("  :VAT_RATE,");
			sql.append("  :PER_PACK_UOC_QNTY,");
			sql.append("  :REMARKS,");
			sql.append("  :ITEM_NAME_DISPLAY,");
			sql.append(" :COLOR_NAME,");
			sql.append("  :ITEM_QUALITY,");
			sql.append("  :ITEM_REF_CODE,");
			sql.append("  :ORDER_REF,");
			sql.append("  :DISCOUNT_QTY,");
			sql.append("  :PACK_UOM_NO,");
			sql.append("  :UNIT_CONVERSION,");
			sql.append("  :PACK_QTY,");
			sql.append("  :CONTRACTDTL_NO,");

			sql.append(" :PROCESSTYPE_NO,");
			sql.append("  :PACK_RATE,");
			sql.append("  :ALTERNET_UOM,");
			sql.append("  :ALTERNET_QTY,");

			// sql.append(" EMP_NO,");
			sql.append(" :SS_CREATOR,");
			sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :COMPANY_NO)");

			db.update(sql.toString(), params);
			invDtl.SQL_STATE = KEY.SQL_UPDATE;

		} else if (invDtl.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE SL_INVOICEDTL");
			sql.append(" SET SI_NO= :SI_NO,");
			sql.append("  ITEM_NO=:ITEM_NO,");
			sql.append("  QNTY=:QNTY,");
			sql.append(" RATE= :RATE,");
			sql.append(" DISCOUNT= :DISCOUNT,");
			sql.append("  DESCRIPTION=:DESCRIPTION,");
			sql.append("  TRND_NO=:TRND_NO,");
			sql.append("  DISCOUNT_PCT=:DISCOUNT_PCT,");
			sql.append("  RATE_WITH_DISC=:RATE_WITH_DISC,");
			// sql.append(" ACTIVE_STAT,");
			sql.append("  COST_NO=:COST_NO,");
			sql.append("DISCOUNT_AMT=  :DISCOUNT_AMT,");
			sql.append("  COM_PCT=:COM_PCT,");
			sql.append(" COM_AMT= :COM_AMT,");
			sql.append(" VAT_PCT= :VAT_PCT,");
			sql.append(" VAT_AMT= :VAT_AMT,");
			sql.append(" OTHER_PCT= :OTHER_PCT,");
			sql.append("  OTHER_AMT=:OTHER_AMT,");
			sql.append("  AIT_PCT=:AIT_PCT,");

			sql.append(" AIT_AMT= :AIT_AMT,");
			sql.append("  COM_RATE=:COM_RATE,");
			sql.append("  AIT_RATE=:AIT_RATE,");
			sql.append(" OTHER_RATE= :OTHER_RATE,");
			sql.append(" VAT_RATE= :VAT_RATE,");
			sql.append(" PER_PACK_UOC_QNTY= :PER_PACK_UOC_QNTY,");
			sql.append("  REMARKS=:REMARKS,");
			sql.append("  ITEM_NAME_DISPLAY=:ITEM_NAME_DISPLAY,");
			sql.append(" COLOR_NAME=:COLOR_NAME,");
			sql.append(" ITEM_QUALITY= :ITEM_QUALITY,");
			sql.append("  ITEM_REF_CODE=:ITEM_REF_CODE,");
			sql.append(" ORDER_REF= :ORDER_REF,");
			sql.append("  DISCOUNT_QTY=:DISCOUNT_QTY,");
			sql.append(" PACK_UOM_NO= :PACK_UOM_NO,");
			sql.append(" UNIT_CONVERSION= :UNIT_CONVERSION,");
			sql.append("  PACK_QTY=:PACK_QTY,");
			sql.append(" CONTRACTDTL_NO= :CONTRACTDTL_NO,");

			sql.append(" PROCESSTYPE_NO=:PROCESSTYPE_NO,");
			sql.append(" PACK_RATE= :PACK_RATE,");
			sql.append("  ALTERNET_UOM=:ALTERNET_UOM,");
			sql.append(" ALTERNET_QTY= :ALTERNET_QTY,");
			// sql.append(" EMP_NO = :EMP_NO,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append(" SS_MODIFIER = :SS_MODIFIER");
			sql.append(" WHERE SI_DTL_NO = :SI_DTL_NO");
			db.update(sql.toString(), params);

		} else if (invDtl.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM SL_INVOICEDTL WHERE SI_DTL_NO = :SI_DTL_NO");
			db.update(sql.toString(), params);
		}

		// VoucherType.VTYPE_NUMBER = vType.VTYPE_NO;
		return invDtl;
	}

	@Override
	public SlCollectionDto saveCollection(SlCollectionDto slCollection) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("SC_NO", slCollection.SC_NO);
		params.put("SC_ID", slCollection.SC_ID);
		params.put("SI_NO", slCollection.SI_NO);
		params.put("COLLECTION_DATE", slCollection.COLLECTION_DATE);
		params.put("AMOUNT", slCollection.AMOUNT);
		params.put("INTEREST_AMT", slCollection.INTEREST_AMT);
		params.put("EMP_NO", slCollection.EMP_NO);
		params.put("ACC_NO", slCollection.ACC_NO);
		params.put("V_NO", slCollection.V_NO);
		params.put("DESCR", slCollection.DESCR);
		params.put("SC_FRM_INVOICE", slCollection.SC_FRM_INVOICE);
		params.put("DISC_AMT", slCollection.DISC_AMT);

		params.put("COST_NO", slCollection.COST_NO);
		params.put("DISC_COST_NO", slCollection.DISC_COST_NO);
		params.put("INT_COST_NO", slCollection.INT_COST_NO);
		params.put("VOID_FLG", slCollection.VOID_FLG);
		params.put("PAY_TYPE", slCollection.PAY_TYPE);
		params.put("DOC_NO", slCollection.DOC_NO);
		params.put("DOC_DATE", slCollection.DOC_DATE);

		params.put("BANKDTL_NO", slCollection.BANKDTL_NO);
		params.put("CC_TYPE", slCollection.CC_TYPE);
		params.put("CC_EXP_DATE", slCollection.CC_EXP_DATE);
		params.put("CC_VERIFY_NO", slCollection.CC_VERIFY_NO);
		params.put("AC_POST_FLAG", slCollection.AC_POST_FLAG);
		params.put("GL_POSTING_DATE", slCollection.GL_POSTING_DATE);
		params.put("PI_NO", slCollection.PI_NO);

		params.put("ADJ_V_NO", slCollection.ADJ_V_NO);
		params.put("CUSTOMER_NO", slCollection.CUSTOMER_NO);
		params.put("CUR_NO", slCollection.CUR_NO);
		params.put("EXCHANGE_RATE", slCollection.EXCHANGE_RATE);
		params.put("DOC_REC_NO", slCollection.DOC_REC_NO);
		params.put("BANK_NAME", slCollection.BANK_NAME);
		params.put("BANK_ACC_NO", slCollection.BANK_ACC_NO);

		params.put("SETTLEMENT_DATE", slCollection.SETTLEMENT_DATE);
		params.put("SETTLEMENT_TYPE", slCollection.SETTLEMENT_TYPE);
		params.put("DOC_STATUS_LOOKUPDTL_NO", slCollection.DOC_STATUS_LOOKUPDTL_NO);
		params.put("POST_DATED_DOC_FLG", slCollection.POST_DATED_DOC_FLG);
		params.put("AC_VTYPE_NO", slCollection.AC_VTYPE_NO);
		params.put("BU_NO", slCollection.BU_NO);
		params.put("CHK_REC_DATE", slCollection.CHK_REC_DATE);

		params.put("CHK_VOID_DATE", slCollection.CHK_VOID_DATE);
		params.put("CASH_V_NO", slCollection.CASH_V_NO);
		params.put("VOID_V_NO", slCollection.VOID_V_NO);
		params.put("VOID_POST_FLAG", slCollection.VOID_POST_FLAG);
		params.put("CASH_POST_FLAG", slCollection.CASH_POST_FLAG);
		params.put("CASH_ACC_NO", slCollection.CASH_ACC_NO);
		params.put("CHEQUE_DEPOSITE_DATE", slCollection.CHEQUE_DEPOSITE_DATE);

		params.put("RESUBMIT_DATE", slCollection.RESUBMIT_DATE);
		params.put("RESUBMIT_POST_FLAG", slCollection.RESUBMIT_POST_FLAG);
		params.put("RESUBMIT_V_NO", slCollection.RESUBMIT_V_NO);
		params.put("RETURN_TO_CUSTOMER", slCollection.RETURN_TO_CUSTOMER);
		params.put("MR_NO", slCollection.MR_NO);
		params.put("CHK_VOID2_DATE", slCollection.CHK_VOID2_DATE);
		params.put("VOID2_POST_FLAG", slCollection.VOID2_POST_FLAG);

		//
		params.put("VOID2_V_NO", slCollection.VOID2_V_NO);
		params.put("RESUBMIT2_DATE", slCollection.RESUBMIT2_DATE);
		params.put("RESUBMIT2_POST_FLAG", slCollection.RESUBMIT2_POST_FLAG);
		params.put("RESUBMIT2_V_NO", slCollection.RESUBMIT2_V_NO);
		params.put("CHK_VOID3_DATE", slCollection.CHK_VOID3_DATE);
		params.put("VOID3_POST_FLAG", slCollection.VOID3_POST_FLAG);
		params.put("VOID3_V_NO", slCollection.VOID3_V_NO);

		params.put("REF_SC_MC_NO", slCollection.REF_SC_MC_NO);
		params.put("CASH2_ACC_NO", slCollection.CASH2_ACC_NO);
		params.put("CASH3_ACC_NO", slCollection.CASH3_ACC_NO);
		params.put("SUBMIT_BU_NO", slCollection.SUBMIT_BU_NO);
		params.put("REF_COMPANY_NO", slCollection.REF_COMPANY_NO);
		params.put("CUSTOMER_RET_DATE", slCollection.CUSTOMER_RET_DATE);
		params.put("CHK_DESCRIPTION", slCollection.CHK_DESCRIPTION);

		params.put("CHK_DEP_DATE", slCollection.CHK_DEP_DATE);
		params.put("CHK_REC_NO", slCollection.CHK_REC_NO);
		params.put("DETAILS_DESCR", slCollection.DETAILS_DESCR);
		params.put("ADJ_FLAG", slCollection.ADJ_FLAG);
		params.put("REF_SC_NO", slCollection.REF_SC_NO);
		params.put("SR_NO", slCollection.SR_NO);
		params.put("BILL_NO", slCollection.BILL_NO);
		params.put("EMP_NAME", slCollection.EMP_NAME);
		params.put("ACC_NAME", slCollection.ACC_NAME);

		//
		params.put("COMPANY_NO", slCollection.COMPANY_NO);
		params.put("SS_CREATOR", slCollection.SS_CREATOR);
		params.put("SS_CREATED_ON", slCollection.SS_CREATED_ON);
		params.put("SS_MODIFIER", slCollection.SS_MODIFIER);
		params.put("SS_MODIFIED_ON", slCollection.SS_MODIFIED_ON);
		params.put("SS_OG_NO", slCollection.SS_OG_NO);
		params.put("PS_NODE_ID", slCollection.PS_NODE_ID);

		if (slCollection.SQL_STATE == KEY.SQL_INSERT) {

			// sequence generate
			Map<String, Object> params1 = new HashMap<>();
			slCollection.SC_NO = db.queryForObject(" SELECT S_BM_SLCOLLECTION.NEXTVAL  FROM DUAL ", params1,
					Long.class);
			params.put("SC_NO", slCollection.SC_NO);
			slCollection.SC_ID = String.valueOf(keyDao.getId("SL_COLLECTION", "SC_ID", null));
			params.put("SC_ID", slCollection.SC_ID);
			sql.append("  INSERT INTO SL_COLLECTION (SC_NO,");
			sql.append("  SC_ID,");
			sql.append("  SI_NO,");
			sql.append("  COLLECTION_DATE,");
			sql.append("  AMOUNT,");
			sql.append("  INTEREST_AMT,");
			sql.append("  EMP_NO,");
			sql.append("  ACC_NO,");
			sql.append("  V_NO,");
			sql.append("  DESCR,");
			sql.append("  SC_FRM_INVOICE,");
			sql.append("  DISC_AMT,");
			sql.append("  COST_NO,");
			sql.append("  DISC_COST_NO,");
			sql.append("  INT_COST_NO,");
			sql.append("  VOID_FLG,");
			sql.append("  PAY_TYPE,");
			sql.append("  DOC_NO,");
			sql.append("  DOC_DATE,");
			sql.append("  BANKDTL_NO,");
			sql.append("  CC_TYPE,");
			sql.append("  CC_EXP_DATE,");
			sql.append("  CC_VERIFY_NO,");
			sql.append("  AC_POST_FLAG,");
			sql.append("  GL_POSTING_DATE,");
			sql.append("  PI_NO,");
			sql.append("  ADJ_V_NO,");
			sql.append("  CUSTOMER_NO,");
			sql.append("  CUR_NO,");
			sql.append("  EXCHANGE_RATE,");
			sql.append("  DOC_REC_NO,");
			sql.append("  BANK_NAME,");
			sql.append("  BANK_ACC_NO,");
			sql.append("  SETTLEMENT_DATE,");
			sql.append("  SETTLEMENT_TYPE,");
			sql.append("  DOC_STATUS_LOOKUPDTL_NO,");
			sql.append("  POST_DATED_DOC_FLG,");
			sql.append("  AC_VTYPE_NO,");
			sql.append("  BU_NO,");
			sql.append("  CHK_REC_DATE,");
			sql.append("  CHK_VOID_DATE,");
			sql.append("  CASH_V_NO,");
			sql.append("  VOID_V_NO,");

			sql.append("  VOID_POST_FLAG,");
			sql.append("  CASH_POST_FLAG,");
			sql.append("  CASH_ACC_NO,");
			sql.append("  CHEQUE_DEPOSITE_DATE,");
			sql.append("  RESUBMIT_POST_FLAG,");
			sql.append("  RESUBMIT_V_NO,");
			sql.append("  RETURN_TO_CUSTOMER,");
			sql.append("  MR_NO,");

			sql.append("  CHK_VOID2_DATE,");
			sql.append("  VOID2_POST_FLAG,");
			sql.append("  VOID2_V_NO,");
			sql.append("  RESUBMIT2_DATE,");
			sql.append("  RESUBMIT2_POST_FLAG,");
			sql.append("  RESUBMIT2_V_NO,");
			sql.append("  CHK_VOID3_DATE,");
			sql.append("  VOID3_POST_FLAG,");
			sql.append("  VOID3_V_NO,");
			sql.append("  REF_SC_MC_NO,");
			sql.append("  CASH2_ACC_NO,");
			sql.append("  CASH3_ACC_NO,");
			sql.append("  SUBMIT_BU_NO,");
			sql.append("  REF_COMPANY_NO,");
			sql.append("  CUSTOMER_RET_DATE,");
			sql.append("  CHK_DESCRIPTION,");
			// sql.append(" EMP_NO,");

			sql.append("  CHK_DEP_DATE,");
			sql.append("  CHK_REC_NO,");
			sql.append("  DETAILS_DESCR,");
			sql.append("  ADJ_FLAG,");
			sql.append("  REF_SC_NO,");
			sql.append("  SR_NO,");
			sql.append("  BILL_NO,");

			//
			// sql.append(" EMP_NO,");
			sql.append(" SS_CREATOR,");
			sql.append("  SS_CREATED_ON,");
			sql.append("  SS_OG_NO,");
			sql.append("  COMPANY_NO)");
			sql.append("  VALUES (:SC_NO,");
			sql.append("  :SC_ID,");
			sql.append("  :SI_NO,");
			sql.append("  :COLLECTION_DATE,");
			sql.append("  :AMOUNT,");
			sql.append("  :INTEREST_AMT,");
			sql.append("  :EMP_NO,");
			sql.append("  :ACC_NO,");
			sql.append("  :V_NO,");
			sql.append("  :DESCR,");
			sql.append("  :SC_FRM_INVOICE,");
			sql.append(" : DISC_AMT,");
			sql.append("  :COST_NO,");
			sql.append("  :DISC_COST_NO,");
			sql.append("  :INT_COST_NO,");
			sql.append("  :VOID_FLG,");
			sql.append("  :PAY_TYPE,");
			sql.append("  :DOC_NO,");
			sql.append("  :DOC_DATE,");
			sql.append("  :BANKDTL_NO,");
			sql.append("  :CC_TYPE,");
			sql.append("  :CC_EXP_DATE,");
			sql.append("  :CC_VERIFY_NO,");
			sql.append("  :AC_POST_FLAG,");
			sql.append("  :GL_POSTING_DATE,");
			sql.append("  :PI_NO,");
			sql.append("  :ADJ_V_NO,");
			sql.append(" : CUSTOMER_NO,");
			sql.append("  :CUR_NO,");
			sql.append("  :EXCHANGE_RATE,");
			sql.append("  :DOC_REC_NO,");
			sql.append("  :BANK_NAME,");
			sql.append("  :BANK_ACC_NO,");
			sql.append("  :SETTLEMENT_DATE,");
			sql.append("  :SETTLEMENT_TYPE,");
			sql.append("  :DOC_STATUS_LOOKUPDTL_NO,");
			sql.append("  :POST_DATED_DOC_FLG,");
			sql.append("  :AC_VTYPE_NO,");
			sql.append("  :BU_NO,");
			sql.append("  :CHK_REC_DATE,");
			sql.append("  :CHK_VOID_DATE,");
			sql.append("  :CASH_V_NO,");
			sql.append("  :VOID_V_NO,");

			sql.append("  :VOID_POST_FLAG,");
			sql.append("  :CASH_POST_FLAG,");
			sql.append("  :CASH_ACC_NO,");
			sql.append("  :CHEQUE_DEPOSITE_DATE,");
			sql.append("  :RESUBMIT_POST_FLAG,");
			sql.append("  :RESUBMIT_V_NO,");
			sql.append("  :RETURN_TO_CUSTOMER,");
			sql.append("  :MR_NO,");

			sql.append("  :CHK_VOID2_DATE,");
			sql.append("  :VOID2_POST_FLAG,");
			sql.append("  :VOID2_V_NO,");
			sql.append("  :RESUBMIT2_DATE,");
			sql.append("  :RESUBMIT2_POST_FLAG,");
			sql.append("  :RESUBMIT2_V_NO,");
			sql.append("  :CHK_VOID3_DATE,");
			sql.append("  :VOID3_POST_FLAG,");
			sql.append("  :VOID3_V_NO,");
			sql.append("  :REF_SC_MC_NO,");
			sql.append("  :CASH2_ACC_NO,");
			sql.append("  :CASH3_ACC_NO,");
			sql.append("  :SUBMIT_BU_NO,");
			sql.append("  :REF_COMPANY_NO,");
			sql.append("  :CUSTOMER_RET_DATE,");
			sql.append("  :CHK_DESCRIPTION,");
			// sql.append(" EMP_NO,");

			sql.append("  :CHK_DEP_DATE,");
			sql.append("  :CHK_REC_NO,");
			sql.append("  :DETAILS_DESCR,");
			sql.append("  :ADJ_FLAG,");
			sql.append("  :REF_SC_NO,");
			sql.append("  :SR_NO,");
			sql.append("  :BILL_NO,");
			// sql.append(" EMP_NO,");
			sql.append(" :SS_CREATOR,");
			sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :COMPANY_NO)");

			db.update(sql.toString(), params);
			slCollection.SQL_STATE = KEY.SQL_UPDATE;

		} else if (slCollection.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE SL_COLLECTION");
			sql.append("  SET SI_NO = :SI_NO,");
			sql.append("  COLLECTION_DATE=:COLLECTION_DATE,");
			sql.append("  AMOUNT=:AMOUNT,");
			sql.append("  INTEREST_AMT=:INTEREST_AMT,");
			sql.append(" EMP_NO= :EMP_NO,");
			sql.append(" ACC_NO= :ACC_NO,");
			sql.append(" V_NO= :V_NO,");
			sql.append("  DESCR=:DESCR,");
			sql.append(" SC_FRM_INVOICE= :SC_FRM_INVOICE,");
			sql.append(" DISC_AMT=:DISC_AMT,");
			sql.append("  COST_NO=:COST_NO,");
			sql.append("  DISC_COST_NO=:DISC_COST_NO,");
			sql.append("  INT_COST_NO=:INT_COST_NO,");
			sql.append(" VOID_FLG= :VOID_FLG,");
			sql.append("  PAY_TYPE=:PAY_TYPE,");
			sql.append("  DOC_NO=:DOC_NO,");
			sql.append("  DOC_DATE=:DOC_DATE,");
			sql.append("  BANKDTL_NO=:BANKDTL_NO,");
			sql.append("  CC_TYPE=:CC_TYPE,");
			sql.append("  CC_EXP_DATE=:CC_EXP_DATE,");
			sql.append("  CC_VERIFY_NO=:CC_VERIFY_NO,");
			sql.append("  AC_POST_FLAG=:AC_POST_FLAG,");
			sql.append("  GL_POSTING_DATE=:GL_POSTING_DATE,");
			sql.append(" PI_NO= :PI_NO,");
			sql.append(" ADJ_V_NO= :ADJ_V_NO,");
			sql.append(" CUSTOMER_NO=: CUSTOMER_NO,");
			sql.append("  CUR_NO=:CUR_NO,");
			sql.append("  EXCHANGE_RATE=:EXCHANGE_RATE,");
			sql.append(" DOC_REC_NO= :DOC_REC_NO,");
			sql.append("  BANK_NAME=:BANK_NAME,");
			sql.append("  BANK_ACC_NO=:BANK_ACC_NO,");
			sql.append("  SETTLEMENT_DATE=:SETTLEMENT_DATE,");
			sql.append(" SETTLEMENT_TYPE= :SETTLEMENT_TYPE,");
			sql.append(" DOC_STATUS_LOOKUPDTL_NO= :DOC_STATUS_LOOKUPDTL_NO,");
			sql.append(" POST_DATED_DOC_FLG= :POST_DATED_DOC_FLG,");
			sql.append(" AC_VTYPE_NO= :AC_VTYPE_NO,");
			sql.append(" BU_NO= :BU_NO,");
			sql.append(" CHK_REC_DATE= :CHK_REC_DATE,");
			sql.append(" CHK_VOID_DATE= :CHK_VOID_DATE,");
			sql.append("  CASH_V_NO=:CASH_V_NO,");
			sql.append(" VOID_V_NO= :VOID_V_NO,");

			sql.append(" VOID_POST_FLAG= :VOID_POST_FLAG,");
			sql.append(" CASH_POST_FLAG= :CASH_POST_FLAG,");
			sql.append(" CASH_ACC_NO=:CASH_ACC_NO,");
			sql.append(" CHEQUE_DEPOSITE_DATE= :CHEQUE_DEPOSITE_DATE,");
			sql.append(" RESUBMIT_POST_FLAG= :RESUBMIT_POST_FLAG,");
			sql.append(" RESUBMIT_V_NO= :RESUBMIT_V_NO,");
			sql.append(" RETURN_TO_CUSTOMER= :RETURN_TO_CUSTOMER,");
			sql.append(" MR_NO= :MR_NO,");

			sql.append("CHK_VOID2_DATE=  :CHK_VOID2_DATE,");
			sql.append(" VOID2_POST_FLAG= :VOID2_POST_FLAG,");
			sql.append(" VOID2_V_NO= :VOID2_V_NO,");
			sql.append(" RESUBMIT2_DATE= :RESUBMIT2_DATE,");
			sql.append("  RESUBMIT2_POST_FLAG=:RESUBMIT2_POST_FLAG,");
			sql.append("RESUBMIT2_V_NO=  :RESUBMIT2_V_NO,");
			sql.append(" CHK_VOID3_DATE= :CHK_VOID3_DATE,");
			sql.append("VOID3_POST_FLAG = :VOID3_POST_FLAG,");
			sql.append(" VOID3_V_NO= =:VOID3_V_NO,");
			sql.append(" REF_SC_MC_NO= :REF_SC_MC_NO,");
			sql.append(" CASH2_ACC_NO= :CASH2_ACC_NO,");
			sql.append(" CASH3_ACC_NO= :CASH3_ACC_NO,");
			sql.append(" SUBMIT_BU_NO= :SUBMIT_BU_NO,");
			sql.append(" REF_COMPANY_NO= :REF_COMPANY_NO,");
			sql.append(" CUSTOMER_RET_DATE= :CUSTOMER_RET_DATE,");
			sql.append("CHK_DESCRIPTION=  :CHK_DESCRIPTION,");
			// sql.append(" EMP_NO,");

			sql.append(" CHK_DEP_DATE= :CHK_DEP_DATE,");
			sql.append(" CHK_REC_NO= :CHK_REC_NO,");
			sql.append("  DETAILS_DESCR=:DETAILS_DESCR,");
			sql.append("  ADJ_FLAG=:ADJ_FLAG,");
			sql.append(" REF_SC_NO= :REF_SC_NO,");
			sql.append("  SR_NO=:SR_NO,");
			sql.append("  BILL_NO=:BILL_NO,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append(" SS_MODIFIER = :SS_MODIFIER");
			sql.append("  WHERE SC_NO = :SC_NO");
			db.update(sql.toString(), params);

		} else if (slCollection.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM SL_COLLECTION WHERE SC_NO = :SC_NO");
			db.update(sql.toString(), params);
		}

		// VoucherType.VTYPE_NUMBER = vType.VTYPE_NO;
		return slCollection;
	}

	@Override
	public Map deleteVoucher(SlInvoice data) {

		Map<String, Object> param = new HashMap();
		param.put("P_AC_VOUCHER_NO", data.AC_VOUCHER_NO);
		param.put("P_SI_NO", data.SI_NO);

		Map result = spRepo.callProcedure(null, "PS_SL1014_DELETE_VOUCHER", param);
		return result;

	}

	@Override
	public Map saveGlPost(SlInvoice slInvoice) {

		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", slInvoice.TRN_NO);
		param.put("P_TRN_ID", slInvoice.TRN_ID);
		param.put("P_TRN_DATE", slInvoice.TRN_DATE);
		param.put("P_DEL_TYPE", slInvoice.DEL_TYPE);
		param.put("P_SO_NO", slInvoice.SO_NO);
		param.put("P_CUSTOMER_NO", slInvoice.CUSTOMER_NO);
		param.put("P_CURR_BU", slInvoice.CURR_BU);
		param.put("P_EXCHANGE_RATE", slInvoice.EXCHANGE_RATE);

		param.put("P_CURRENCY_NO", slInvoice.CURRENCY_NO);
		param.put("P_ORDER_TYPE", slInvoice.ORDER_TYPE);
		param.put("P_ORDER_FORM", slInvoice.ORDER_FORM);

		param.put("P_NARATION", slInvoice.NARATION);
		param.put("P_GRAND_TOTAL", slInvoice.GRAND_TOTAL);
		param.put("P_ACC_NO", slInvoice.ACC_NO);

		param.put("P_ACC_NAME", slInvoice.ACC_NAME);
		param.put("P_POST_FLAG", slInvoice.POST_FLAG);
		param.put("P_V_NO", slInvoice.V_NO);

		Map result = spRepo.callProcedure(null, "PS_SL1014_SALES_INVOICE_POST", param);
		return result;

	}

	@Override
	public Map savePost(SlInvoice slInvoice) {

		Map<String, Object> param = new HashMap();
		param.put("P_GL_POSTDATE", slInvoice.GL_POSTDATE);
		param.put("P_AC_POST_FLAG", slInvoice.AC_POST_FLAG);
		param.put("P_CUSTOMER_NO", slInvoice.CUSTOMER_NO);
		param.put("P_SALES_TYPE_NO", slInvoice.SALES_TYPE_NO);

		param.put("P_CONTRACT_NO", slInvoice.CONTRACT_NO);
		param.put("P_GRAND_TOTAL", slInvoice.GRAND_TOTAL);
		param.put("P_COMMISSION", slInvoice.COMMISSION);
		param.put("P_SALES_TOTAL", slInvoice.SALES_TOTAL);

		param.put("P_SI_NO", slInvoice.SI_NO);
		param.put("P_AIT", slInvoice.AIT);
		param.put("P_DISCOUNT", slInvoice.DISCOUNT);

		Map result = spRepo.callProcedure(null, "PS_SL1014_SALES_POST", param);

		return result;

	}

	@Override
	public String glChkVoucher(SlInvoice data) {

		Map<String, Object> param = new HashMap();
		param.put("P_AC_VOUCHER_NO", data.AC_VOUCHER_NO);
		param.put("P_GL_POSTDATE", data.GL_POSTDATE);
		param.put("P_MODULE", "SL");
		param.put("P_CK_TYPE", "D");

		data.VOUCHER_CHK = spRepo.callFunctionString("FG_SL_COMM_GL_CHECKING", param);

		return data.VOUCHER_CHK;

	}

	@Override
	public Map invoicePreInsert(SlInvoice master) {
		Map<String, Object> param = new HashMap();
		param.put("P_SALES_EMP_NO", master.SALES_EMP_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_SALES_TYPE_NO", master.SALES_TYPE_NO);
		param.put("P_INVOICE_DATE", master.INVOICE_DATE);
		param.put("P_SALES_TYPE", master.SALES_TYPE);
		param.put("P_BU_NO", master.BU_NO);
		param.put("P_SI_ID", master.SI_ID);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICE_PRE_INSERT", param);

		return result;

	}

	@Override
	public Map invoicePostInsert(SlInvoice master) {
		Map<String, Object> param = new HashMap();
		param.put("P_SI_NO", master.SI_NO);
		param.put("P_BU_NO", master.BU_NO);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICE_POST_INSERT", param);

		return result;

	}

	@Override
	public Map invoicePreDelete(SlInvoice master) {
		Map<String, Object> param = new HashMap();
		param.put("P_SI_NO", master.SI_NO);
		param.put("P_AC_VOUCHER_NO", master.AC_VOUCHER_NO);
		param.put("P_GL_POSTDATE", master.GL_POSTDATE);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICE_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map invoicePreUpdate(SlInvoice master) {
		Map<String, Object> param = new HashMap();
		param.put("P_AC_VOUCHER_NO", master.AC_VOUCHER_NO);
		param.put("P_GL_POSTDATE", master.GL_POSTDATE);
		param.put("P_INVOICE_DATE", master.INVOICE_DATE);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_SALES_EMP_NO", master.SALES_EMP_NO);
		param.put("P_SALES_TYPE_NO", master.SALES_TYPE_NO);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICE_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map invoicedtlPreInsert(SlInvoice master, SlInvoicedtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_QNTY", dtl.QNTY);
		param.put("P_RATE", dtl.RATE);
		param.put("P_UNIT_CONVERSION", dtl.UNIT_CONVERSION);
		param.put("P_AC_VOUCHER_NO", master.AC_VOUCHER_NO);
		param.put("P_GL_POSTDATE", master.GL_POSTDATE);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICEDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map invoicedtlPreUpdate(SlInvoice master, SlInvoicedtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_QNTY", dtl.QNTY);
		param.put("P_RATE", dtl.RATE);
		param.put("P_AC_VOUCHER_NO", master.AC_VOUCHER_NO);
		param.put("P_GL_POSTDATE", master.GL_POSTDATE);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICEDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map invoicedtlPreDelete(SlInvoice master, SlInvoicedtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_AC_VOUCHER_NO", master.AC_VOUCHER_NO);
		param.put("P_GL_POSTDATE", master.GL_POSTDATE);

		Map result = spRepo.callProcedure("PG_SL1014_INVOICEDTL_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map slCollectionPreInsert(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_SI_NO", data.get("SI_NO"));
		param.put("P_ACC_NO", data.get("ACC_NO"));
		param.put("P_DOC_NO", data.get("DOC_NO"));
		param.put("P_PAY_TYPE", data.get("PAY_TYPE"));
		param.put("P_DOC_REC_NO", data.get("DOC_REC_NO"));
		param.put("P_COLLECTION_DATE", data.get("COLLECTION_DATE"));
		param.put("P_COST_NO", data.get("COST_NO"));
		param.put("P_AC_VOUCHER_NO", data.get("AC_VOUCHER_NO"));
		param.put("P_GL_POSTDATE", data.get("GL_POSTDATE"));

		Map result = spRepo.callProcedure("PG_SL1014_COLLECTION_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map slCollectionPreUpdate(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_COLLECTION_DATE", data.get("COLLECTION_DATE"));
		param.put("P_PAY_TYPE", data.get("PAY_TYPE"));
		param.put("P_DOC_REC_NO", data.get("DOC_REC_NO"));
		param.put("P_DOC_NO", data.get("DOC_NO"));
		param.put("P_V_NO", data.get("V_NO"));
		param.put("P_ACC_NO", data.get("ACC_NO"));
		param.put("P_COST_NO", data.get("COST_NO"));
		param.put("P_GL_POSTING_DATE", data.get("GL_POSTING_DATE"));

		Map result = spRepo.callProcedure("PG_SL1014_COLLECTION_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map slCollectionPostInsert(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_SALES_TYPE", data.get("SALES_TYPE"));
		param.put("P_COST_NO", data.get("COST_NO"));
		param.put("P_DESCR", data.get("DESCR"));
		param.put("P_SC_NO", data.get("SC_NO"));
		param.put("P_BU_NO", data.get("BU_NO"));
		param.put("P_EXCHANGE_RATE", data.get("EXCHANGE_RATE"));
		param.put("P_SC_ID", data.get("SC_ID"));
		param.put("P_CUSTOMER_NO", data.get("CUSTOMER_NO"));
		param.put("P_CUR_NO", data.get("CUR_NO"));
		param.put("P_PI_NO", data.get("PI_NO"));
		param.put("P_SI_NO", data.get("SI_NO"));
		param.put("P_AMOUNT", data.get("P_AMOUNT"));
		param.put("P_CURRENCY_NO", data.get("CURRENCY_NO"));
		param.put("P_SS_CREATOR", auth.getUserNo());
		param.put("P_SS_CREATED_ON", LocalDateTime.now());
		param.put("P_SS_MODIFIER", auth.getUserNo());
		param.put("P_SS_MODIFIED_ON", LocalDateTime.now());
		param.put("P_COLLECTION_DATE", data.get("COLLECTION_DATE"));

		Map result = spRepo.callProcedure("PG_SL1014_COLLECTION_POST_INSERT", param);
		return result;
	}

	@Override
	public Map slCollectionPostUpdate(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_SC_NO", data.get("SC_NO"));
		param.put("P_PI_NO", data.get("PI_NO"));
		param.put("P_SI_NO", data.get("SI_NO"));
		param.put("P_AMOUNT", data.get("P_AMOUNT"));
		param.put("P_CUR_NO", data.get("CUR_NO"));
		param.put("P_CUSTOMER_NO", data.get("CUSTOMER_NO"));
		param.put("P_DESCR", data.get("DESCR"));
		param.put("P_BU_NO", data.get("BU_NO"));
		param.put("P_EXCHANGE_RATE", data.get("EXCHANGE_RATE"));
		param.put("P_COST_NO", data.get("COST_NO"));
		param.put("P_SC_ID", data.get("SC_ID"));
		param.put("P_CURRENCY_NO", data.get("P_CURRENCY_NO"));
		param.put("P_SS_CREATOR", auth.getUserNo());
		param.put("P_SS_CREATED_ON", LocalDateTime.now());
		param.put("P_SS_MODIFIER", auth.getUserNo());
		param.put("P_SS_MODIFIED_ON", LocalDateTime.now());
		param.put("P_COLLECTION_DATE", data.get("COLLECTION_DATE"));

		Map result = spRepo.callProcedure("PG_SL1014_COLLECTION_POST_UPDATE", param);
		return result;
	}

	@Override
	public Map slCollectionPreDelete(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_SC_NO", data.get("P_SC_NO"));
		param.put("P_V_NO", data.get("V_NO"));
		param.put("P_GL_POSTDATE", data.get("GL_POSTDATE"));

		Map result = spRepo.callProcedure("PG_SL1014_COLLECTION_PRE_DELETE", param);
		return result;
	}

}
