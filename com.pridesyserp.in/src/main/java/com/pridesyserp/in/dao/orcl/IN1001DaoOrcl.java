/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1001Dao;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InStoreitem;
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
public class IN1001DaoOrcl implements IN1001Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public IN1001DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map createStoreItem(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_SUBITEM_OF", data.SUBITEM_OF);
		param.put("P_GROUP_FLAG", data.GROUP_FLAG);
		Map result = spRepo.callProcedure(null, "PS_IN1001_CREATE_STOREITEM", param);

		return result;

	}

	@Override
	public Map createAssignAll(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_UOM_NO", data.UOM_NO);
		param.put("P_PACKING_UOM", data.PACKING_UOM);
		param.put("P_SL", data.SL);
		param.put("P_PR", data.PR);
		param.put("P_INV", data.INV);
		param.put("P_PD", data.PD);
		param.put("P_FA", data.FA);
		param.put("P_OO", data.OO);
		param.put("P_GR", data.GR);
		param.put("P_WASTAGE_FLAG", data.WASTAGE_FLAG);
		param.put("P_SL_UOM_NO", data.SL_UOM_NO);
		param.put("P_PR_UOM_NO", data.PR_UOM_NO);
		param.put("P_INV_UOM_NO", data.INV_UOM_NO);
		param.put("P_PD_UOM_NO", data.PD_UOM_NO);

		Map result = spRepo.callProcedure(null, "PS_IN1001_CREATE_ASSIGN_ALL", param);

		return result;

	}

	@Override
	public Map createAssignGroupModule(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_SL", data.SL);
		param.put("P_PR", data.PR);
		param.put("P_INV", data.INV);
		param.put("P_FA", data.FA);
		param.put("P_OO", data.OO);
		param.put("P_PD", data.PD);

		Map result = spRepo.callProcedure(null, "PS_IN1001_ASSIGN_GROUP_MODULE", param);

		return result;

	}

	@Override
	public Map procBuAccApply(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_STOREITEM_NO", data.STOREITEM_NO);
		param.put("P_LOC_NO", data.LOC_NO);
		Map result = spRepo.callProcedure(null, "PS_IN1001_BU_ACC_APPLY", param);

		return result;

	}

	@Override
	public Map procOrderTypeAccApply(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_STOREITEM_NO", data.STOREITEM_NO);
		param.put("P_LOC_NO", data.LOC_NO);
		param.put("P_LOC_NO1", data.LOC_NO1);
		Map result = spRepo.callProcedure(null, "PS_IN1001_ORDERTYPE_ACC_APPLY", param);

		return result;

	}

	@Override
	public Map procAssignGroup(InStoreitem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_ASSIGN_SETUP_FLAG", data.ASSIGN_SETUP_FLAG);
		param.put("P_REORDER_DAYS", data.REORDER_DAYS);
		param.put("P_REORDER_LEVEL", data.REORDER_LEVEL);
		param.put("P_MINIMUM_LEVEL", data.MINIMUM_LEVEL);
		param.put("P_MAXIMUM_LEVEL", data.MAXIMUM_LEVEL);
		param.put("P_INV_METHOD", data.INV_METHOD);
		param.put("P_STORE_NO", data.STORE_NO);
		param.put("P_OB_DATE", data.OB_DATE);
		param.put("P_OB_QTY", data.OB_QTY);
		param.put("P_OB_RATE", data.OB_RATE);
		param.put("P_OB_TOTAL", data.OB_TOTAL);

		Map result = spRepo.callProcedure(null, "PS_IN1001_ASSIGN_GROUP", param);

		return result;

	}

	@Override
	public Map procAddAll(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		Map result = spRepo.callProcedure(null, "PS_IN1001_ADD_ALL", param);

		return result;

	}

	@Override
	public Map procStoreAccApply(InItem data) {

		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", data.ITEM_NO);
		param.put("P_LOC_NO", data.LOC_NO);

		Map result = spRepo.callProcedure(null, "PS_IN1001_STORE_ACC_APPLY", param);

		return result;

	}

	@Override
	public String getItemId(InItem item) {

		Map<String, Object> param = new HashMap<>();

		param.put("P_PARENT_ID", item.PARENT_ITEM_ID);
		param.put("P_SUBITEM_OF", item.SUBITEM_OF);

		param.put("P_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure("PG_IN1001_CODEGEN_ITEM_ID", param);

		if (result.get("P_OUT_ITEM_ID") != null) {
			return result.get("P_OUT_ITEM_ID").toString();
		}

		return null;
	}

}
