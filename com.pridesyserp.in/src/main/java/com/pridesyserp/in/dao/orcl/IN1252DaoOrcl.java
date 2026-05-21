/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1252Dao;
import com.pridesyserp.in.jpa.entity.InGatepassRcv;
import com.pridesyserp.in.jpa.entity.InGatepassRcvdtl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 7th August 2025
 */

@Repository
public class IN1252DaoOrcl implements IN1252Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public String getInGatepassRcvId() {
		Map<String, Object> param = new HashMap();
		Map result = spRepo.callProcedure(null, "PG_IN1252_GENERATE_GATEPASSID", param);
		String id = result.get("P_OUT_GATEPASS_RCV_ID").toString();
		return id;
	}

	@Override
	public Map inGatepassRcvPreUpdate(InGatepassRcv gatepassRcv) {
		Map<String, Object> param = new HashMap();
		param.put("P_GENGATEPASS_NO", gatepassRcv.GENGATEPASS_NO);
		Map result = spRepo.callProcedure(null, "PG_IN1252_GATEPASSRCV_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map inGatepassRcvDtlPreInsert(InGatepassRcv master, InGatepassRcvdtl dtl) {

		Map<String, Object> param = new HashMap();
		param.put("P_GENGATEPASSDTL_NO", dtl.GENGATEPASSDTL_NO);
		param.put("P_GATEPASS_RCVDTL_NO", dtl.GATEPASS_RCVDTL_NO);
		param.put("P_QUANTITY", dtl.QUANTITY);

		Map result = spRepo.callProcedure(null, "PG_IN1252_GATEPASSRCVDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map inGatepassRcvDtlPreUpdate(InGatepassRcv master, InGatepassRcvdtl dtl) {

		Map<String, Object> param = new HashMap();
		param.put("P_GENGATEPASS_NO", master.GENGATEPASS_NO);
		param.put("P_GENGATEPASSDTL_NO", dtl.GENGATEPASSDTL_NO);
		param.put("P_GATEPASS_RCVDTL_NO", dtl.GATEPASS_RCVDTL_NO);
		param.put("P_QUANTITY", dtl.QUANTITY);

		Map result = spRepo.callProcedure(null, "PG_IN1252_GATEPASSRCVDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map inGatepassRcvDtlPreDelete(InGatepassRcv master, InGatepassRcvdtl dtl) {

		Map<String, Object> param = new HashMap();
		param.put("P_GENGATEPASS_NO", master.GENGATEPASS_NO);
		param.put("P_GENGATEPASSDTL_NO", dtl.GENGATEPASSDTL_NO);
		param.put("P_GATEPASS_RCVDTL_NO", dtl.GATEPASS_RCVDTL_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1252_GATEPASSRCVDTL_PRE_DELETE", param);
		return result;
	}

}
