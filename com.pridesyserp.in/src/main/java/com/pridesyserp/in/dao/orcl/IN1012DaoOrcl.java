/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1012Dao;
import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBilldtl;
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
public class IN1012DaoOrcl implements IN1012Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1012DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public void procChkBudgetValue(InBilldtl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_BUDGET_NO", master.BUDGET_NO);
		param01.put("P_BILL_NO", master.BILL_NO);
		param01.put("P_BILL_QTY", master.BILL_QTY);
		param01.put("P_UNIT_PRICE", master.UNIT_PRICE);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_NET_TOTAL", master.NET_TOTAL);
		param01.put("P_AMOUNT", master.AMOUNT);
		param01.put("P_SUPPOFFER_NO", master.SUPPOFFER_NO);

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PS_IN1012_CHECK_BUDGET_VALUE", param01);

	}

	@Override
	public Map savePostApproved(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_AUDIT_BY", master.AUDIT_BY);
		param.put("P_APPROVE_BY", master.APPROVE_BY);
		param.put("P_SS_CREATOR", master.SS_CREATOR);
		param.put("P_SUPPLIER_BILL_NO", master.SUPPLIER_BILL_NO);
		param.put("P_APPROVE_CHECK", master.APPROVE_CHECK);
		param.put("P_MATURITY_DATE", master.MATURITY_DATE);

		param.put("P_BANK_MATURITY_DT", master.BANK_MATURITY_DT);
		param.put("P_BL_DATE", master.BL_DATE);

		param.put("P_ACCEPTANCE_DATE", master.ACCEPTANCE_DATE);
		param.put("P_BANK_ACCEPTANCE_DATE", master.BANK_ACCEPTANCE_DATE);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1012_POST_APPROVE", param);
		return result;

	}

	@Override
	public Map savePostAudit(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_AUDITED_VALUE", master.AUDITED_VALUE);
		param.put("P_GRAND_TTL_ADD_VALUE", master.GRAND_TTL_ADD_VALUE);
		param.put("P_AUDIT_CHECK", master.AUDIT_CHECK);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1012_POST_AUDIT", param);
		return result;

	}

	@Override
	public Map savePostVoucher(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_V_NO", master.V_NO);
		param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_GL_POSTING", master.GL_POSTING);
		param.put("P_AUDIT_CHECK", master.AUDIT_CHECK);
		param.put("P_GR_TOTAL", master.GR_TOTAL);
		param.put("P_DISCOUNT", master.DISCOUNT);
		param.put("P_POSTDATE", master.POSTDATE);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1012_POST_VOUCHER", param);
		return result;
		// dtlTrn.OUT_MESSEGE = ParserUtils.getString(result, "P_OUT_MSG");
		// result.put("GL_CHECK", master.GL_CHECK);
	}

	@Override
	public Map getBillValue(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_WO_NO", master.WO_NO);
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_LO_NO", master.LO_NO);
		param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1012_BILL_VALUE", param);
		return result;

	}

	@Override
	public Map getValue(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_WO_NO", master.WO_NO);
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_LO_NO", master.LO_NO);
		param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1012_VALUE", param);
		return result;

	}

	@Override
	public Map procSendtoColl(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_COLL", master.COLL);
		param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_BILL_DATE", master.BILL_DATE);
		param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
		param.put("P_BILL_ID", master.BILL_ID);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1012_SEND_TO_COLL", param);
		return result;

	}

	@Override
	public void preDelete(Long billNo) {
		Map<String, Object> param = new HashMap<>();
		param.put("BILL_NO", billNo);
		String query1 = "DELETE FROM IN_BILL_ACTION WHERE BILL_NO = :BILL_NO";
		String query2 = "DELETE FROM IN_BLAPPROVAL WHERE BILL_NO = :BILL_NO";

		db.update(query1, param);
		db.update(query2, param);
	}

	@Override
	public Map getBillChallanEntry(InBill master) {
		Map<String, Object> param = new HashMap();
		param.put("P_BILL_NO", master.BILL_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1012_BILL_CHALLAN_POST", param);
		return result;
	}

	@Override
	public Map billChallanPreInsertPreUpdate(Map<String, Object> request) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRND_NOS", request.get("TRND_NOS"));

		Map result = spRepo.callProcedure("PG_IN1012_BILL_CHALLAN_PRE_POST", param);
		return result;
	}
}
