/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1038Dao;
import com.pridesyserp.sl.jpa.entity.SlIndContract;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class SL1038DaoOrcl implements SL1038Dao {

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Override
	public void documentIdCheck(SlIndContract master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_DOCUMENT_ID", master.DOCUMENT_ID);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_SL1038_DOCUMENT_ID_CHECK", param);

	}
}