/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1046Dao;
import com.pridesyserp.hr.dao.HR1331Dao;
import com.pridesyserp.hr.dto.HR1013Dto;
import com.pridesyserp.hr.jpa.entity.HrFstran;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * HR_1013 Leave Application
 */
@Repository
public class HR1331DaoOrcl implements HR1331Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	public HR1331DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Autowired
	SpRepo spRepo;

	@Override
	public void postInsertFstran1331(HrFstran fsTran) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_FS_FOR", fsTran.FS_FOR);
		spRepo.callProcedure(null, "PG_HR1331_FSTRAN_POST_INSERT", param);
	}
}
