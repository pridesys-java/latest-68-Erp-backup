/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1253Dao;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturn;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturndtl;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 10th August 2025
 */

@Repository
public class IN1253DaoOrcl implements IN1253Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public String getInGatepassRcvReturnId() {
		Map<String, Object> param = new HashMap();
		Map result = spRepo.callProcedure(null, "PG_IN1253_GENERATE_GATEPASSID", param);
		String id = result.get("P_OUT_GATEPASS_RCVRETURN_ID").toString();
		return id;
	}

	@Override
	public Map in1253RcvReturnPreInsert(InGatepassRcvreturn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_GATEPASS_RCV_NO", master.GATEPASS_RCV_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1253_RCVRETURN_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map in1253RcvReturnPreUpdate(InGatepassRcvreturn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_GATEPASS_RCV_NO", master.GATEPASS_RCV_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1253_RCVRETURN_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map in1253RcvReturnDtlPreInsert(InGatepassRcvreturn master, InGatepassRcvreturndtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_GATEPASS_RCVDTL_NO", dtl.GATEPASS_RCVDTL_NO);
		param.put("P_GATEPASS_RCVRETURNDTL_NO", dtl.GATEPASS_RCVRETURNDTL_NO);
		param.put("P_QUANTITY", dtl.QUANTITY);

		Map result = spRepo.callProcedure(null, "PG_IN1253_RCVRETURNDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map in1253RcvReturnDtlPreUpdate(InGatepassRcvreturn master, InGatepassRcvreturndtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_GATEPASS_RCV_NO", master.GATEPASS_RCV_NO);
		param.put("P_GATEPASS_RCVDTL_NO", dtl.GATEPASS_RCVDTL_NO);
		param.put("P_GATEPASS_RCVRETURNDTL_NO", dtl.GATEPASS_RCVRETURNDTL_NO);
		param.put("P_QUANTITY", dtl.QUANTITY);

		Map result = spRepo.callProcedure(null, "PG_IN1253_RCVRETURNDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map in1253RcvReturnDtlPreDelete(InGatepassRcvreturn master, InGatepassRcvreturndtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_GATEPASS_RCV_NO", master.GATEPASS_RCV_NO);
		param.put("P_GATEPASS_RCVDTL_NO", dtl.GATEPASS_RCVDTL_NO);
		param.put("P_GATEPASS_RCVRETURNDTL_NO", dtl.GATEPASS_RCVRETURNDTL_NO);

		Map result = spRepo.callProcedure(null, "PG_IN1253_RCVRETURNDTL_PRE_DELETE", param);
		return result;
	}

}
