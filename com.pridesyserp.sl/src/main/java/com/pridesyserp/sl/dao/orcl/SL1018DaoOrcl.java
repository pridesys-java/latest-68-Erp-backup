/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1018Dao;
import com.pridesyserp.sl.jpa.entity.SlDoc;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
@RequiredArgsConstructor
public class SL1018DaoOrcl implements SL1018Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public void postDbCommit(SlDoc master) {
		Map<String, Object> param = new HashMap();
		param.put("P_DOC_NO", master.DOC_NO);
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_SL_CONTRACT_NO", master.SL_CONTRACT_NO);
		param.put("P_DOC_DATE", master.DOC_DATE);
		param.put("P_DOC_REF_ID", master.DOC_REF_ID);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure("PG_IN1018_POSTDBCOMMIT", param);
		System.out.println("calling PG_IN1018_POSTDBCOMMIT success!"); 
	}

}
