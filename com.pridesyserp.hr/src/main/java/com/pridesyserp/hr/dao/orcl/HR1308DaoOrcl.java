package com.pridesyserp.hr.dao.orcl;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1308Dao;

@Repository
public class HR1308DaoOrcl implements HR1308Dao {
	@Autowired
	SpRepo spRepo;
	@Autowired
    AuthService auth;

	@Override
	public String getReqId() {
		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());
		pram_01.put("P_SUBMENU_ID", "HR_1308");
		pram_01.put("P_TAB_NAME", "HR_INCREMENT_REQ");
		pram_01.put("P_COL_NAME", "INCREMENT_REQ_ID");
		pram_01.put("P_PK_NO", null);
		pram_01.put("P_PREFIX_CHAR", null);
		pram_01.put("P_KEY_VAL", null);
		pram_01.put("P_SYSDATE", null);
		String id = spRepo.callFunctionString("F_COM_PKID", pram_01);
		return id;
	}

}
