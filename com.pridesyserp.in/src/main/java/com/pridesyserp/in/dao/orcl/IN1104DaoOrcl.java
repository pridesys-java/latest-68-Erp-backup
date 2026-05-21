/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1104Dao;
import com.pridesyserp.in.dao.IN1107Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLoanreq;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class IN1104DaoOrcl implements IN1104Dao {

	private final SpRepo spRepo;

	@Override
	public Map<String, Object> in1104TrnPreInsert(InTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_TRN_ID", master.TRN_ID);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_BU_NAME", master.BU_NAME);

		Map<String, Object> result = spRepo.callProcedure("PG_IN1104_TRN_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map<String, Object> in1104TrnPreUpdate(InTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_BU_NAME", master.BU_NAME);

		Map<String, Object> result = spRepo.callProcedure("PG_IN1104_TRN_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map<String, Object> in1104TrndtlPreInsert(InTrn master, InTrndtl dtlTrn) {
		Map<String, Object> param = new HashMap();
		param.put("P_ACT_UNIT_PRICE", dtlTrn.ACT_UNIT_PRICE);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);

		Map<String, Object> result = spRepo.callProcedure("PG_IN1104_TRNDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map<String, Object> in1104TrndtlPreUpdate(InTrn master, InTrndtl dtlTrn) {
		Map<String, Object> param = new HashMap();
		param.put("P_ACT_UNIT_PRICE", dtlTrn.ACT_UNIT_PRICE);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_RCV_QTY", dtlTrn.RCV_QTY);

		Map<String, Object> result = spRepo.callProcedure("PG_IN1104_TRNDTL_PRE_UPDATE", param);
		return result;
	}

	@Override
	public void in1104TrndtlPreDelete(InTrn master, InTrndtl dtlTrn) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_RCV_QTY", dtlTrn.RCV_QTY);

		spRepo.callProcedure("PG_IN1104_TRNDTL_PRE_DELETE", param);
	}

	@Override
	public void in1104ItemsrlPreInsert(InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_ROLE", srlDtl.ROLE);
		param.put("P_BATCH_NO", srlDtl.BATCH_NO);
		param.put("P_BATCH_QTY", srlDtl.BATCH_QTY);

		spRepo.callProcedure("PG_IN1104_ITEMSRL_PRE_INSERT", param);
	}

	@Override
	public void in1104ItemsrlPreUpdate(InTrn master, InTrndtl trnDtl, InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", srlDtl.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_RCV_QTY", trnDtl.RCV_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_BATCH_QTY", srlDtl.BATCH_QTY);

		spRepo.callProcedure("PG_IN1104_ITEMSRL_PRE_UPDATE", param);
	}

	@Override
	public void in1104ItemsrlPreDelete(InTrn master, InTrndtl trnDtl, InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", srlDtl.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_RCV_QTY", trnDtl.RCV_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_ROLE", srlDtl.ROLE);
		param.put("P_BATCH_NO", srlDtl.BATCH_NO);
		param.put("P_SHADE", srlDtl.SHADE);
		param.put("P_BATCH_QTY", srlDtl.BATCH_QTY);
		param.put("P_WIDTH", srlDtl.WIDTH);
		param.put("P_PATTERN", srlDtl.PATTERN);
		param.put("P_SHRINKAGE", srlDtl.SHRINKAGE);
		param.put("P_FALL_POINT", srlDtl.FALL_POINT);

		spRepo.callProcedure("PG_IN1104_ITEMSRL_PRE_DELETE", param);
	}

}