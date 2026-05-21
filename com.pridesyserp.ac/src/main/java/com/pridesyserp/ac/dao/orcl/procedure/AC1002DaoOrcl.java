/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.*;
import com.pridesyserp.ac.model.Config;
import com.pridesyserp.ac.model.Post;
import com.pridesyserp.ac.model.VoucherType;
import com.pridesyserp.ac.model.HeadIdentity;
import com.pridesyserp.ac.model.Employee;
import com.pridesyserp.ac.model.ConProvisionAccounts;
import com.pridesyserp.ac.model.ConvEmployees;
import com.pridesyserp.ac.model.BillProvision;
import com.pridesyserp.ac.model.BillEmployee;
import com.pridesyserp.ac.model.AccountPolicy;
import com.pridesyserp.ac.model.AccountPolicyDtl;
import com.pridesyserp.ac.model.VoucherReportConfig;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.utils.ParserUtils;

import java.sql.SQLException;
import java.util.HashMap;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Jubayer
 */
@Repository
public class AC1002DaoOrcl implements AC1002Dao {

	private NamedParameterJdbcTemplate db;
	@Autowired
	private JdbcTemplate dbTemplate;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	AC1002DaoOrcl(NamedParameterJdbcTemplate db) {
		this.db = db;
	}

	@Override
	public VoucherType saveVoucherTypes(VoucherType vType) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("VTYPE_NO", vType.VTYPE_NO);
		params.put("TYPE_NAME", vType.TYPE_NAME);
		params.put("ALIAS", vType.ALIAS);
		params.put("V_TYPE", vType.V_TYPE);
		params.put("DESCR", vType.DESCR);
		params.put("V_DEFAULT", vType.V_DEFAULT);
		params.put("AUTOGEN_FLAG", vType.AUTOGEN_FLAG);
		params.put("GEN_TYPE", vType.GEN_TYPE);
		params.put("AUTOGEN_FLAG", vType.AUTOGEN_FLAG);
		params.put("GEN_TYPE", vType.GEN_TYPE);
		params.put("GEN_FLAG", vType.GEN_FLAG);
		params.put("PS_NODE_ID", vType.PS_NODE_ID);
		params.put("SS_CREATOR", vType.SS_CREATOR);
		params.put("SS_OG_NO", vType.SS_OG_NO);
		params.put("SS_CREATOR", vType.SS_CREATOR);
		params.put("SS_OG_NO", vType.SS_OG_NO);
		params.put("SS_MODIFIER", vType.SS_MODIFIER);
		params.put("COMPANY_NO", vType.COMPANY_NO);
		params.put("ID_FORMAT", vType.ID_FORMAT);

		if (vType.SQL_STATE == KEY.SQL_INSERT) {

			// sequence generate
			// Map<String, Object> params1 = new HashMap<>();
			// vType.VTYPE_NO = db.queryForObject(" SELECT S_AC_VOUCHERTYPE.NEXTVAL FROM
			// DUAL ", params1, String.class);
			vType.VTYPE_NO = String.valueOf(keyDao.getPk("AC_VOUCHERTYPE"));

			params.put("VTYPE_NO", vType.VTYPE_NO);
			sql.append("  INSERT INTO AC_VOUCHERTYPE (VTYPE_NO,");
			sql.append("  TYPE_NAME,");
			sql.append("  ALIAS,");
			sql.append("  V_TYPE,");
			sql.append("  DESCR,");
			sql.append("  V_DEFAULT,");
			sql.append("  AUTOGEN_FLAG,");
			sql.append("  GEN_TYPE,");
			sql.append("  GEN_FLAG,");
			sql.append("  SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("  SS_OG_NO,");
			sql.append("  ID_FORMAT,");
			sql.append("  COMPANY_NO)");
			sql.append("  VALUES (:VTYPE_NO,");
			sql.append("  :TYPE_NAME,");
			sql.append("  :ALIAS,");
			sql.append("  :V_TYPE,");
			sql.append("  :DESCR,");
			sql.append("  :V_DEFAULT,");
			sql.append("  :AUTOGEN_FLAG,");
			sql.append("  :GEN_TYPE,");
			sql.append("  :GEN_FLAG,");
			sql.append("  :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :ID_FORMAT,");
			sql.append("  :COMPANY_NO)");

			db.update(sql.toString(), params);

			vType.SQL_STATE = KEY.SQL_UPDATE;

		} else if (vType.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE AC_VOUCHERTYPE");
			sql.append("  SET TYPE_NAME = :TYPE_NAME,");
			sql.append("  ALIAS = :ALIAS,");
			sql.append("  V_TYPE = :V_TYPE,");
			sql.append("  DESCR = :DESCR,");
			sql.append("  V_DEFAULT = :V_DEFAULT,");
			sql.append("  AUTOGEN_FLAG = :AUTOGEN_FLAG,");
			sql.append("  GEN_TYPE = :GEN_TYPE,");
			sql.append("  GEN_FLAG = :GEN_FLAG,");
			sql.append("  ID_FORMAT = :ID_FORMAT,");
			sql.append("  SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("  WHERE VTYPE_NO = :VTYPE_NO");
			db.update(sql.toString(), params);

		} else if (vType.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(" DELETE FROM AC_VOUCHERTYPE WHERE VTYPE_NO = :VTYPE_NO");
			db.update(sql.toString(), params);
		}

		VoucherType.VTYPE_NUMBER = vType.VTYPE_NO;
		return vType;
	}

	@Override
	public Post savePosts(Post postType) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("POST_NO", postType.POST_NO);
		params.put("MODULE", postType.MODULE);
		params.put("IS_INTEGRATE", postType.IS_INTEGRATE);
		params.put("IS_POST", postType.IS_POST);
		params.put("POST_DEL_CHK", postType.POST_DEL_CHK);
		params.put("POST_EDT_CHK", postType.POST_EDT_CHK);
		params.put("PS_NODE_ID", postType.PS_NODE_ID);
		params.put("SS_CREATOR", postType.SS_CREATOR);
		params.put("SS_OG_NO", postType.SS_OG_NO);
		params.put("COMPANY_NO", postType.COMPANY_NO);
		params.put("SS_MODIFIER", postType.SS_MODIFIER);

		if (postType.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// postType.POST_NO = db.queryForObject(" SELECT S_AC_POST.NEXTVAL FROM DUAL ",
			// params1, String.class);
			postType.POST_NO = String.valueOf(keyDao.getPk("AC_POST"));
			params.put("POST_NO", postType.POST_NO);
			sql.append("    INSERT INTO AC_POST (POST_NO,");
			sql.append("    MODULE,");
			sql.append("    IS_INTEGRATE,");
			sql.append("    IS_POST,");
			sql.append("    POST_DEL_CHK,");
			sql.append("    POST_EDT_CHK,");
			sql.append("    SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("    SS_OG_NO,");
			sql.append("    COMPANY_NO)");
			sql.append("    VALUES (:POST_NO,");
			sql.append("    :MODULE,");
			sql.append("    :IS_INTEGRATE,");
			sql.append("    :IS_POST,");
			sql.append("    :POST_DEL_CHK,");
			sql.append("    :POST_EDT_CHK,");
			sql.append("    :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("    :SS_OG_NO,");
			sql.append("    :COMPANY_NO)");

			db.update(sql.toString(), params);
			postType.SQL_STATE = KEY.SQL_UPDATE;

		} else if (postType.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("  UPDATE AC_POST");
			sql.append("  SET MODULE = :MODULE,");
			sql.append("  IS_INTEGRATE = :IS_INTEGRATE,");
			sql.append("  IS_POST = :IS_POST,");
			sql.append("  POST_DEL_CHK = :POST_DEL_CHK,");
			sql.append("  POST_EDT_CHK = :POST_EDT_CHK,");
			sql.append("  SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("  WHERE POST_NO = :POST_NO");

			db.update(sql.toString(), params);
		} else if (postType.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_POST WHERE POST_NO = :POST_NO");

			db.update(sql.toString(), params);
		}

		return postType;
	}

	@Override
	public HeadIdentity saveHeadidentitys(HeadIdentity headIdentity) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("HEADENTITY_NO", headIdentity.HEADENTITY_NO);
		params.put("ACC_NO", headIdentity.ACC_NO);
		params.put("ACC_TYPE", headIdentity.ACC_TYPE);
		params.put("DESCR", headIdentity.DESCR);
		params.put("PS_NODE_ID", headIdentity.PS_NODE_ID);
		params.put("SS_CREATOR", headIdentity.SS_CREATOR);
		params.put("SS_OG_NO", headIdentity.SS_OG_NO);
		params.put("COMPANY_NO", headIdentity.COMPANY_NO);
		params.put("SS_MODIFIER", headIdentity.SS_MODIFIER);

		String accType = headIdentity.ACC_TYPE;
		accType = "'" + accType + "'";

		StringBuilder sql3 = new StringBuilder();
		sql3.append("   SELECT COUNT(*)  VALUE1 FROM AC_HEADIDENTITY");
		sql3.append("   WHERE COMPANY_NO=:COMPANY_NO AND ACC_TYPE=" + accType + "");
		Map<String, Object> parms3 = new HashMap<String, Object>();
		parms3.put("COMPANY_NO", headIdentity.COMPANY_NO);
		parms3.put("ACC_TYPE", headIdentity.ACC_TYPE);
		Map result = db.queryForMap(sql3.toString(), parms3);
		parms3.putAll(result);
		headIdentity.Valid = ParserUtils.getLong(result, "VALUE1").intValue();
		// Long b = headIdentity.Valid;
		if (headIdentity.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// headIdentity.HEADENTITY_NO = db.queryForObject(" SELECT
			// S_AC_HEADIDENTITY.NEXTVAL FROM DUAL ", params1, String.class);
			headIdentity.HEADENTITY_NO = String.valueOf(keyDao.getPk("AC_HEADIDENTITY"));
			params.put("HEADENTITY_NO", headIdentity.HEADENTITY_NO);
			sql.append("   INSERT INTO AC_HEADIDENTITY (HEADENTITY_NO,");
			sql.append("   ACC_NO,");
			sql.append("   ACC_TYPE,");
			sql.append("   DESCR,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   SS_OG_NO,");
			sql.append("   COMPANY_NO)");
			sql.append("   VALUES (:HEADENTITY_NO,");
			sql.append("   :ACC_NO,");
			sql.append("   :ACC_TYPE,");
			sql.append("   :DESCR,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :SS_OG_NO,");
			sql.append("   :COMPANY_NO)");

			db.update(sql.toString(), params);
			headIdentity.SQL_STATE = KEY.SQL_UPDATE;

		} else if (headIdentity.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE AC_HEADIDENTITY SET ");
			sql.append("  ACC_NO = :ACC_NO,");
			sql.append("  ACC_TYPE = :ACC_TYPE,");
			sql.append("  DESCR = :DESCR,");
			sql.append("  SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("  WHERE HEADENTITY_NO = :HEADENTITY_NO");

			db.update(sql.toString(), params);

		} else if (headIdentity.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_HEADIDENTITY WHERE HEADENTITY_NO = :HEADENTITY_NO");
			db.update(sql.toString(), params);
		}

		return headIdentity;
	}

	@Override
	public Config saveConfig(Config config) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> parms = new HashMap<>();

		parms.put("COFIG_NO", config.COFIG_NO);
		parms.put("BILL_VOUCHER", config.BILL_VOUCHER);
		parms.put("CONV_BILL_VOUCHER", config.CONV_BILL_VOUCHER);
		parms.put("PROTECT_OTHER_SRC_JOURNAL", config.PROTECT_OTHER_SRC_JOURNAL);
		parms.put("CONV_LBL_ACC_NO", config.CONV_LBL_ACC_NO);
		parms.put("CONV_DR_ACC_NO", config.CONV_DR_ACC_NO);
		parms.put("CONV_PAY_VOUCHER", config.CONV_PAY_VOUCHER);
		parms.put("OTHER_BILL_VOUCHER", config.OTHER_BILL_VOUCHER);
		parms.put("OTHER_LBL_ACC_NO", config.OTHER_LBL_ACC_NO);
		parms.put("OTHER_PAY_VOUCHER", config.OTHER_PAY_VOUCHER);
		parms.put("OTHER_DR_ACC_NO", config.OTHER_DR_ACC_NO);
		parms.put("MULTICOMPANY_CHART", config.MULTICOMPANY_CHART);
		parms.put("MULTICOMPANY_COST", config.MULTICOMPANY_COST);
		parms.put("AUTO_CHECKBOOK_ID", config.AUTO_CHECKBOOK_ID);
		parms.put("NAME_CODE_STYLE", config.NAME_CODE_STYLE);
		parms.put("CONVEYANCE_PROVISION_ACCOUNTS", config.CONVEYANCE_PROVISION_ACCOUNTS);
		parms.put("IF_SHOWCODE_TRIALBAL", config.IF_SHOWCODE_TRIALBAL);
		parms.put("PS_NODE_ID", config.PS_NODE_ID);
		parms.put("CHEQUE_ENTRY_SERIALLY", config.CHEQUE_ENTRY_SERIALLY);
		parms.put("IF_ENTRY_WISE_VOUCHER_PREVIEW", config.IF_ENTRY_WISE_VOUCHER_PREVIEW);

		parms.put("SS_CREATOR", config.SS_CREATOR);
		parms.put("SS_OG_NO", config.SS_OG_NO);
		parms.put("COMPANY_NO", config.COMPANY_NO);
		parms.put("SS_MODIFIER", config.SS_MODIFIER);

		if (config.SQL_STATE == KEY.SQL_INSERT) {
			sql = new StringBuilder();
			// Map<String, Object> params1 = new HashMap<>();
			// config.COFIG_NO = db.queryForObject(" SELECT S_AC_CONFIG.NEXTVAL FROM DUAL ",
			// params1, String.class);
			config.COFIG_NO = String.valueOf(keyDao.getPk("AC_CONFIG"));
			parms.put("COFIG_NO", config.COFIG_NO);
			sql.append("  INSERT INTO AC_CONFIG (COFIG_NO,");
			sql.append("  BILL_VOUCHER,");
			sql.append("  CONV_BILL_VOUCHER,");
			sql.append("  PROTECT_OTHER_SRC_JOURNAL,");
			sql.append("  CONV_LBL_ACC_NO,");
			sql.append("  CONV_DR_ACC_NO,");
			sql.append("  CONV_PAY_VOUCHER,");
			sql.append("  OTHER_BILL_VOUCHER,");
			sql.append("  OTHER_LBL_ACC_NO,");
			sql.append("  OTHER_PAY_VOUCHER,");
			sql.append("  OTHER_DR_ACC_NO,");
			sql.append("  MULTICOMPANY_CHART,");
			sql.append("  MULTICOMPANY_COST,");
			sql.append("  AUTO_CHECKBOOK_ID,");
			sql.append("  NAME_CODE_STYLE,");
			sql.append("  IF_ENTRY_WISE_VOUCHER_PREVIEW,");
			sql.append("  CHEQUE_ENTRY_SERIALLY,");
			sql.append("  IF_SHOWCODE_TRIALBAL,");
			sql.append("  SS_CREATOR,");
			sql.append("  SS_CREATED_ON,");
			sql.append("  SS_OG_NO,");
			sql.append("  COMPANY_NO)");
			
			sql.append("  VALUES (:COFIG_NO,");
			sql.append("  :BILL_VOUCHER,");
			sql.append("  :CONV_BILL_VOUCHER,");
			sql.append("  :PROTECT_OTHER_SRC_JOURNAL,");
			sql.append("  :CONV_LBL_ACC_NO,");
			sql.append("  :CONV_DR_ACC_NO,");
			sql.append("  :CONV_PAY_VOUCHER,");
			sql.append("  :OTHER_BILL_VOUCHER,");
			sql.append("  :OTHER_LBL_ACC_NO,");
			sql.append("  :OTHER_PAY_VOUCHER,");
			sql.append("  :OTHER_DR_ACC_NO,");
			sql.append("  :MULTICOMPANY_CHART,");
			sql.append("  :MULTICOMPANY_COST,");
			sql.append("  :AUTO_CHECKBOOK_ID,");
			sql.append("  :NAME_CODE_STYLE,");
			sql.append("  :IF_ENTRY_WISE_VOUCHER_PREVIEW,");
			sql.append("  :CHEQUE_ENTRY_SERIALLY,");
			sql.append("  :IF_SHOWCODE_TRIALBAL,");
			sql.append("  :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :COMPANY_NO)");

			db.update(sql.toString(), parms);
			config.SQL_STATE = KEY.SQL_UPDATE;
		} else if (config.SQL_STATE == KEY.SQL_UPDATE) {
			sql = new StringBuilder();
			sql.append("   UPDATE AC_CONFIG");
			sql.append("   SET BILL_VOUCHER = :BILL_VOUCHER,");
			sql.append("   CONV_BILL_VOUCHER = :CONV_BILL_VOUCHER,");
			sql.append("   PROTECT_OTHER_SRC_JOURNAL = :PROTECT_OTHER_SRC_JOURNAL,");
			sql.append("   CONV_LBL_ACC_NO = :CONV_LBL_ACC_NO,");
			sql.append("   CONV_DR_ACC_NO = :CONV_DR_ACC_NO,");
			sql.append("   CONV_PAY_VOUCHER = :CONV_PAY_VOUCHER,");
			sql.append("   OTHER_BILL_VOUCHER = :OTHER_BILL_VOUCHER,");
			sql.append("   OTHER_LBL_ACC_NO = :OTHER_LBL_ACC_NO,");
			sql.append("   OTHER_PAY_VOUCHER = :OTHER_PAY_VOUCHER,");
			sql.append("   OTHER_DR_ACC_NO = :OTHER_DR_ACC_NO,");
			sql.append("   MULTICOMPANY_CHART = :MULTICOMPANY_CHART,");
			sql.append("   MULTICOMPANY_COST = :MULTICOMPANY_COST,");
			sql.append("  AUTO_CHECKBOOK_ID = :AUTO_CHECKBOOK_ID,");
			sql.append("   NAME_CODE_STYLE = :NAME_CODE_STYLE,");
			sql.append("   IF_ENTRY_WISE_VOUCHER_PREVIEW = :IF_ENTRY_WISE_VOUCHER_PREVIEW,");
			sql.append("   CHEQUE_ENTRY_SERIALLY = :CHEQUE_ENTRY_SERIALLY,");
			sql.append("   IF_SHOWCODE_TRIALBAL = :IF_SHOWCODE_TRIALBAL,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE COFIG_NO = :COFIG_NO");

			db.update(sql.toString(), parms);
		} else if (config.SQL_STATE == KEY.SQL_DELETE) {
			sql = new StringBuilder();
			sql.append(" DELETE FROM  AC_CONFIG  WHERE COFIG_NO=:COFIG_NO");
			db.update(sql.toString(), parms);
		}

		return config;
	}

	@Override
	public Employee saveVoucherList(Employee voucherList) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("LIST_NO", voucherList.LIST_NO);
		params.put("EMP_NO", voucherList.EMP_NO);
		params.put("VTYPE_NO", voucherList.VTYPE_NO);

		params.put("SS_CREATOR", voucherList.SS_CREATOR);
		params.put("SS_OG_NO", voucherList.SS_OG_NO);
		params.put("COMPANY_NO", voucherList.COMPANY_NO);
		params.put("SS_MODIFIER", voucherList.SS_MODIFIER);
		params.put("PS_NODE_ID", voucherList.PS_NODE_ID);
		if (voucherList.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// voucherList.LIST_NO = db.queryForObject(" SELECT S_AC_EMP_VOUCHERLIST.NEXTVAL
			// FROM DUAL ", params1, String.class);
			voucherList.LIST_NO = String.valueOf(keyDao.getPk("AC_EMP_VOUCHERLIST"));
			params.put("LIST_NO", voucherList.LIST_NO);
			sql.append("   INSERT INTO AC_EMP_VOUCHERLIST (LIST_NO,");
			sql.append("   EMP_NO,");
			sql.append("   VTYPE_NO,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   SS_OG_NO,");
			sql.append("   COMPANY_NO)");
			sql.append("   VALUES (:LIST_NO,");
			sql.append("   :EMP_NO,");
			sql.append("   :VTYPE_NO,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :SS_OG_NO,");
			sql.append("   :COMPANY_NO)");

			db.update(sql.toString(), params);
			voucherList.SQL_STATE = KEY.SQL_UPDATE;

		} else if (voucherList.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("   UPDATE AC_EMP_VOUCHERLIST");
			sql.append("   SET EMP_NO = :EMP_NO,");
			sql.append("   VTYPE_NO = :VTYPE_NO,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE LIST_NO = :LIST_NO");

			db.update(sql.toString(), params);

		} else if (voucherList.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_EMP_VOUCHERLIST WHERE LIST_NO = :LIST_NO");
			db.update(sql.toString(), params);
		}

		return voucherList;
	}

	// sql.append(", " + (KEY.SQL_UPDATE.toString()) + " SQL_STATE ");

	@Override
	public ConProvisionAccounts saveConProvAcc(ConProvisionAccounts conProvAcc) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("PROACC_NO", conProvAcc.PROACC_NO);
		params.put("EMP_NO", conProvAcc.EMP_NO);
		params.put("ACC_NO", conProvAcc.ACC_NO);
		params.put("ACC_NAME", conProvAcc.ACC_NAME);
		params.put("ACC_CODE", conProvAcc.ACC_CODE);
		params.put("EMP_NAME", conProvAcc.EMP_NAME);
		params.put("PS_NODE_ID", conProvAcc.PS_NODE_ID);
		params.put("SS_CREATOR", conProvAcc.SS_CREATOR);
		params.put("SS_OG_NO", conProvAcc.SS_OG_NO);
		params.put("COMPANY_NO", conProvAcc.COMPANY_NO);
		params.put("SS_MODIFIER", conProvAcc.SS_MODIFIER);
		if (conProvAcc.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// conProvAcc.PROACC_NO = db.queryForObject(" SELECT
			// S_AC_CONV_PROV_EMP_ACC.NEXTVAL FROM DUAL ", params1, String.class);
			conProvAcc.PROACC_NO = String.valueOf(keyDao.getPk("AC_CONV_PROV_EMP_ACC"));
			params.put("PROACC_NO", conProvAcc.PROACC_NO);
			sql.append("   INSERT INTO AC_CONV_PROV_EMP_ACC (PROACC_NO,");
			sql.append("  	  EMP_NO,");
			sql.append("  	  ACC_NO,");
			sql.append("  	  SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("  	  SS_OG_NO,");
			sql.append("  	  COMPANY_NO)");
			sql.append("  	  VALUES (:PROACC_NO,");
			sql.append("  	  :EMP_NO,");
			sql.append("  	  :ACC_NO,");
			sql.append("  	  :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  	  :SS_OG_NO,");
			sql.append("  	  :COMPANY_NO)");

			db.update(sql.toString(), params);
			conProvAcc.SQL_STATE = KEY.SQL_UPDATE;

		} else if (conProvAcc.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("   UPDATE AC_CONV_PROV_EMP_ACC");
			sql.append("   SET EMP_NO = :EMP_NO,");
			sql.append("   ACC_NO = :ACC_NO,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE PROACC_NO = :PROACC_NO");

			db.update(sql.toString(), params);

		} else if (conProvAcc.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_CONV_PROV_EMP_ACC WHERE PROACC_NO = :PROACC_NO");
			db.update(sql.toString(), params);
		}

		return conProvAcc;
	}

	@Override
	public ConvEmployees saveConvEmp(ConvEmployees convEmp) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("CONVACC_NO", convEmp.CONVACC_NO);
		params.put("EMP_NO", convEmp.EMP_NO);
		params.put("ACC_NO", convEmp.ACC_NO);
		params.put("PS_NODE_ID", convEmp.PS_NODE_ID);
		params.put("SS_CREATOR", convEmp.SS_CREATOR);
		params.put("SS_OG_NO", convEmp.SS_OG_NO);
		params.put("COMPANY_NO", convEmp.COMPANY_NO);
		params.put("SS_MODIFIER", convEmp.SS_MODIFIER);
		if (convEmp.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// convEmp.CONVACC_NO = db.queryForObject(" SELECT S_AC_CONV_EMP_ACC.NEXTVAL
			// FROM DUAL ", params1, String.class);
			convEmp.CONVACC_NO = String.valueOf(keyDao.getPk("AC_CONV_EMP_ACC"));
			params.put("CONVACC_NO", convEmp.CONVACC_NO);
			sql.append("   INSERT INTO AC_CONV_EMP_ACC (CONVACC_NO,");
			sql.append("   EMP_NO,");
			sql.append("   ACC_NO,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   SS_OG_NO,");
			sql.append("   COMPANY_NO)");
			sql.append("   VALUES (:CONVACC_NO,");
			sql.append("   :EMP_NO,");
			sql.append("   :ACC_NO,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :SS_OG_NO,");
			sql.append("   :COMPANY_NO)");

			db.update(sql.toString(), params);
			convEmp.SQL_STATE = KEY.SQL_UPDATE;

		} else if (convEmp.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("   UPDATE AC_CONV_EMP_ACC");
			sql.append("   SET EMP_NO = :EMP_NO,");
			sql.append("   ACC_NO = :ACC_NO,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE CONVACC_NO = :CONVACC_NO");

			db.update(sql.toString(), params);

		} else if (convEmp.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_CONV_EMP_ACC WHERE CONVACC_NO = :CONVACC_NO");
			db.update(sql.toString(), params);
		}

		return convEmp;
	}

	@Override
	public BillProvision saveBillProv(BillProvision billProv) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("PROACC_NO", billProv.PROACC_NO);
		params.put("EMP_NO", billProv.EMP_NO);
		params.put("ACC_NO", billProv.ACC_NO);
		params.put("BILLTYPEDTL_NO", billProv.BILLTYPEDTL_NO);
		params.put("PS_NODE_ID", billProv.PS_NODE_ID);
		params.put("SS_CREATOR", billProv.SS_CREATOR);
		params.put("SS_OG_NO", billProv.SS_OG_NO);
		params.put("COMPANY_NO", billProv.COMPANY_NO);
		params.put("SS_MODIFIER", billProv.SS_MODIFIER);
		if (billProv.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// billProv.PROACC_NO = db.queryForObject(" SELECT
			// S_BM_BILL_PROV_EMP_ACC.NEXTVAL FROM DUAL ", params1, String.class);
			billProv.PROACC_NO = String.valueOf(keyDao.getPk("BM_BILL_PROV_EMP_ACC"));
			params.put("PROACC_NO", billProv.PROACC_NO);

			sql.append("   INSERT INTO BM_BILL_PROV_EMP_ACC (PROACC_NO,");
			sql.append("   ACC_NO,");
			sql.append("   EMP_NO,");
			sql.append("   BILLTYPEDTL_NO,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   SS_OG_NO,");
			sql.append("   COMPANY_NO)");
			sql.append("   VALUES (:PROACC_NO,");
			sql.append("   :ACC_NO,");
			sql.append("   :EMP_NO,");
			sql.append("   :BILLTYPEDTL_NO,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :SS_OG_NO,");
			sql.append("   :COMPANY_NO)");

			db.update(sql.toString(), params);
			billProv.SQL_STATE = KEY.SQL_UPDATE;

		} else if (billProv.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("   UPDATE BM_BILL_PROV_EMP_ACC");
			sql.append("   SET ACC_NO = :ACC_NO,");
			sql.append("   EMP_NO = :EMP_NO,");
			sql.append("   BILLTYPEDTL_NO = :BILLTYPEDTL_NO,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE PROACC_NO = :PROACC_NO");

			db.update(sql.toString(), params);

		} else if (billProv.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM BM_BILL_PROV_EMP_ACC WHERE PROACC_NO = :PROACC_NO");
			db.update(sql.toString(), params);
		}

		return billProv;
	}

	@Override
	public BillEmployee saveBillEmp(BillEmployee billEmployee) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();
		params.put("BILLACC_NO", billEmployee.BILLACC_NO);
		params.put("EMP_NO", billEmployee.EMP_NO);
		params.put("ACC_NO", billEmployee.ACC_NO);
		params.put("BILLTYPEDTL_NO", billEmployee.BILLTYPEDTL_NO);
		params.put("PS_NODE_ID", billEmployee.PS_NODE_ID);
		params.put("SS_CREATOR", billEmployee.SS_CREATOR);
		params.put("SS_OG_NO", billEmployee.SS_OG_NO);
		params.put("COMPANY_NO", billEmployee.COMPANY_NO);
		params.put("SS_MODIFIER", billEmployee.SS_MODIFIER);

		StringBuilder sql3 = new StringBuilder();
		sql3.append("   SELECT COUNT(*) AS VALID FROM BM_BILL_EMP_ACC");
		sql3.append("   WHERE EMP_NO=:EMP_NO AND BILLTYPEDTL_NO=:BILLTYPEDTL_NO");
		Map<String, Object> parms3 = new HashMap<String, Object>();
		parms3.put("EMP_NO", billEmployee.EMP_NO);
		parms3.put("BILLTYPEDTL_NO", billEmployee.BILLTYPEDTL_NO);
		Map result = db.queryForMap(sql3.toString(), parms3);
		parms3.putAll(result);
		billEmployee.Valid = ParserUtils.getLong(result, "VALID").intValue();

		if (billEmployee.SQL_STATE == KEY.SQL_INSERT) {
			// Map<String, Object> params1 = new HashMap<>();

			if (billEmployee.Valid.equals(0)) {

				// billEmployee.BILLACC_NO = db.queryForObject(" SELECT
				// S_BM_BILL_EMP_ACC.NEXTVAL FROM DUAL ", params1, String.class);
				billEmployee.BILLACC_NO = String.valueOf(keyDao.getPk("BM_BILL_EMP_ACC"));
				params.put("BILLACC_NO", billEmployee.BILLACC_NO);
				sql.append("   INSERT INTO BM_BILL_EMP_ACC (BILLACC_NO,");
				sql.append("   ACC_NO,");
				sql.append("   EMP_NO,");
				sql.append("   BILLTYPEDTL_NO,");
				sql.append("   SS_CREATOR,");
				sql.append("   SS_CREATED_ON,");
				sql.append("   SS_OG_NO,");
				sql.append("   COMPANY_NO)");
				sql.append("   VALUES (:BILLACC_NO,");
				sql.append("   :ACC_NO,");
				sql.append("   :EMP_NO,");
				sql.append("   :BILLTYPEDTL_NO,");
				sql.append("   :SS_CREATOR,");
				sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
				sql.append("   :SS_OG_NO,");
				sql.append("   :COMPANY_NO)");
				billEmployee.MSG = "Data Saved";
				params.put("MSG", billEmployee.MSG);
				db.update(sql.toString(), params);
				billEmployee.SQL_STATE = KEY.SQL_UPDATE;
			} else {
				billEmployee.MSG = "Data is not valid";
				params.put("MSG", billEmployee.MSG);
			}

		} else if (billEmployee.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("   UPDATE BM_BILL_EMP_ACC");
			sql.append("   SET ACC_NO = :ACC_NO,");
			sql.append("   EMP_NO = :EMP_NO,");
			sql.append("   BILLTYPEDTL_NO = :BILLTYPEDTL_NO,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE BILLACC_NO = :BILLACC_NO");
			billEmployee.MSG = "Data Updated";
			params.put("MSG", billEmployee.MSG);
			db.update(sql.toString(), params);

		} else if (billEmployee.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM BM_BILL_EMP_ACC WHERE BILLACC_NO = :BILLACC_NO");
			db.update(sql.toString(), params);
		}

		return billEmployee;
	}

	@Override
	public AccountPolicy saveAccPolicy(AccountPolicy acctPolicy) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("BU_ACC_NO", acctPolicy.BU_ACC_NO);
		params.put("USER_NO", acctPolicy.USER_NO);
		params.put("SECURITY_ACTIVE", acctPolicy.SECURITY_ACTIVE);
		params.put("PS_NODE_ID", acctPolicy.PS_NODE_ID);
		params.put("SS_CREATOR", acctPolicy.SS_CREATOR);
		params.put("SS_OG_NO", acctPolicy.SS_OG_NO);
		params.put("COMPANY_NO", acctPolicy.COMPANY_NO);
		params.put("SS_MODIFIER", acctPolicy.SS_MODIFIER);
		params.put("PS_NODE_ID", acctPolicy.PS_NODE_ID);
		if (acctPolicy.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// acctPolicy.BU_ACC_NO = db.queryForObject(" SELECT S_AC_BU_ACC_POLICY.NEXTVAL
			// FROM DUAL ", params1, String.class);
			acctPolicy.BU_ACC_NO = String.valueOf(keyDao.getPk("AC_BU_ACC_POLICY"));
			params.put("BU_ACC_NO", acctPolicy.BU_ACC_NO);
			sql.append("  INSERT INTO AC_BU_ACC_POLICY (BU_ACC_NO,");
			sql.append("  USER_NO,");
			sql.append("  SECURITY_ACTIVE,");
			sql.append("  SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("  SS_OG_NO,");
			sql.append("  COMPANY_NO)");
			sql.append("  VALUES (:BU_ACC_NO,");
			sql.append("  :USER_NO,");
			sql.append("  :SECURITY_ACTIVE,");
			sql.append("  :SS_CREATOR,");

			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :COMPANY_NO)");

			db.update(sql.toString(), params);
			acctPolicy.SQL_STATE = KEY.SQL_UPDATE;

		} else if (acctPolicy.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("   UPDATE AC_BU_ACC_POLICY");
			sql.append("   SET USER_NO = :USER_NO,");
			sql.append("   SECURITY_ACTIVE = :SECURITY_ACTIVE,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE BU_ACC_NO = :BU_ACC_NO");
			db.update(sql.toString(), params);

		} else if (acctPolicy.SQL_STATE == KEY.SQL_DELETE) {

			// sql.append(" DELETE FROM AC_BU_ACC_POLICY WHERE BU_ACC_NO = :BU_ACC_NO");
			// db.update(sql.toString(), params);
		}
		AccountPolicy.BU_ACC_NUMBER = acctPolicy.BU_ACC_NO;
		return acctPolicy;
	}

	@Override
	public AccountPolicyDtl saveAccPolicyDtls(AccountPolicyDtl acctPolicyDtl) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("BU_ACC_DTL_NO", acctPolicyDtl.BU_ACC_DTL_NO);
		params.put("BU_ACC_NO", acctPolicyDtl.BU_ACC_NO);
		params.put("EMP_NAME_ID", acctPolicyDtl.EMP_NAME_ID);
		params.put("BU_NO", acctPolicyDtl.BU_NO);
		params.put("BU_NAME", acctPolicyDtl.BU_NAME);
		params.put("BU_NAME_ORG", acctPolicyDtl.BU_NAME_ORG);
		params.put("PS_NODE_ID", acctPolicyDtl.PS_NODE_ID);
		params.put("SS_CREATOR", acctPolicyDtl.SS_CREATOR);
		params.put("SS_OG_NO", acctPolicyDtl.SS_OG_NO);
		params.put("COMPANY_NO", acctPolicyDtl.COMPANY_NO);
		params.put("SS_MODIFIER", acctPolicyDtl.SS_MODIFIER);
		if (acctPolicyDtl.SQL_STATE == KEY.SQL_INSERT) {

			// Map<String, Object> params1 = new HashMap<>();
			// acctPolicyDtl.BU_ACC_DTL_NO = db.queryForObject(" SELECT
			// S_AC_BU_ACC_POLICY_DTL.NEXTVAL FROM DUAL ", params1, String.class);
			acctPolicyDtl.BU_ACC_DTL_NO = String.valueOf(keyDao.getPk("AC_BU_ACC_POLICY_DTL"));
			params.put("BU_ACC_DTL_NO", acctPolicyDtl.BU_ACC_DTL_NO);
			sql.append("   INSERT INTO AC_BU_ACC_POLICY_DTL (BU_ACC_DTL_NO,");
			sql.append("   BU_ACC_NO,");
			sql.append("   BU_NO,");
			sql.append("   SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("   SS_OG_NO,");
			sql.append("   COMPANY_NO)");
			sql.append("   VALUES (:BU_ACC_DTL_NO,");
			sql.append("   :BU_ACC_NO,");
			sql.append("   :BU_NO,");
			sql.append("   :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   :SS_OG_NO,");
			sql.append("   :COMPANY_NO)");

			db.update(sql.toString(), params);
			acctPolicyDtl.SQL_STATE = KEY.SQL_UPDATE;

		} else if (acctPolicyDtl.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("   UPDATE AC_BU_ACC_POLICY_DTL");
			sql.append("   SET BU_ACC_NO = :BU_ACC_NO,");
			sql.append("   BU_NO = :BU_NO,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			// sql.append(" SS_OG_NO = :SS_OG_NO,");
			// sql.append(" COMPANY_NO = :COMPANY_NO");
			sql.append("   WHERE BU_ACC_DTL_NO = :BU_ACC_DTL_NO");
			db.update(sql.toString(), params);

		} else if (acctPolicyDtl.SQL_STATE == KEY.SQL_DELETE) {
			sql.append(" DELETE FROM AC_BU_ACC_POLICY_DTL WHERE BU_ACC_DTL_NO = :BU_ACC_DTL_NO");
			db.update(sql.toString(), params);
		}

		return acctPolicyDtl;
	}

//    @Override
//    public void removePolicy(String buAccno) {
//        StringBuilder sql = new StringBuilder();
//        Map<String, Object> params = new HashMap<>();
//        sql.append(" DELETE FROM AC_BU_ACC_POLICY WHERE BU_ACC_NO = :BU_ACC_NO");
//
//        params.put("BU_ACC_NO", buAccno);
//        db.update(sql.toString(), params);
//    }
//
//    @Override
//    public void removePolicyDtls(String buAccno) {
//        StringBuilder sql = new StringBuilder();
//        Map<String, Object> params = new HashMap<>();
//        sql.append(" DELETE FROM AC_BU_ACC_POLICY_DTL WHERE BU_ACC_NO = :BU_ACC_NO");
//        params.put("BU_ACC_NO", buAccno);
//        db.update(sql.toString(), params);
//    }

	@Override
	@Transactional
	public String removePolicy(String buAccno) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> parms = new HashMap<>();
		sql = new StringBuilder();
		sql.append(" DELETE FROM AC_BU_ACC_POLICY_DTL WHERE BU_ACC_NO = :BU_ACC_NO");
		parms.put("BU_ACC_NO", buAccno);
		db.update(sql.toString(), parms);

		sql = new StringBuilder();
		sql.append(" DELETE FROM AC_BU_ACC_POLICY WHERE BU_ACC_NO = :BU_ACC_NO");
		parms.put("BU_ACC_NO", buAccno);
		db.update(sql.toString(), parms);
		return null;
		// return true;
	}

	@Override
	public VoucherReportConfig saveVoucherReportConfig(VoucherReportConfig vType) {

		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("VOUCHER_REPORT_CONFIG_NO", vType.VOUCHER_REPORT_CONFIG_NO);
		params.put("VOUCHER_REPORT_CONFIG_ID", vType.VOUCHER_REPORT_CONFIG_ID);
		params.put("VTYPE_NO", vType.VTYPE_NO);
		params.put("SIGN_HEAD", vType.SIGN_HEAD);
		params.put("SIGNTYPE_NO", vType.SIGNTYPE_NO);
		params.put("SHOW_DIGITAL_SIGN", vType.SHOW_DIGITAL_SIGN);
		params.put("SERIAL", vType.SERIAL);
		params.put("SHOW_NAME", vType.SHOW_NAME);
		params.put("SHOW_DATE", vType.SHOW_DATE);
		params.put("SIGN_TYPE", vType.SIGN_TYPE);

		params.put("PS_NODE_ID", vType.PS_NODE_ID);
		params.put("SS_CREATOR", vType.SS_CREATOR);
		params.put("SS_OG_NO", vType.SS_OG_NO);
		params.put("COMPANY_NO", vType.COMPANY_NO);
		params.put("SS_MODIFIER", vType.SS_MODIFIER);

		if (vType.SQL_STATE == KEY.SQL_INSERT) {

			vType.VOUCHER_REPORT_CONFIG_NO = String.valueOf(keyDao.getPk("AC_VOUCHER_REPORT_CONFIG"));
			vType.VOUCHER_REPORT_CONFIG_ID = vType.VOUCHER_REPORT_CONFIG_NO;
			params.put("VOUCHER_REPORT_CONFIG_NO", vType.VOUCHER_REPORT_CONFIG_NO);
			params.put("VOUCHER_REPORT_CONFIG_ID", vType.VOUCHER_REPORT_CONFIG_ID);
			sql.append("  INSERT INTO AC_VOUCHER_REPORT_CONFIG (VOUCHER_REPORT_CONFIG_NO,");
			sql.append("  VOUCHER_REPORT_CONFIG_ID,");
			sql.append("  VTYPE_NO,");
			sql.append("  SIGN_HEAD,");
			sql.append("  SIGNTYPE_NO,");
			sql.append("  SHOW_DIGITAL_SIGN,");
			sql.append("  SERIAL,");
			sql.append("  SHOW_NAME,");
			sql.append("  SHOW_DATE,");
			sql.append("  SS_CREATOR,");
			sql.append("   SS_CREATED_ON,");
			sql.append("  SS_OG_NO,");
			sql.append("  COMPANY_NO)");
			sql.append("  VALUES (:VOUCHER_REPORT_CONFIG_NO,");
			sql.append("  :VOUCHER_REPORT_CONFIG_ID,");
			sql.append("  :VTYPE_NO,");
			sql.append("  :SIGN_HEAD,");
			sql.append("  :SIGNTYPE_NO,");
			sql.append("  :SHOW_DIGITAL_SIGN,");
			sql.append("  :SERIAL,");
			sql.append("  :SHOW_NAME,");
			sql.append("  :SHOW_DATE ,");
			sql.append("  :SS_CREATOR,");
			sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("  :SS_OG_NO,");
			sql.append("  :COMPANY_NO)");

			db.update(sql.toString(), params);
			vType.SQL_STATE = KEY.SQL_UPDATE;

		} else if (vType.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("  UPDATE AC_VOUCHER_REPORT_CONFIG SET");
			sql.append("  VTYPE_NO = :VTYPE_NO,");
			sql.append("  SIGN_HEAD = :SIGN_HEAD,");
			sql.append("  SIGNTYPE_NO = :SIGNTYPE_NO,");
			sql.append("  SHOW_DIGITAL_SIGN = :SHOW_DIGITAL_SIGN,");
			sql.append("  SERIAL = :SERIAL,");
			sql.append("  SHOW_NAME = :SHOW_NAME,");
			sql.append("  SHOW_DATE = :SHOW_DATE,");

			sql.append("  SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
			sql.append("  WHERE VOUCHER_REPORT_CONFIG_NO = :VOUCHER_REPORT_CONFIG_NO");
			db.update(sql.toString(), params);
		} else if (vType.SQL_STATE == KEY.SQL_DELETE) {

			sql.append(
					" DELETE FROM AC_VOUCHER_REPORT_CONFIG WHERE VOUCHER_REPORT_CONFIG_NO = :VOUCHER_REPORT_CONFIG_NO");
			db.update(sql.toString(), params);
		}

		return vType;
	}

}
