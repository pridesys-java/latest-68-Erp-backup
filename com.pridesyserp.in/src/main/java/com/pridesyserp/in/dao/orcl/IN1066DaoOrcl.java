/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1066Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;

import java.sql.Date;
import java.time.LocalDate;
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
public class IN1066DaoOrcl implements IN1066Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1066DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public void in1066TrndPostInsert(InTrndtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", dtl.TRN_DATE);
		param.put("P_TRN_NO", dtl.TRN_NO);
		param.put("P_CURR_BU", dtl.CURR_BU);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_PRM_FROM_COMPANY_NO", dtl.PRM_FROM_COMPANY_NO);
		param.put("P_TRN_BU", dtl.TRN_BU);
		param.put("P_REF_COMPANY_NO", dtl.REF_COMPANY_NO);
		param.put("P_ITEM_NAME", dtl.ITEM_NAME);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_SOURCE_NO", dtl.SOURCE_NO);
		param.put("P_SRL_FLAG", dtl.SRL_FLAG);
		param.put("P_COMPANY_NO", dtl.COMPANY_NO);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_BATCH_ISSUE_TYPE", dtl.BATCH_ISSUE_TYPE);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PS_IN1066_TRND_POST_INSERT", param);
	}

	@Override
	public void in1066TrndPostUpdate(InTrndtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", dtl.TRN_NO);
		param.put("P_CURR_BU", dtl.CURR_BU);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_EXP_DATE", dtl.EXP_DATE);
		param.put("P_TRN_BU", dtl.TRN_BU);
		param.put("P_UOM_NO", dtl.UOM_NO);
		param.put("P_SS_MODIFIED_ON", Date.valueOf(LocalDate.now()));
		param.put("P_SS_MODIFIER", auth.getUserNo());
		param.put("P_SS_OG_NO", auth.getCompanyNo());
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_SOURCE_NO", dtl.SOURCE_NO);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PS_IN1066_TRND_POST_UPDATE", param);
	}

	@Override
	public void in1066TrndPreDelete(InTrndtl dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", dtl.TRN_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_CURR_BU", dtl.CURR_BU);
		param.put("P_QTY", dtl.QTY);
		param.put("P_TRN_DATE", dtl.TRN_DATE);
		param.put("P_FLAG", dtl.FLAG);
		param.put("P_IR_FLAG", dtl.IR_FLAG);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN_COMM_TRND_PRC_DATA_DELETE", param);
	}

	@Override
	public void in1066ItemsrlPostInsert(InTrn master, InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_REF_COMPANY_NO", srlDtl.COMPANY_NO);
		param.put("P_TO_LOCATION_NO", srlDtl.TO_LOCATION_NO);
		param.put("P_LOCATION_NO", srlDtl.LOCATION_NO);
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_BU", master.TRN_BU);
		param.put("P_ITEM_NO", srlDtl.ITEM_NO);
		param.put("P_BATCH_QTY", srlDtl.BATCH_QTY);
		param.put("P_ITEMBATCH_NO", srlDtl.ITEMBATCH_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN1066_ITEMSRL_POST_INSERT", param);
	}

	@Override
	public void in1066ItemsrlPreUpdate(InTrn master, InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_TRN_BU", master.TRN_BU);
		param.put("P_ITEM_NO", srlDtl.ITEM_NO);
		param.put("P_ITEMBATCH_NO", srlDtl.ITEMBATCH_NO);
		param.put("P_BATCH_QTY", srlDtl.BATCH_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN1066_ITEMSRL_PRE_UPDATE", param);
	}

	@Override
	public void in1066ItemsrlPostUpdate(InTrn master, InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_BATCH_NO", srlDtl.BATCH_NO);
		param.put("P_ITEMBATCH_NO", srlDtl.ITEMBATCH_NO);
		param.put("P_SS_MODIFIER", auth.getUserNo());
		param.put("P_SS_MODIFIED_ON", Date.valueOf(LocalDate.now()));
		param.put("P_BATCH_QTY", srlDtl.BATCH_QTY);
		param.put("P_TRND_NO", srlDtl.TRND_NO);
		param.put("P_ITEM_NO", srlDtl.ITEM_NO);
		param.put("P_TRN_BU", srlDtl.TRN_BU);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN1066_ITEMSRL_POST_UPDATE", param);
	}

	@Override
	public void in1066ItemsrlPostDelete(InItemsrl srlDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRND_NO", srlDtl.TRND_NO);
		param.put("P_ITEM_NO", srlDtl.ITEM_NO);
		param.put("P_TRN_BU", srlDtl.TRN_BU);
		param.put("P_ITEMBATCH_NO", srlDtl.ITEMBATCH_NO);
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN1066_ITEMSRL_POST_DELETE", param);
	}

	@Override
	public void in1066LocPostInsert(InTrn master, InLocation locDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_REF_COMPANY_NO", locDtl.COMPANY_NO);
		param.put("P_TRN_BU", master.TRN_BU);
		param.put("P_ITEM_NO", locDtl.ITEM_NO);
		param.put("P_TO_LOCATION_NO", locDtl.TO_LOCATION_NO);
		param.put("P_TO_LOCATION_NAME", locDtl.TO_LOCATION_NAME);
		param.put("P_LOC_QTY", locDtl.LOC_QTY);
		param.put("P_LOCLATIONDTL_NO", locDtl.LOCLATIONDTL_NO);
		param.put("P_LOCATION_DESC", locDtl.LOCATION_DESC);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN1066_LOC_POST_INSERT", param);
	}

	@Override
	public void in1066LocPostDelete(InTrn master, InLocation locDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", locDtl.ITEM_NO);
		param.put("P_LOC_NO", locDtl.LOC_NO);
		param.put("P_SOURCE_NO", locDtl.SOURCE_NO);
		param.put("P_QTY", locDtl.QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0L);
		param.put("P_IR_FLAG", "R");
		param.put("P_TRND_NO", locDtl.TRND_NO);
		param.put("P_LOCLATIONDTL_NO", locDtl.LOCLATIONDTL_NO);
		param.put("P_TRN_BU", master.TRN_BU);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		spRepo.callProcedure(null, "PG_IN1066_LOC_PRE_DELETE", param);
	}

}
