/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1050Dao;
import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBilldtl;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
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
public class IN1050DaoOrcl implements IN1050Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1050DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public void procPostUpdate(Map<String, Object> master) {
		java.sql.Date acceptanceDate = null;

		Object dateObj = master.get("ACCEPTANCE_DATE");

		if (dateObj != null) {
			String dateStr = dateObj.toString();
			if (!dateStr.trim().isEmpty()) {
				Date utilDate = Date.from(Instant.parse(dateStr));
				acceptanceDate = new java.sql.Date(utilDate.getTime());
			}
		}

		Map<String, Object> param = new HashMap();
		param.put("P_BILL_NO", master.get("BILL_NO"));
		param.put("P_APPROVE_CHECK", master.get("APPROVE_FLAG"));
		param.put("P_PURCONTRACT_NO", master.get("PURCONTRACT_NO"));
		param.put("P_WO_NO", master.get("WO_NO"));
		param.put("P_ACCEPTANCE_VALUE", master.get("ACCEPTANCE_VALUE"));
		param.put("P_CUR_NO", master.get("CUR_NO"));
		param.put("P_EXCHANGE_RATE", master.get("EXCHANGE_RATE"));
		param.put("P_COST_NO", master.get("COST_NO"));
		param.put("P_DESCR", master.get("DESCR"));
		param.put("P_SUPPLIER_NO", master.get("SUPPLIER_NO"));
		param.put("P_ACCEPTANCE_DATE", acceptanceDate);
		param.put("P_PAYROLLDTL", 1);
		param.put("P_SUPPOFFER_NO", master.get("SUPPOFFER_NO"));

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PS_IN1050_POST_UPDATE", param);

	}

	@Override
	public Map savePostVoucher(InBill master) {

		Map<String, Object> param = new HashMap();
		param.put("P_BILL_NO", master.BILL_NO);
		param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
		param.put("P_V_NO", master.V_NO);
		param.put("P_DISCOUNT", master.DISCOUNT);
		param.put("P_GR_TOTAL", master.GR_TOTAL);
		param.put("P_GL_POSTING", master.GL_POSTING);
		param.put("P_POSTDATE", master.POSTDATE);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1050_POST_VOUCHER", param);
		return result;

	}

	@Override
	public Map getData(InBilldtl master) {

		Map<String, Object> param02 = new HashMap();
		param02.put("P_PURCONTRACT_NO", master.PURCONTRACT_NO);
		param02.put("P_ITEM_NO", master.ITEM_NO);

		param02.put("G_COMPANY_NO", auth.getCompanyNo());
		param02.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callFunctionMap(null, "FG_IN1050_GET_PENDING_QTY", param02);
		master.PENDING_QTY = ParserUtils.getDouble(result, "PENDING_QTY");
		return result;
	}

}
