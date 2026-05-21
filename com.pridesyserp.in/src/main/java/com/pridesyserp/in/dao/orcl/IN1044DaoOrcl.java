/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1044Dao;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan 
 * on 17-Mar-2025
 */

@Repository
@RequiredArgsConstructor
public class IN1044DaoOrcl implements IN1044Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public Map saveInTask(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_BILL_NO", data.get("BILL_NO"));
		param.put("P_TASK", data.get("TASK"));
		param.put("P_REMARKS", data.get("REMARKS"));
		param.put("P_BU_NO", data.get("BU_NO"));
		param.put("P_COMPANY_NO", data.get("COMPANY_NO"));
		param.put("P_APPSET_NO", data.get("APPSET_NO"));
		param.put("P_BILL_ON", data.get("BILL_ON"));

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1044_TASK_SAVE", param);
		return result;
	}

}
