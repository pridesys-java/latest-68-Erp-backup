/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1160Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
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
public class HR1160DaoOrcl implements HR1160Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public HR1160DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map processGetAttendence(HrAttendance data) {
		Map<String, Object> param = new HashMap();

		param.put("P_JOBTYPE_NO", data.JOBTYPE_NO);
		param.put("P_BU_NO", data.BU_NO);
		param.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
		param.put("P_LINE_NO", data.LINE_NO);
		param.put("P_FLOOR_NO", data.FLOOR_NO);
		param.put("P_SHIFT_NO", data.SHIFT_NO);
		param.put("P_EMP_NO", data.EMP_NO);
		param.put("P_ACTIVE_STAT", data.ACTIVE_STAT);
		param.put("P_ATTN_STATUS", data.ATTN_STATUS);
		param.put("P_APPROVE_STATUS", data.APPROVE_STATUS);
		param.put("P_ST_DATE", data.START_DT);
		param.put("P_END_DATE", data.END_DATE);
		param.put("P_COMPANY_NO", data.COMPANY_NO);
		param.put("P_IN_TIME_FROM", data.IN_TIME_FROM);
		param.put("P_IN_TIME_TO", data.IN_TIME_TO);
		param.put("P_OUTTIME_FORM", data.OUTTIME_FORM);
		param.put("P_OUTTIME_TO", data.OUTTIME_TO);
		param.put("P_OUT_SYSREF", null);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_HR1160_ATTENDANCE", param);
		return result;

	}

}
