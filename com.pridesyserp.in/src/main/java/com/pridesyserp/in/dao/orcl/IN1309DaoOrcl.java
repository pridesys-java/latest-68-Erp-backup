/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1309Dao;
import com.pridesyserp.in.jpa.entity.InTrnQc;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 27 August 2025
 */

@Repository
public class IN1309DaoOrcl implements IN1309Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public String getReceiveBeforeQcId(InTrnQc master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", master.TRN_DATE);

		String result = spRepo.callFunctionString(null, "FG_IN1309_TRN_ID", param);
		return result;

	}

}
