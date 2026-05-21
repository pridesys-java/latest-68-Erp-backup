/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1006Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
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
public class IN1006DaoOrcl implements IN1006Dao {

	private final NamedParameterJdbcTemplate db;

	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;
	@Autowired
	KeyDao keyDao;

	@Autowired
	public IN1006DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

//    @Override
//    public Map procPostInsertMaster(InTrn master, Map<String, Object> request) {
//    	Map<String, Object> param = new HashMap();
//        param.put("P_TRN_NO", master.TRN_NO);
//        param.put("P_TRN_DATE", master.TRN_DATE);
//        param.put("P_CURR_BU", master.TRN_BU);
//        param.put("P_TRN_BU", request.get("CURR_BU"));
//        param.put("P_SS_OG_NO", auth.getCompanyNo());
//        param.put("P_SS_CREATOR", auth.getUserNo());
//        param.put("P_SS_CREATED_ON", master.SS_CREATED_ON);
//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
//
//        Map result = spRepo.callProcedure(null, "PS_IN1006_TRN_POST_INSERT", param);
//        return result;
//    }
//    
//    @Override
//    public Map procPostInsertDtl(InTrndtl master,Map<String, Object> request) {
//
//        Map<String, Object> param = new HashMap();
//        param.put("P_TRN_NO", master.TRN_NO);
//        param.put("P_POST_TRN_NO", master.TRN_NO);
//        param.put("P_TRN_DATE", master.TRN_DATE);
//        param.put("P_CURR_BU", master.CURR_BU);
//        param.put("P_TRN_BU", request.get("TRN_BU"));
//        param.put("P_ITEM_NO", master.ITEM_NO);
//
//        param.put("P_SRL_FLAG", master.SRL_FLAG);
//        param.put("P_BATCH_ISSUE_TYPE", master.BATCH_ISSUE_TYPE);
//        param.put("P_ISU_QTY", master.ISU_QTY);
//        param.put("P_TRND_NO", master.TRND_NO);
//        param.put("P_UOM_NO", master.UOM_NO);
//        param.put("P_EXP_DATE", master.EXP_DATE);
//
//        param.put("P_SS_OG_NO", auth.getCompanyNo());
//        param.put("P_SS_CREATOR", auth.getUserNo());
//        param.put("P_SS_CREATED_ON", master.SS_CREATED_ON);
//        param.put("P_SOURCE_NO", master.SOURCE_NO);
//        
//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
//
//        Map result = spRepo.callProcedure(null, "PS_IN1006_TRNDTL_POST_INSERT", param);
//        return result;
//
//    }

	@Override

	public Map procGetStockQty(InTrndtl master) {

		Map<String, Object> param01 = new HashMap();
		param01.put("P_PP_FLAG", master.PP_FLAG);
		param01.put("P_SRL_FLAG", master.SRL_FLAG);
		param01.put("P_ITEM_NO", master.ITEM_NO);
		param01.put("P_CURR_BU", master.CURR_BU);
		param01.put("P_COST_NO", master.COST_NO);
		param01.put("P_BATCH", master.BATCH);
		param01.put("P_TRN_DATE", master.TRN_DATE);
		param01.put("P_TRN_NO", master.TRN_NO);
		param01.put("P_SOURCE_NO", master.SOURCE_NO);
		param01.put("P_SOURCE_REQUIRED", master.SOURCE_REQUIRED);

		param01.put("G_COMPANY_NO", auth.getCompanyNo());
		param01.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param01);
		// master.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
		// master.STOCK_LIMIT_COLOR = ParserUtils.getString(result, "P_COLOR");

		return result;
	}

//    @Override
//    public InTrn saveTrn(InTrn data) {

//        StringBuilder sql = new StringBuilder();
//        Map<String, Object> params = new HashMap<>();

//        params.put("POST_TRN_NO", data.POST_TRN_NO);
//        params.put("TRNTYPE_NO", data.TRNTYPE_NO);
//        params.put("RCV_FLAG", data.RCV_FLAG);
//        params.put("SS_CREATOR", data.SS_CREATOR);
//        params.put("SS_CREATED_ON", data.SS_CREATED_ON);
//        params.put("SS_MODIFIER", data.SS_MODIFIER);
//        params.put("SS_MODIFIED_ON", data.SS_MODIFIED_ON);
//        params.put("TRN_ID", data.TRN_ID);
//        params.put("TRN_DATE", data.TRN_DATE);
//        params.put("DESCR", data.DESCR);
//        params.put("CURR_BU", data.CURR_BU);
//        params.put("TRN_BU", data.TRN_BU);
//        params.put("ISSUED_FLAG", data.ISSUED_FLAG);
//        params.put("REF_TRN_NO", data.REF_TRN_NO);
//        params.put("SS_OG_NO", data.SS_OG_NO);
//        params.put("COST_NO", data.COST_NO);

//        data.POST_TRN_NO = (keyDao.getPk("IN_TRN"));
//        params.put("POST_TRN_NO", data.POST_TRN_NO);
//        Map<String, Object> params1 = new HashMap<>();
//        data.V_TRN_ID = "TRNR" + db.queryForObject(" SELECT S_IN_TRANSACTION.NEXTVAL  FROM DUAL ", params1, String.class);
//        params.put("V_TRN_ID", data.V_TRN_ID);

//        sql.append("  INSERT INTO IN_TRN (TRN_NO,");
//        sql.append("  TRNTYPE_NO,");
//        sql.append("  RCV_FLAG,");
//        sql.append("  SS_CREATOR,");
//        sql.append("  SS_CREATED_ON,");
//        sql.append("  SS_MODIFIER,");
//        sql.append("  SS_MODIFIED_ON,");
//        sql.append("  TRN_ID,");
//        sql.append("  TRN_DATE,");
//        sql.append("  DESCR,");
//        sql.append("   CURR_BU,");
//        sql.append("  TRN_BU,");
//        sql.append("  ISSUED_FLAG,");
//        sql.append(" REF_TRN_NO,");
//        sql.append(" SS_OG_NO,");
//        sql.append("  COST_NO)");
//        sql.append("  VALUES (:POST_TRN_NO,");
//        sql.append("  null,");
//        sql.append("  2,");
//        sql.append("  :SS_CREATOR,");
//        sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
//        sql.append("  :SS_MODIFIER,");
//        sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
//        sql.append("  :V_TRN_ID,");
//        sql.append("  :TRN_DATE,");
//        sql.append("  :DESCR,");
//        sql.append("  :TRN_BU,");
//        sql.append("  :CURR_BU,");
//        sql.append("   null,");
//        sql.append("  :POST_TRN_NO,");
//        sql.append("  :SS_OG_NO,");    
//        sql.append("  :COST_NO)");

//        db.update(sql.toString(), params);
//        data.SQL_STATE = KEY.SQL_UPDATE;

//        return data;
//    }

	@Override
	public InItemsrl saveItemsrl(InItemsrl data) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("POST_ITEMSRL_NO", data.POST_ITEMSRL_NO);
		params.put("BATCH_NO", data.BATCH_NO);
		params.put("TRNDTL_NO", data.TRNDTL_NO);
		params.put("SS_CREATOR", data.SS_CREATOR);
		params.put("SS_CREATED_ON", data.SS_CREATED_ON);
		params.put("SS_MODIFIER", data.SS_MODIFIER);
		params.put("SS_MODIFIED_ON", data.SS_MODIFIED_ON);
		params.put("ITEM_NO", data.ITEM_NO);
		params.put("SERIAL_NO", data.SERIAL_NO);
		params.put("COL1", data.COL1);
		params.put("COL2", data.COL2);
		params.put("COL3", data.COL3);
		params.put("COL4", data.COL4);
		params.put("COL5", data.COL5);
		params.put("COL6", data.COL6);
		params.put("COL7", data.COL7);
		params.put("COL8", data.COL8);
		params.put("COL9", data.COL9);
		params.put("COL10", data.COL10);
		params.put("PHONE_NO", data.PHONE_NO);
		params.put("CATEGORY", data.CATEGORY);
		params.put("SERIES_NO", data.SERIES_NO);
		params.put("TRN_BU", data.TRN_BU);
		params.put("BATCH_QTY", data.BATCH_QTY);

		if (data.ORIG_SQL_STATE == KEY.SQL_INSERT) {

			data.POST_ITEMSRL_NO = (keyDao.getPk("IN_ITEMSRL"));
			params.put("POST_ITEMSRL_NO", data.POST_ITEMSRL_NO);

			sql.append("  INSERT INTO IN_ITEMSRL  (ITEMSRL_NO,");
			sql.append("  BATCH_NO,");
			sql.append("  TRND_NO,");
			sql.append("  TRNTYPE_FLAG,");
			sql.append("  SS_CREATOR,");
			sql.append("  SS_CREATED_ON,");
			sql.append("  SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON,");
			sql.append(" SS_OG_NO,");
			sql.append("  ITEM_NO,");
			sql.append("  SERIAL_NO,");
			sql.append("  COL1,");
			sql.append("   COL2,");
			sql.append("  COL3,");
			sql.append("  COL4,");
			sql.append(" COL5,");

			sql.append("  COL6,");
			sql.append("   COL7,");
			sql.append("  COL8,");
			sql.append("  COL9,");
			sql.append(" COL10,");
			sql.append(" PHONE_NO,");
			sql.append(" CATEGORY,");
			sql.append(" SERIES_NO,");
			sql.append(" CURR_BU,");
			sql.append(" BATCH_QTY,");

			sql.append("  TRN_TYPE)");
			sql.append("  VALUES (:POST_ITEMSRL_NO,");
			sql.append("  :BATCH_NO,");
			sql.append("  :TRNDTL_NO,");
			sql.append("  'R',");
			sql.append("  :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_MODIFIER,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :ITEM_NO,");
			sql.append("  :SERIAL_NO,");
			sql.append("  :COL1,");
			sql.append("  :COL2,");
			sql.append("  :COL3,");
			sql.append("  :COL4,");
			sql.append("  :COL5,");
			sql.append("  :COL6,");
			sql.append("  :COL7,");
			sql.append("  :COL8,");
			sql.append("  :COL9,");
			sql.append("  :COL10,");
			sql.append("  :PHONE_NO,");
			sql.append("  :CATEGORY,");

			sql.append("  :SERIES_NO,");
			sql.append("  :TRN_BU,");
			sql.append("  :BATCH_QTY,");

			sql.append("  'TRN')");

			db.update(sql.toString(), params);
			data.SQL_STATE = KEY.SQL_UPDATE;

		} else if (data.ORIG_SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE IN_ITEMSRL");
			sql.append("  SET BATCH_NO  = :BATCH_NO,");
			sql.append("  SERIAL_NO  = :SERIAL_NO,");
			sql.append("  COL1   = :COL1,");
			sql.append("  COL2  = :COL2,");
			sql.append("  COL3 = :COL3,");
			sql.append("  COL4  = :COL4,");
			sql.append("  COL5  = :COL5,");
			sql.append("  COL6  = :COL6,");

			sql.append("  COL7    = :COL7,");
			sql.append("  COL8   = :COL8,");
			sql.append("  COL9  = :COL9,");
			sql.append("  COL10   = :COL10,");
			sql.append("  PHONE_NO   = :PHONE_NO,");
			sql.append("  CATEGORY   = :CATEGORY,");

			sql.append("  SERIES_NO    = :SERIES_NO,");
			sql.append("  BATCH_QTY    = :BATCH_QTY ,");
			sql.append("  CATEGORY   = :CATEGORY,");

			sql.append("  SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("  WHERE TRND_NO  = :TRND_NO ");
			sql.append("  AND ITEM_NO = :ITEM_NO\n" + "       AND TRNTYPE_FLAG = 'R'\n"
					+ "       AND BATCH_NO = :BATCH_NO\n" + "       AND SERIAL_NO = :SERIAL_NO\n"
					+ "       AND CURR_BU = :TRN_BU");
			db.update(sql.toString(), params);

		} else if (data.ORIG_SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM IN_ITEMSRL WHERE ITEMSRL_NO = :ITEMSRL_NO");
			db.update(sql.toString(), params);
		}

		return data;
	}

	@Override
	public InTrndtl getUnitPrice(InTrndtl data) {

		Map<String, Object> pram_01 = new HashMap();
		pram_01.put("P_TRN_BU", data.TRN_BU);
		pram_01.put("P_ITEM_NO", data.ITEM_NO);
		pram_01.put("P_REF_TRN_NO", data.REF_TRN_NO);

		pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
		pram_01.put("G_USER_NO", auth.getUserNo());

		data.UNIT_PRICE = spRepo.callFunctionNumber("FG_IN_COMM_GET_UNIT_PRICE", pram_01).doubleValue();

		return data;
	}

	@Override
	public Long checkItemStockBalace(InTrn master, InTrndtl trnDtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_ITEM_NO", trnDtl.ITEM_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_QTY", trnDtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 2L);
		param.put("P_IR_FLAG", "I");

		Map result = spRepo.callProcedure("PRC_DATA_DELETE", param);
		Long pNo = 0L;

		if (result.get("P_NO") != null) {
			pNo = Long.parseLong(result.get("P_NO").toString());
		}
		return pNo;
	}
}
