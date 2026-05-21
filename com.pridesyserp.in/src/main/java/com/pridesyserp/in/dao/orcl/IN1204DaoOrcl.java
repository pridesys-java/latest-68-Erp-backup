/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1204Dao;
import com.pridesyserp.in.jpa.entity.InCs;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class IN1204DaoOrcl implements IN1204Dao {

	private final SpRepo spRepo;
	private final AuthService auth;
	private final JdbcTemplate jdbcTemplate;

	@Override
	public List<Map<String, Object>> getIn1204CsdtlList(Map<String, Object> param) {
		List result = spRepo.callFunctionForList("FG_IN1204_CSDTL", param);
		return result;
	}

	@Override
	public String getCsId(InCs cs) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TABLE", "IN_CS");
		param.put("P_DATE", cs.CS_DATE);
		param.put("P_COLUMNN", "CS_ID");
		param.put("P_PARENT_NO", null);
		param.put("P_PARENT_COLUMN", null);
		param.put("P_STATIC_PREFIX", null);
		
		String result = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", param);
		return result;
	}

}