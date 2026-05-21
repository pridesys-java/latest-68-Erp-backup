/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1110Dao;
import com.pridesyserp.in.jpa.entity.InTrn;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
@RequiredArgsConstructor
public class IN1110DaoOrcl implements IN1110Dao {

	private final SpRepo spRepo;

	@Override
	public String getTrnId(InTrn data) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRNTYPE_NO", data.TRNTYPE_NO);
		param.put("P_TRN_DATE", data.TRN_DATE);
		param.put("P_MANUAL_FLAG", null);
		param.put("P_MC_ID", 0);
		param.put("P_ALIAS", "");

		String result = spRepo.callFunctionString("K_INVENTORY", "F_GEN_TRN_ID", param);
		return result;

	}

}
