/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1027Dao;
import com.pridesyserp.hr.dto.Hr1027MassDto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1027 Direct Apply and Approval
 */
@Repository
public class HR1027DaoOrcl implements HR1027Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public HR1027DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map periodBalance(Long leaveNo, Long empNo, Date PeriodDate, Date startPeriodDate, Date endPeriodDate, Long gCompanyNo) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_LEAVE_NO", leaveNo);
		pram_01.put("P_EMP_NO", empNo);
		pram_01.put("P_PERIOD_DATE", PeriodDate);
		pram_01.put("P_START_PERIOD_DATE", startPeriodDate);
		pram_01.put("P_END_PERIOD_DATE", endPeriodDate);
		pram_01.put("P_COMPANY_NO", gCompanyNo);
		pram_01.put("P_OBAL_DAY", null);

		pram_01.put("P_ENJOYED_DAY", null);
		pram_01.put("P_ENCASHED_DAY", null);
		pram_01.put("P_CBAL_DAY", null);
		// pram_01.put("P_BU_NO", data.BU_NO);

		Map result = spRepo.callProcedure(null, "PS_HR1027_PERIOD_BALANCE", pram_01);
		return result;
	}

	@Override
	@Transactional
	public HrLeavetran processPeriodBalance(HrLeavetran data) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_LEAVE_NO", data.LEAVE_NO);
		pram_01.put("P_EMP_NO", data.EMP_NO);
		pram_01.put("P_PERIOD_DATE", data.PERIOD_DATE);
		pram_01.put("P_START_PERIOD_DATE", data.START_PERIOD_DATE);
		pram_01.put("P_END_PERIOD_DATE", data.END_PERIOD_DATE);
		pram_01.put("P_OBAL_DAY", null);

		pram_01.put("P_ENJOYED_DAY", null);
		pram_01.put("P_ENCASHED_DAY", null);
		pram_01.put("P_CBAL_DAY", null);
		// pram_01.put("P_BU_NO", data.BU_NO);

		pram_01.put("EMP_NAME_ID", data.EMP_NAME_ID);
		pram_01.put("JOBTITLE", data.JOBTITLE);

		Map result = spRepo.callProcedure(null, "PS_HR1027_PERIOD_BALANCE", pram_01);

		data.OBAL_DAY = ParserUtils.getLong(result, "P_OBAL_DAY");
		data.ENJOYED_DAY = ParserUtils.getLong(result, "P_ENJOYED_DAY");
		data.CBAL_DAY = ParserUtils.getLong(result, "P_CBAL_DAY");
		data.ENCASHED_DAY = ParserUtils.getLong(result, "P_ENCASHED_DAY");

		return data;

	}

	@Override
	@Transactional
	public void processbuttonOk(HrLeavetran data) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_HOLIDAY_CHECK", null);
		pram_01.put("P_ATTN_SCH_POL", null);
		pram_01.put("P_EMP_NO", data.EMP_NO);
		pram_01.put("P_LEAVE_NO", data.LEAVE_NO);
		pram_01.put("P_JOBTITLE_NO", data.JOBTITLE_NO);
		pram_01.put("P_APP_TO", data.APP_TO);
		pram_01.put("P_LEAVE_HOUR", data.LEAVE_HOUR);
		pram_01.put("P_PERIOD_NO", data.PERIOD_NO);
		pram_01.put("P_FIRSTDAY_HOUR", data.FIRSTDAY_HOUR);
		pram_01.put("P_LEAVE_REASON", data.LEAVE_REASON);
		pram_01.put("P_DATE_MASS", data.DATE_MASS);
		pram_01.put("P_START_DATE", data.START_DATE);
		pram_01.put("P_END_DATE", data.END_DATE);
		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PS_HR1027_OK_BTN", pram_01);

//            data.OBAL_DAY = ParserUtils.getLong(result, "P_OBAL_DAY");
//            data.ENJOYED_DAY = ParserUtils.getLong(result, "P_ENJOYED_DAY");
//            data.CBAL_DAY = ParserUtils.getLong(result, "P_CBAL_DAY");
//            data.ENCASHED_DAY = ParserUtils.getLong(result, "P_ENCASHED_DAY");
	}

	@Override
	public Map saveMassEmpLeave(Hr1027MassDto dto) {
		Map<String, Object> param = new HashMap();
		String jsonData = convertListToJson(dto.EMP_ID_LIST);
		
		param.put("P_JSON_DATA", jsonData);
		param.put("P_LEAVE_NO", dto.LEAVE_NO);
		param.put("P_PERIOD_START_DATE", dto.START_DATE);
		param.put("P_PERIOD_END_DATE", dto.END_DATE);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_HR_1027_MASS_ERTRY", param);

		return result;
	}

	private String convertListToJson(List<Hr1027MassDto.Hr1027Emp> empList) {
        StringBuilder json = new StringBuilder("[");
        for (Hr1027MassDto.Hr1027Emp emp : empList) {
            json.append("{\"EMP_ID\":\"").append(emp.EMP_ID).append("\"},");
        }
        if (empList.size() > 0) {
            json.deleteCharAt(json.length() - 1); // Remove last comma
        }
        json.append("]");
        return json.toString();
    }
}
