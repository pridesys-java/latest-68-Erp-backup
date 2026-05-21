/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1014Dao;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1013 Leave Application
 */
@Repository
public class HR1014DaoOrcl implements HR1014Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	public HR1014DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Autowired
	SpRepo spRepo;

	@Autowired
	AuthService auth;

	@Override
	public Map<String, Object> updateLeaveStatus(List<HrLeavetran> listData) {

		Map<String, Object> returnData = new HashMap<>();

		for (HrLeavetran hrLeaveTran : listData) {

			Map<String, Object> param = new HashMap();
			param.put("P_EMP_NO", hrLeaveTran.EMP_NO);
			param.put("P_LEAVETRAN_NO", hrLeaveTran.LEAVETRAN_NO);
			param.put("P_STATUS_NO", hrLeaveTran.STATUS_NO);
			param.put("P_REMARKS", hrLeaveTran.REMARKS);
			// param.put("P_BU_NO", hrLeaveTran.BU_NO);
			param.put("P_SUBMENU_ID", "HR_1014");
			param.put("P_APP_PROCESSTYPE_NO", "5032000004");
			// param.put("P_APPLY_BY", hrLeaveTran.EMP_NO);
			param.put("P_COMPANY_NO", auth.getCompanyNo());
			param.put("P_USER_NO", auth.getUserNo());

			try {
				Map<String, Object> result = spRepo.callProcedure(null, "PS_HR1014_LEAVE_STATUS_UPDATE", param);
				hrLeaveTran.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
				hrLeaveTran.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

				returnData.put("Success Data: ", hrLeaveTran);
			} catch (Exception e) {
				returnData.put("Fail:", e.getMessage());
			}
		}

		return returnData;

	}
}
