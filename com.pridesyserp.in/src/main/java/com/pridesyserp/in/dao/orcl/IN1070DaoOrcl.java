/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1070Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class IN1070DaoOrcl implements IN1070Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1070DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map procDataDelete(InTrndtl dtlTrn) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", dtlTrn.TRN_NO);
		param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param01.put("P_CURR_BU", dtlTrn.CURR_BU);
		param01.put("P_QTY", dtlTrn.QTY);
		param01.put("P_TRN_DATE", dtlTrn.TRN_DATE);
		param01.put("P_FLAG", dtlTrn.FLAG);// 1
		param01.put("P_IR_FLAG", "R");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1070_DATA_DELETE", param01);

		return result;

	}

	@Override
	public Map procDataDelete(InTrndtl dtlTrn, InTrn trn) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_TRN_NO", dtlTrn.TRN_NO);
		param01.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param01.put("P_CURR_BU", trn.CURR_BU);
		param01.put("P_QTY", dtlTrn.RCV_QTY);
		param01.put("P_TRN_DATE", trn.TRN_DATE);
		param01.put("P_FLAG", 1);// 1
		param01.put("P_IR_FLAG", "R");

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PS_IN1070_DATA_DELETE", param01);

		return result;

	}

	@Override
	public void inCommTrndtlPreUpdate(InTrndtl dtlTrn, InTrn master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", dtlTrn.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_QTY", dtlTrn.RCV_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 1);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_TRNDTL_PRE_UPDATE", param);
	}

	@Override
	public void inCommTrndtlPreDelete(InTrndtl dtlTrn, InTrn master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", dtlTrn.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
		param.put("P_QTY", dtlTrn.RCV_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_TRNDTL_PRE_DELETE", param);
	}

	@Override
	public void itemsrlPreUpdate(InTrn master, InTrndtl trndtl, InItemsrl itemsrlDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", trndtl.ITEM_NO);
		
		param.put("P_BATCH_NO", itemsrlDtl.BATCH_NO);
		param.put("P_ITEMBATCH_NO", itemsrlDtl.ITEMBATCH_NO);
		param.put("P_SOURCE_NO", trndtl.SOURCE_NO);
		
		param.put("P_QTY", itemsrlDtl.BATCH_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 1);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_ITEMSRL_PRE_UPDATE", param);
	}

	@Override
	public void itemsrlPreDelete(InTrn master, InTrndtl trndtl, InItemsrl itemsrlDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", trndtl.ITEM_NO);
		
		param.put("P_BATCH_NO", itemsrlDtl.BATCH_NO);
		param.put("P_ITEMBATCH_NO", itemsrlDtl.ITEMBATCH_NO);
		param.put("P_SOURCE_NO", trndtl.SOURCE_NO);
		
		param.put("P_QTY", itemsrlDtl.BATCH_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_ITEMSRL_PRE_DELETE", param);
	}

	@Override
	public void locationPreUpdate(InTrn master, InTrndtl trndtl, InLocation locDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", trndtl.ITEM_NO);
		
		param.put("P_LOCATION_NO", locDtl.LOCATION_NO);
		param.put("P_SOURCE_NO", trndtl.SOURCE_NO);
		
		param.put("P_QTY", locDtl.LOC_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 1);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_LOCATION_PRE_UPDATE", param);
	}

	@Override
	public void locationPreDelete(InTrn master, InTrndtl trndtl, InLocation locDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", trndtl.ITEM_NO);
		
		param.put("P_LOCATION_NO", locDtl.LOCATION_NO);
		param.put("P_SOURCE_NO", trndtl.SOURCE_NO);
		
		param.put("P_QTY", locDtl.LOC_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0);
		param.put("P_IR_FLAG", "R");

		spRepo.callProcedure("PG_IN_COMM_LOCATION_PRE_DELETE", param);
	}

}