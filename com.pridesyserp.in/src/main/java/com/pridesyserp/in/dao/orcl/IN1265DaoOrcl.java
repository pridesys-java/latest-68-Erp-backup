package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
//import com.pridesyserp.in.dao.IN1065Dao;
import com.pridesyserp.in.dao.IN1265Dao;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrnIsu;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 17th Feb 2025
 */

@Repository
@RequiredArgsConstructor
public class IN1265DaoOrcl implements IN1265Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public Map issueDtlPostInsert(InTrnIsu master, InTrndtl dtl) {
		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_TRND_NO", dtl.TRND_NO);
		param01.put("P_ITEM_NO", dtl.ITEM_NO);
		param01.put("P_ISU_QTY", dtl.ISU_QTY);
		param01.put("P_BATCH_ISSUE_TYPE", dtl.BATCH_ISSUE_TYPE);
		param01.put("P_SRL_FLAG", dtl.SRL_FLAG);

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1265_TRNDTL_ISU_POSTINSERT", param01);

		return result;
	}

	@Override
	public Map rcvDtlPostInsert(InTrnIsu master, InTrndtl dtl) {
		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRND_NO", dtl.TRND_NO);
		param01.put("P_ITEM_NO", dtl.ITEM_NO);
		param01.put("P_BATCH_NO", master.PROD_BATCH_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_RCV_QTY", dtl.RCV_QTY);

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN1265_TRNDTL_RCV_POSTINSERT", param01);

		return result;
	}
	
	@Override
	public String generateIn1265TrnId(InTrnIsu master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_TRN_ID", null);

		String result = spRepo.callFunctionString(null, "FG_IN_COMM_TRNID_GENERATE", param01);

		return result;
	}

}
