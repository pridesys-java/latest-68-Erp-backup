/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1007Dao;
import com.pridesyserp.in.dao.IN1264Dao;
import com.pridesyserp.in.jpa.entity.InReq;

import lombok.RequiredArgsConstructor;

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
@RequiredArgsConstructor
public class IN1264DaoOrcl implements IN1264Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public Map<String, Object> inSuppoffStatusUpd(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_SUPPOFFER_NO", data.get("SUPPOFFER_NO"));
		param.put("P_STATUS_NO", data.get("STATUS_NO"));
		param.put("P_REMARKS", data.get("REMARKS"));
		param.put("P_BU_NO", data.get("BU_NO"));
		param.put("P_APP_PROCESSTYPE_NO", data.get("APP_PROCESSTYPE_NO"));
		param.put("P_APPSET_NO", data.get("APPSET_NO"));
		param.put("P_COMPANY_NO", data.get("COMPANY_NO"));
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());
		param.put("G_SESSION_NO", data.get("SESSION_NO"));

		Map result = spRepo.callProcedure(null, "PS_IN1264_SUPPOFF_STATUS_UPD", param);
		return result;
	}

}
