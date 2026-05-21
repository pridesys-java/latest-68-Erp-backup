package com.pridesyserp.fs.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.fs.dao.Fs1006Dao;
import com.pridesyserp.fs.jpa.entity.InTrn;
import com.pridesyserp.fs.jpa.entity.InTrndtl;

import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
@RequiredArgsConstructor
public class Fs1006DaoOrcl implements Fs1006Dao {

	private final SpRepo spRepo;

	@Override
	public String getTrnId(InTrn master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_TRN_ID", master.TRN_ID);

		String id = spRepo.callFunctionString("FG_IN1011_TRN_ID_GEN", param);
		return id;
	}

	@Override
	public void fs1006TrndtlPreUpdate(InTrn master, InTrndtl dtl, Map<String, Object> dtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ACT_UNIT_PRICE", dtl.ACT_UNIT_PRICE);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_RCV_QTY", dtl.RCV_QTY);
		param.put("P_ITEM_NAME", dtlData.get("ITEM_NAME"));

		spRepo.callProcedure("PG_FS1006_TRNDTL_PRE_UPDATE", param);
	}

	@Override
	public void fs1006TrndtlPreDelete(InTrn master, InTrndtl dtl, Map<String, Object> dtlData) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_RCV_QTY", dtl.RCV_QTY);
		param.put("P_ITEM_NAME", dtlData.get("ITEM_NAME"));

		spRepo.callProcedure("PG_FS1006_TRNDTL_PRE_DELETE", param);
	}

	@Override
	public void fs1006TrndtlPostInsert(InTrn master,InTrndtl dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_REF_TRND_NO", dtl.REF_TRND_NO);

		spRepo.callProcedure("PG_FS1006_TRNDTL_POST_INSERT", param);
	}

}
