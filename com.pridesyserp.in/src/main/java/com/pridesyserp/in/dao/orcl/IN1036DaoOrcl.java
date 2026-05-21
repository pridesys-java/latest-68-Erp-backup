/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1036Dao;
import com.pridesyserp.in.jpa.entity.InPurconacc;
import com.pridesyserp.in.jpa.entity.InPurcontract;
import com.pridesyserp.in.jpa.entity.InPurcontractdtl;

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
public class IN1036DaoOrcl implements IN1036Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1036DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map saveSuppOffUpdatet(InPurcontract master) {

		Map<String, Object> param = new HashMap();
		param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
		param.put("P_SUPPOFFER_NO", master.SUPPOFFER_NO);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1036_SUPP_OFF_UPDATE", param);

		return result;

	}

	@Override
	public Map saveProcessApprove(InPurcontract master) {

		Map<String, Object> param = new HashMap();
		param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);
		param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
		param.put("P_OWN_BANKDTL_NO", master.OWN_BANKDTL_NO);
		param.put("P_AMENDMENT_NO", master.AMENDMENT_NO);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1036_APPROVE", param);

		return result;

	}

	@Override
	public Map savePostVoucher(InPurcontract master) {

		Map<String, Object> param = new HashMap();
		param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);
		param.put("P_POST_DATE", master.POST_DATE);
		param.put("P_GL_CHECK", master.GL_CHECk);
		param.put("P_VOUCHER_OPTION", master.VOUCHER_OPTION);
		param.put("P_V_NO", master.V_NO);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1036_POST_VOUCHER", param);
		return result;

	}

	@Override
	public Map getSupOffItem(InPurcontract master) {

		Map<String, Object> param = new HashMap();
		param.put("P_SUPPOFFER_LIST", master.SUPPOFFER_LIST);
		param.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());
		Map result = spRepo.callProcedure(null, "PG_IN1036_SUP_OFF_ITEM", param);
		return result;

	}

	@Override
	public void procPurContactAcc(InPurconacc master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_PURCONACC_NO", master.PURCONACC_NO);
		param01.put("P_PURDOCUMENT_ID", master.PURDOCUMENT_ID);
		param01.put("P_SUPP_ACC_NO", master.SUPP_ACC_NO);
		param01.put("P_ACC_NO", master.ACC_NO);
		param01.put("P_OPENING_DATE", master.OPENING_DATE);
		param01.put("P_DR", master.DR);
		param01.put("P_CR", master.CR);
		param01.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
		param01.put("P_COST_NO", master.COST_NO);
		param01.put("P_DTL_DESCR", master.DTL_DESCR);
		param01.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param01.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PS_IN1036_PURCONACC_P_INSERT", param01);

	}

	@Override
	public void purcontractdtlPostInsert(InPurcontractdtl dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_PURCONTRACT_NO", dtl.PURCONTRACT_NO);
		param.put("P_PURCONTDTL_NO", dtl.PURCONTDTL_NO);
		param.put("P_SUPPOFFERDTL_NO", dtl.SUPPOFFERDTL_NO);

		spRepo.callProcedure(null, "PG_IN1036_PURCONTRACTDTL_POST_INSERT", param);
	}

}
