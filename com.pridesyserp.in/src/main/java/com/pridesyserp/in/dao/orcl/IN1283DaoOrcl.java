package com.pridesyserp.in.dao.orcl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1283Dao;
import com.pridesyserp.in.dto.IN1283SplitDto;

@Repository
public class IN1283DaoOrcl implements IN1283Dao {

	@Autowired
	SpRepo spRepo;

	@Autowired
	AuthService auth;

	@Override
	public Map saveSplit(Map<String, Object> data) {

		Map<String, Object> param = new HashMap<>();

		param.put("P_REF_COMPANY_NO", auth.getCompanyNo());
		param.put("P_COMPANY_NO", data.get("P_COMPANY_NO"));
		param.put("P_BU_NO", data.get("P_BU_NO"));
		param.put("P_REF_SUPPOFFER_NO", data.get("P_REF_SUPPOFFER_NO"));
		param.put("P_REF_SUPPOFFERDTL_NO", data.get("V_REF_REF_SUPPOFFERDTL_NO"));
		param.put("P_ITEM_NO", data.get("V_ITEM_NO"));
		param.put("P_OFFER_QTY", data.get("V_OFFER_QTY"));
		param.put("P_EMP_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "P_SUPPOFFER_SPLIT", param);
		return result;

	}

}
