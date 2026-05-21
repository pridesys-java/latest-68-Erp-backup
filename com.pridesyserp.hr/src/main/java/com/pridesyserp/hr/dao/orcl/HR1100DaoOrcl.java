/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1100Dao;
import com.pridesyserp.hr.jpa.entity.HrOtemp;
import com.pridesyserp.hr.jpa.entity.HrOtreq;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1100 Over Time requisition
 */
@Repository
public class HR1100DaoOrcl implements HR1100Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;
	@Autowired
	HrSchedulepolRepo masterRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	public HR1100DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public HrOtreq processOtEmp(HrOtreq hrotReq) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_REQDTL_NO", hrotReq.REQDTL_NO);
		pram_01.put("P_BU_NO", hrotReq.BU_NO);

		pram_01.put("P_SHIFT_NO", hrotReq.SHIFT_NO);
		pram_01.put("P_LINE_NO", hrotReq.LINE_NO);
		pram_01.put("P_ZONE_NO", hrotReq.ZONE_NO);
		pram_01.put("P_ATTN_DATE", hrotReq.ATTN_DATE);
		pram_01.put("P_JOBTITLE_GROUP_NO", hrotReq.JOBTITLE_GROUP_NO);

		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		// List rList = spRepo.callFunctionForList("FG_HR_COMM_EMP", pram_01);
		// Long empType01 = ParserUtils.getLong((Map) rList.get(0), "EMP_TYPE");
		Map result01 = spRepo.callFunctionMap("FG_HR1100_OTEMP_LIST", pram_01);

		hrotReq.OTEMP_NO = ParserUtils.getLong(result01, "S_HR_OTEMP_NO");
		hrotReq.EMP_NO = ParserUtils.getLong(result01, "EMP_NO");
		hrotReq.REQDTL_NO = ParserUtils.getLong(result01, "REQDTL_NO");

		return hrotReq;

	}

	// 02
	@Override
	public HrOtemp saveAddAllEmployee(HrOtemp hrOtemp) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_BU_NO", hrOtemp.BU_NO);
		pram_01.put("P_SHIFT_NO", hrOtemp.SHIFT_NO);
		pram_01.put("P_LINE_NO", hrOtemp.LINE_NO);
		pram_01.put("P_ZONE_NO", hrOtemp.ZONE_NO);
		pram_01.put("P_ATTN_DATE", hrOtemp.ATTN_DATE);
		pram_01.put("P_JOBTITLE_GROUP_NO", hrOtemp.JOBTITLE_GROUP_NO);

		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		Map result01 = spRepo.callFunctionMap("FG_HR1100_OTEMP_LIST", pram_01);
		hrOtemp.OTEMP_NO = ParserUtils.getLong(result01, "OTEMP_NO");
		hrOtemp.EMP_NO = ParserUtils.getLong(result01, "EMP_NO");
		hrOtemp.REQDTL_NO = ParserUtils.getLong(result01, "REQDTL_NO");

		modelService.bindAccessInfoWithNoWhenInsert(hrOtemp);
		hrOtemp = modelService.save(masterRepo, hrOtemp);

		return hrOtemp;

	}

	// 01
	@Override
	public HrOtemp saveAddAllEmp(HrOtemp hrOtemp) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_REQDTL_NO", hrOtemp.REQDTL_NO);
		pram_01.put("P_SHIFT_NO", hrOtemp.SHIFT_NO);
		pram_01.put("P_LINE_NO", hrOtemp.LINE_NO);
		pram_01.put("P_JOBTITLE_GROUP_NO", hrOtemp.JOBTITLE_GROUP_NO);
		pram_01.put("P_REQ_DATE", hrOtemp.REQ_DATE);
		pram_01.put("P_REQ_FROM", hrOtemp.REQ_FROM);
		pram_01.put("P_ZONE_NO", hrOtemp.ZONE_NO);
		// pram_01.put("P_TTL_EMP", hrOtemp.TTL_EMP);
		pram_01.put("P_OUT_REF", null);
		pram_01.put("P_OUT_STATUS", null);
		pram_01.put("P_OUT_MSG", null);

		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		Map result01 = spRepo.callProcedure(null, "PS_HR_1100_ADD_ALL_EMP_BTN", pram_01);

		hrOtemp.P_OUT_STATUS = ParserUtils.getLong(result01, "P_OUT_STATUS");
		hrOtemp.P_OUT_REF = ParserUtils.getString(result01, "P_OUT_REF");
		hrOtemp.P_OUT_MSG = ParserUtils.getString(result01, "P_OUT_MSG");

		return hrOtemp;

	}

	@Override
	public Long getNextStatusNo(HrOtreq master) {
		Long nextStatusNo = 0L;
		Map<String, Object> param = new HashMap<>();
		param.put("P_BU_NO", master.BU_NO);

		Number id = spRepo.callFunctionNumber("FG_HR1100_NEXT_STATUS_NO", param);
		if (id != null) {
			nextStatusNo = id.longValue();
		}
		return nextStatusNo;
	}

	@Override
	public String getOtReqId(HrOtreq master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_REQ_NO", master.REQ_NO);
		param.put("P_REQ_DATE", master.REQ_DATE);

		String id = spRepo.callFunctionString("FG_HR1100_GEN_OTREQ_ID", param);
		return id;
	}
}
