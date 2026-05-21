/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1002Dao;
import com.pridesyserp.hr.dto.HR_EmpImgDto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1002 Personnel Info.
 */
@Repository
public class HR1002DaoOrcl implements HR1002Dao {

	private final NamedParameterJdbcTemplate db;
	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public HR1002DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map deleteEmpPermanent(Long empNo) {

		Map<String, Object> param = new HashMap();
		param.put("P_EMP_NO", empNo);
		Map result = spRepo.callProcedure(null, "PS_HR1002_DELETE_EMP_PERMANEN", param);

		return result;

	}

	@Override
	public HrEmp saveReporting(HrEmp data) {
		Map<String, Object> param = new HashMap();
		param.put("P_REPORTING_NO", data.REPORTING_NO);
		param.put("P_EMP_LIST", data.EMP_LIST);
		Map result = spRepo.callProcedure(null, "PS_HR1002_REPORTING_UPDATE", param);

		data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
		data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

		return data;

	}

	@Override
	public HR_EmpImgDto saveEmpImage(HR_EmpImgDto emp) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("EMP_NO", emp.EMP_NO);
		// params.put("EMP_PHOTO", emp.EMP_PHOTO.getBytes() );
		// params.put("EMP_SIGN", emp.EMP_SIGN.getBytes() );

		if (emp.SQL_STATE == KEY.SQL_INSERT) {

			sql.append("  INSERT INTO HR_EMP_IMAGE (EMP_NO,");
			sql.append("  EMP_PHOTO,");
			sql.append("  EMP_SIGN");
			sql.append("  VALUES (:EMP_NO,");
			sql.append("  :EMP_PHOTO,");
			sql.append("  :EMP_SIGN)");

			db.update(sql.toString(), params);
			emp.SQL_STATE = KEY.SQL_UPDATE;

		} else if (emp.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE HR_EMP_IMAGE");
			sql.append("  SET EMP_PHOTO = :EMP_PHOTO,");
			sql.append("  EMP_SIGN = :EMP_SIGN");

			sql.append("  WHERE EMP_NO = :EMP_NO");
			db.update(sql.toString(), params);

		} else if (emp.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM HR_EMP_IMAGE WHERE EMP_NO = :EMP_NO");
			db.update(sql.toString(), params);
		}

		return emp;
	}

	@Override
	public Map procIncUpdPolEmp(HrEmp data) {

		Map<String, Object> param = new HashMap();
		param.put("P_EMP_NO", data.EMP_NO);
		param.put("P_POLEMPMASTER_NO", data.POLEMPMASTER_NO);
		param.put("P_JOIN_DATE", data.JOIN_DATE);
		Map result = spRepo.callProcedure(null, "PS_HR1002_INS_UPD_POLEMP", param);

		return result;

	}

	@Override
	public HrEmp procGenerateCardNo(HrEmp data) {

		Map<String, Object> param = new HashMap();
		param.put("P_EMP_ID", data.EMP_ID);
		param.put("P_JOIN_DATE", data.JOIN_DATE);
		param.put("P_CARD_GENERATE_TYPE", data.CARD_GENERATE_TYPE);
		Map result = spRepo.callProcedure(null, "PG_HR1002_GENERATE_CARD_NO", param);
		data.OUT_CARD_NO = ParserUtils.getString(result, "P_OUT_CARD_NO");

		return data;

	}

	@Override
	public HrEmp getCardNo(HrEmp data) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_EMP_ID", data.EMP_ID);
		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		Map result01 = spRepo.callFunctionMap("FG_HR1002_CARD_NO", pram_01);
		data.CARD_NO = ParserUtils.getString(result01, "CARD_NO");

		return data;
	}

	@Override
	public Map updateBankAccNoExcel(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_EMP_ID", data.get("P_EMP_ID"));
		param.put("P_SAL_BANK_ACC_NO", data.get("P_SAL_BANK_ACC_NO"));
		param.put("P_SAL_FROM_ACC_NAME", data.get("P_SAL_FROM_ACC_NAME"));
		param.put("P_UPDATE_PAYROLL", data.get("P_UPDATE_PAYROLL"));

		Map result = spRepo.callProcedure("PS_HR1002_UPDATE_BANK_ACC_NO_EXCEL", param);
		return result;
	}
}
