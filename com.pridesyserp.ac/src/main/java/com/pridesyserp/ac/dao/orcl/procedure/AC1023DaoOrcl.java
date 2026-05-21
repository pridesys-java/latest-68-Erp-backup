/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1023Dao;
import com.pridesyserp.ac.model.BillChkDtl;
import com.pridesyserp.ac.model.CheckRegister;
import com.pridesyserp.ac.model.CheckStat;
import com.pridesyserp.ac.model.ChequeAuth;
import com.pridesyserp.ac.model.ChequePrint;
import com.pridesyserp.ac.model.MoneyCheckPay;
import com.pridesyserp.ac.model.ServiceCheckPay;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;

import java.sql.Date;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1023DaoOrcl implements AC1023Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;
        @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1023DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    @Transactional
    public Map createCheque(String finalsSettlementType, Date settlementDate, Long voidVoucher,Long vNo,
            Long vTypeNo, Long chekNo,String chekBookId, String disChecked, String status,Long voidFlag,
            Double sumAmt,Long manualFlag, Double exchangRate,
            Long activeStat, Long costNo, Long baNo,  Long sigEmpNo, Long curNo, String chkStatNo,
            Date chkDate, Double chkAmt, Date preparedDate, String desc, Long chkCompany, Long payToaccnoChk,
             Long payToaAmountChk, String glPost) {
        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1023_CREATE_CHEQUE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_FINAL_SETTLEMENT_TYPE", finalsSettlementType, Types.VARCHAR)
                .addValue("P_FINAL_SETTLEMENT_DATE", settlementDate, Types.DATE)
                .addValue("P_VOID_VOUCHER", 0, Types.BIGINT)
                .addValue("P_V_NO", vNo, Types.BIGINT)
                .addValue("P_VOUCHERTYPE_NO", vTypeNo, Types.BIGINT)
                .addValue("P_CHECK_NO", chekNo, Types.BIGINT)
                .addValue("P_CHECKBOOK_ID", chekBookId, Types.VARCHAR)                
                .addValue("P_DIS_CHECKID", disChecked, Types.VARCHAR)
                .addValue("P_STATUS", status, Types.VARCHAR)
                .addValue("P_VOID_FLG", voidFlag, Types.BIGINT)
                .addValue("P_SUM_AMT", sumAmt, Types.DOUBLE)
                .addValue("P_MANUAL_FLG", manualFlag, Types.BIGINT)
                .addValue("P_EXCHANGE_RATE", exchangRate, Types.DOUBLE)
                .addValue("P_ACTIVE_STAT", activeStat, Types.BIGINT)
                .addValue("P_COST_NO", costNo, Types.BIGINT)    
                .addValue("P_BA_NO", baNo, Types.BIGINT)
                .addValue("P_SIGNATORY_EMP_NO", sigEmpNo, Types.BIGINT)
                .addValue("P_CUR_NO", curNo, Types.BIGINT)
                .addValue("P_CHECK_STAT_NO", chkStatNo, Types.VARCHAR)
                .addValue("P_CHECK_DATE", chkDate, Types.DATE)
                .addValue("P_CHECK_AMT", chkAmt, Types.DOUBLE)
                .addValue("P_PREPARE_DATE", preparedDate, Types.DATE)
                .addValue("P_DESCR", desc, Types.VARCHAR)
                .addValue("P_CHEQUE_COMPANY_NO", chkCompany, Types.BIGINT)
                .addValue("P_PAY_TO_ACC_CHK", payToaccnoChk, Types.BIGINT)
                .addValue("P_TTL_AMOUNT_CHK", payToaAmountChk, Types.BIGINT)
                .addValue("P_GL_POST", glPost, Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("P_MGS", null, Types.VARCHAR);

        Map<String, Object> result = call.execute(in);
        return result;
    }

    @Override
    public CheckRegister saveCheckRegisters(CheckRegister chkRegister) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("REGISTER_NO", chkRegister.REGISTER_NO);
        params.put("COST_NO", chkRegister.COST_NO);
        params.put("CHECK_NO", chkRegister.CHECK_NO);
        params.put("PAY_TO_ACC_NO", chkRegister.PAY_TO_ACC_NO);
        params.put("CHECK_AMT", chkRegister.CHECK_AMT);
        params.put("PAY_TO_NAME", chkRegister.PAY_TO_NAME);
        params.put("DESCR", chkRegister.DESCR);
        params.put("BA_NO", chkRegister.BA_NO);
        params.put("BA_NAME", chkRegister.BA_NAME);
        params.put("COST_NAME", chkRegister.COST_NAME);
        params.put("DR_CR", chkRegister.DR_CR);
        params.put("DR", chkRegister.DR);
        params.put("CR", chkRegister.CR);
        
        params.put("BASE_AMOUNT_DR", chkRegister.BASE_AMOUNT_DR);
        params.put("BASE_AMOUNT_CR", chkRegister.BASE_AMOUNT_CR);
        
        params.put("SS_CREATOR", chkRegister.SS_CREATOR);
        params.put("SS_OG_NO", chkRegister.SS_OG_NO);
        params.put("SS_CREATOR", chkRegister.SS_CREATOR);
        params.put("SS_OG_NO", chkRegister.SS_OG_NO);
        params.put("SS_MODIFIER", chkRegister.SS_MODIFIER);
        params.put("COMPANY_NO", chkRegister.COMPANY_NO);

        if (chkRegister.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            // Map<String, Object> params1 = new HashMap<>();
            //  chkRegister.REGISTER_NO = db.queryForObject(" SELECT S_AC_CHECK_REGISTER.NEXTVAL  FROM DUAL ", params1, String.class);
            chkRegister.REGISTER_NO = String.valueOf(keyDao.getPk("AC_CHECK_REGISTER"));
            params.put("REGISTER_NO", chkRegister.REGISTER_NO);
            sql.append("   INSERT INTO AC_CHECK_REGISTER (");
            sql.append("   REGISTER_NO,");
            sql.append("   PAY_TO_ACC_NO,");
            sql.append("   COST_NO,");
            sql.append("   CHECK_AMT,");
            sql.append("   PAY_TO_NAME,");
            sql.append("   DESCR,");
            sql.append("   DR_CR,");
            sql.append("   BA_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   CHECK_NO,");
            sql.append("   COMPANY_NO )");
            sql.append("   VALUES ( :REGISTER_NO,");
            sql.append("   :PAY_TO_ACC_NO,");
            sql.append("   :COST_NO,");
            sql.append("   :CHECK_AMT,");
            sql.append("   :PAY_TO_NAME,");
            sql.append("   :DESCR,");
            sql.append("   :DR_CR,");
            sql.append("   :BA_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :CHECK_NO,");
            sql.append("   :COMPANY_NO )");

            db.update(sql.toString(), params);
            chkRegister.SQL_STATE = KEY.SQL_UPDATE;

        } else if (chkRegister.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_CHECK_REGISTER SET ");
            sql.append("   PAY_TO_ACC_NO=:PAY_TO_ACC_NO,");
            sql.append("   COST_NO = :COST_NO,");
            sql.append("   CHECK_AMT = :CHECK_AMT,");
            sql.append("   PAY_TO_NAME = :PAY_TO_NAME,");
            sql.append("   DESCR = :DESCR,");
            sql.append("   DR_CR = :DR_CR,");
            sql.append("   BA_NO = :BA_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            //sql.append("   SS_OG_NO = :SS_OG_NO,");
            sql.append("   CHECK_NO = :CHECK_NO");
            // sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE REGISTER_NO = :REGISTER_NO");
            db.update(sql.toString(), params);

        } else if (chkRegister.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_CHECK_REGISTER WHERE REGISTER_NO = :REGISTER_NO");
            db.update(sql.toString(), params);
        }
        return chkRegister;
    }

    @Override
    public CheckStat saveCheckStats(CheckStat checkStat) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("CHECK_STAT_NO", checkStat.CHECK_STAT_NO);
        params.put("STATUS", checkStat.STATUS);
        params.put("SS_CREATOR", checkStat.SS_CREATOR);
        params.put("SS_OG_NO", checkStat.SS_OG_NO);
        params.put("SS_CREATOR", checkStat.SS_CREATOR);
        params.put("SS_OG_NO", checkStat.SS_OG_NO);
        params.put("SS_MODIFIER", checkStat.SS_MODIFIER);
        params.put("COMPANY_NO", checkStat.COMPANY_NO);

        if (checkStat.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            // Map<String, Object> params1 = new HashMap<>();
            //  checkStat.CHECK_STAT_NO = db.queryForObject(" SELECT S_AC_CHECK_STAT.NEXTVAL  FROM DUAL ", params1, String.class);
            checkStat.CHECK_STAT_NO = String.valueOf(keyDao.getPk("AC_CHECK_STAT"));
            params.put("CHECK_STAT_NO", checkStat.CHECK_STAT_NO);
            sql.append("    INSERT INTO AC_CHECK_STAT (");
            sql.append("    CHECK_STAT_NO,");
            sql.append("    STATUS,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO )");
            sql.append("    VALUES ( :CHECK_STAT_NO,");
            sql.append("    :STATUS,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO )");

            db.update(sql.toString(), params);
            checkStat.SQL_STATE = KEY.SQL_UPDATE;

        } else if (checkStat.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_CHECK_STAT ");
            sql.append("   SET STATUS = :STATUS,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            // sql.append("   SS_OG_NO = :SS_OG_NO,");
            //sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE CHECK_STAT_NO = :CHECK_STAT_NO");
            db.update(sql.toString(), params);

        } else if (checkStat.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_CHECK_STAT WHERE CHECK_STAT_NO = :CHECK_STAT_NO");
            db.update(sql.toString(), params);
        }
        return checkStat;
    }

    @Override
    public ChequeAuth saveChequeAuths(ChequeAuth chequeAuth) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("CHEQUE_AUTHO_NO", chequeAuth.CHEQUE_AUTHO_NO);
        params.put("EMP_NO", chequeAuth.EMP_NO);
        params.put("SS_CREATOR", chequeAuth.SS_CREATOR);
        params.put("SS_OG_NO", chequeAuth.SS_OG_NO);
        params.put("SS_CREATOR", chequeAuth.SS_CREATOR);
        params.put("SS_OG_NO", chequeAuth.SS_OG_NO);
        params.put("SS_MODIFIER", chequeAuth.SS_MODIFIER);
        params.put("COMPANY_NO", chequeAuth.COMPANY_NO);

        if (chequeAuth.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            //  Map<String, Object> params1 = new HashMap<>();
            //  chequeAuth.CHEQUE_AUTHO_NO = db.queryForObject(" SELECT S_SA_CHEQUE_AUTH.NEXTVAL  FROM DUAL ", params1, String.class);
            chequeAuth.CHEQUE_AUTHO_NO = String.valueOf(keyDao.getPk("SA_CHEQUE_AUTH"));
            params.put("CHEQUE_AUTHO_NO", chequeAuth.CHEQUE_AUTHO_NO);
            sql.append("   INSERT INTO SA_CHEQUE_AUTH (");
            sql.append("   CHEQUE_AUTHO_NO,");
            sql.append("   EMP_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO");
            sql.append("   )");
            sql.append("   VALUES ( :CHEQUE_AUTHO_NO,");
            sql.append("   :EMP_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), params);
            chequeAuth.SQL_STATE = KEY.SQL_UPDATE;

        } else if (chequeAuth.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE SA_CHEQUE_AUTH SET");
            sql.append("    EMP_NO = :EMP_NO,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("    SS_OG_NO = :SS_OG_NO,");
            // sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE CHEQUE_AUTHO_NO = :CHEQUE_AUTHO_NO");
            db.update(sql.toString(), params);

        } else if (chequeAuth.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SA_CHEQUE_AUTH WHERE CHEQUE_AUTHO_NO = :CHEQUE_AUTHO_NO");
            db.update(sql.toString(), params);
        }
        return chequeAuth;
    }

    @Override
    @Transactional
    public Map preUpdating(Date glPostDate, Long vNo) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_ACCOUNTS").withFunctionName("f_gl_checking");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_glpostdt", glPostDate, Types.DATE)
                .addValue("p_module", "AC", Types.VARCHAR)
                .addValue("p_vno", vNo, Types.BIGINT)
                .addValue("p_ck_type", "E", Types.VARCHAR);
        Map result = call.execute(in);
        return result;
    }

    @Override
    @Transactional
    public Map getOpeningBlance(Date stDate, Date endDate, Long accNo) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withFunctionName("F_op_bal");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_stdt", stDate, Types.DATE)
                .addValue("p_enddt", endDate, Types.DATE)
                .addValue("p_acc_NO", accNo, Types.BIGINT);
        Map result = call.execute(in);
        return result;
    }

    @Override
    public ChequePrint saveChequePrint(ChequePrint data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("CHEQUE_NO", data.CHEQUE_NO);
        params.put("PAY_TO", data.PAY_TO);
        params.put("AMOUNT", data.AMOUNT);
        params.put("CHEQUE_DATE", data.CHEQUE_DATE);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            data.CHEQUE_NO = String.valueOf(keyDao.getPk("AC_CHEQUE_PRINT"));
            params.put("CHEQUE_NO", data.CHEQUE_NO);
            sql.append("    INSERT INTO AC_CHEQUE_PRINT (");
            sql.append("    CHEQUE_NO,");
            sql.append("    PAY_TO,");
            sql.append("    AMOUNT,");
            sql.append("    CHEQUE_DATE )");
            sql.append("    VALUES ( :CHEQUE_NO,");
            sql.append("    :PAY_TO,");
            sql.append("    :AMOUNT,");
            sql.append("    :CHEQUE_DATE )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;

        }
        return data;
    }

    @Override
    public BillChkDtl saveBillChkDtl(BillChkDtl data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BILL_CKECKDTL_NO", data.BILL_CKECKDTL_NO);
        params.put("CHECK_NO", data.CHECK_NO);
        params.put("BILL_NO", data.BILL_NO);
        params.put("LC_TYPE", data.LC_TYPE);
        params.put("LC_DATE", data.LC_DATE);
        params.put("IMPORT_NO", data.IMPORT_NO);
        params.put("SUPPINVOICE_NO", data.SUPPINVOICE_NO);
        params.put("PI_NO", data.PI_NO);

        params.put("INVOICE_VALUE", data.INVOICE_VALUE);
        params.put("ACCEPTANCE_VALUE", data.ACCEPTANCE_VALUE);
        params.put("PAY_AMT", data.PAY_AMT);
        params.put("EXCHANGE_RATE", data.EXCHANGE_RATE);

        params.put("CUR_NO", data.CUR_NO);
        params.put("REF_NO", data.REF_NO);
        params.put("COMPANY_NO", data.COMPANY_NO);
        params.put("SUPPLIER_NO", data.SUPPLIER_NO);

        params.put("COST_NO", data.COST_NO);
        params.put("BBLC_NO", data.BBLC_NO);
        params.put("DEDUCTION", data.DEDUCTION);
        params.put("AUDITED_VALUE", data.AUDITED_VALUE);
        
        params.put("SUPPLIER_NAME", data.SUPPLIER_NAME);
        params.put("COST_NAME", data.COST_NAME);
        params.put("DOC_NO", data.DOC_NO);
        params.put("DUE_AMT", data.DUE_AMT);
        params.put("TOTAL_PAY", data.TOTAL_PAY);

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.BILL_CKECKDTL_NO = db.queryForObject(" SELECT S_IN_BILL_CKECKDTL.NEXTVAL  FROM DUAL ", params1, String.class);

            params.put("BILL_CKECKDTL_NO", data.BILL_CKECKDTL_NO);
            sql.append("    INSERT INTO IN_BILL_CKECKDTL (");
            sql.append("    BILL_CKECKDTL_NO,");
            sql.append("    CHECK_NO,");
            sql.append("    BILL_NO,");
            sql.append("    LC_TYPE,");
            sql.append("    LC_DATE,");
            sql.append("    IMPORT_NO,");
            sql.append("    SUPPINVOICE_NO,");
            sql.append("    PI_NO,");
            sql.append("    INVOICE_VALUE,");
            sql.append("    ACCEPTANCE_VALUE,");
            sql.append("    PAY_AMT,");
            sql.append("    EXCHANGE_RATE,");
            sql.append("    CUR_NO,");
            sql.append("    REF_NO,");
            sql.append("    COMPANY_NO,");
            sql.append("    SUPPLIER_NO,");
            sql.append("    COST_NO,");
            sql.append("    BBLC_NO,");
            sql.append("    DEDUCTION,");
            sql.append("    AUDITED_VALUE,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :BILL_CKECKDTL_NO,");
            sql.append("    :CHECK_NO,");
            sql.append("    :BILL_NO,");
            sql.append("    :LC_TYPE,");
            sql.append("    :LC_DATE,");
            sql.append("    :IMPORT_NO,");
            sql.append("    :SUPPINVOICE_NO,");
            sql.append("    :PI_NO,");
            sql.append("    :INVOICE_VALUE,");
            sql.append("    :ACCEPTANCE_VALUE,");
            sql.append("    :PAY_AMT,");
            sql.append("    :EXCHANGE_RATE,");
            sql.append("    :CUR_NO,");
            sql.append("    :REF_NO,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :SUPPLIER_NO,");
            sql.append("    :COST_NO,");
            sql.append("    :BBLC_NO,");
            sql.append("    :DEDUCTION,");
            sql.append("    :AUDITED_VALUE,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE IN_BILL_CKECKDTL SET ");
            sql.append("    CHECK_NO = :CHECK_NO,");
            sql.append("    BILL_NO = :BILL_NO,");
            sql.append("    LC_TYPE = :LC_TYPE,");
            sql.append("    LC_DATE = :LC_DATE,");
            sql.append("    IMPORT_NO = :IMPORT_NO,");
            sql.append("    SUPPINVOICE_NO = :SUPPINVOICE_NO,");
            sql.append("    PI_NO = :PI_NO,");
            sql.append("    INVOICE_VALUE = :INVOICE_VALUE,");
            sql.append("    ACCEPTANCE_VALUE = :ACCEPTANCE_VALUE,");        
            sql.append("    EXCHANGE_RATE = :EXCHANGE_RATE,");
            sql.append("    CUR_NO = :CUR_NO,");
            sql.append("    REF_NO = :REF_NO,");
            sql.append("    COMPANY_NO = :COMPANY_NO,");
            sql.append("    SUPPLIER_NO = :SUPPLIER_NO,");
            sql.append("    COST_NO = :COST_NO,");
            sql.append("    BBLC_NO = :BBLC_NO,");
            sql.append("    DEDUCTION = :DEDUCTION,");
            sql.append("    AUDITED_VALUE = :AUDITED_VALUE,");

            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            // sql.append("    SS_CREATED_ON = :SS_CREATED_ON,");
            //sql.append("    SS_OG_NO = :SS_OG_NO");
            sql.append("    WHERE BILL_CKECKDTL_NO = :BILL_CKECKDTL_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM IN_BILL_CKECKDTL WHERE BILL_CKECKDTL_NO = :BILL_CKECKDTL_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
    @Override
    public Map processPostVoucher(CheckRegister master) {

        Map<String, Object> param = new HashMap();
        param.put("P_FINAL_SETTLEMENT_TYPE", master.FINAL_SETTLEMENT_TYPE);
        param.put("P_FINAL_SETTLEMENT_DATE", master.FINAL_SETTLEMENT_DATE);
        param.put("P_VOUCHERTYPE_NO", master.VOUCHERTYPE_NO);
        param.put("P_CHECK_NO", master.CHECK_NO );
        param.put("P_CHECKBOOK_ID", master.CHECKBOOK_ID);
        param.put("P_DIS_CHECKID", master.DIS_CHECKID);
        param.put("P_VOID_FLG", master.VOID_FLG);
       
        param.put("P_MANUAL_FLG", master.MANUAL_FLG);
        param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
         param.put("P_ACTIVE_STAT", master.ACTIVE_STAT);
       param.put("P_COST_NO", master.COST_NO);
       param.put("P_BA_NO", master.BA_NO);
         param.put("P_CUR_NO", master.CUR_NO);
       param.put("P_CUR_NAME", master.CUR_NAME);
       param.put("P_CHECK_STAT_NO", master.CHECK_STAT_NO);
        param.put("P_CHECK_DATE", master.CHECK_DATE);
        param.put("P_CHECK_AMT", master.CHECK_AMT);
        param.put("P_PREPARE_DATE", master.PREPARE_DATE);
        param.put("P_DESCR", master.DESCR);
        param.put("P_PAY_TO_ACC_NO", master.PAY_TO_ACC_NO);
        param.put("P_PAY_TO_NAME", master.PAY_TO_NAME);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_POST", master.GL_POST);     
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_AC1023_CHEQUE_VOUCHER_POST", param);
        return result;

    }
    
    
     @Override
    public Map procCreateCheque(CheckRegister master) {

         Map<String, Object> param = new HashMap();
         param.put("P_FINAL_SETTLEMENT_TYPE", master.FINAL_SETTLEMENT_TYPE);
         param.put("P_FINAL_SETTLEMENT_DATE", master.FINAL_SETTLEMENT_DATE);
         param.put("P_VOID_VOUCHER", master.VOID_VOUCHER);
         param.put("P_V_NO", master.V_NO);
        param.put("P_VOUCHERTYPE_NO", master.VOUCHERTYPE_NO);
        
        param.put("P_CHECK_NO", master.CHECK_NO );
        param.put("P_CHECKBOOK_ID", master.CHECKBOOK_ID);
        param.put("P_DIS_CHECKID", master.DIS_CHECKID);
        param.put("P_STATUS", master.STATUS );
        
        param.put("P_VOID_FLG", master.VOID_FLG);
        param.put("P_SUM_AMT", master.SUM_AMT);       
        param.put("P_MANUAL_FLG", master.MANUAL_FLG);
        param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
        param.put("P_ACTIVE_STAT", master.ACTIVE_STAT);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_BA_NO", master.BA_NO);
        param.put("P_SIGNATORY_EMP_NO", master.SIGNATORY_EMP_NO);
         param.put("P_CUR_NO", master.CUR_NO);
         param.put("P_CHECK_STAT_NO", master.CHECK_STAT_NO);
        param.put("P_CHECK_DATE", master.CHECK_DATE);
        param.put("P_CHECK_AMT", master.CHECK_AMT);
        param.put("P_PREPARE_DATE", master.PREPARE_DATE);
         param.put("P_DESCR", master.DESCR);
         param.put("CHEQUE_COMPANY_NO", master.CHEQUE_COMPANY_NO);
         param.put("P_PAY_TO_ACC_CHK", master.PAY_TO_ACC_CHK);
         param.put("P_TTL_AMOUNT_CHK", master.TTL_AMOUNT_CHK);
         param.put("P_GL_POST", master.GL_POST);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_AC1023_CREATE_CHEQUE", param);
        return result;

    }
    
    
     @Override
    @Transactional
    public Map postVoucher(String finalsSettlementType, Date settlementDate,  Long vTypeNo, Long chekNo,String chekBookId, String disChecked, Long voidFlag,
            Long manualFlag, Double exchangRate, Long activeStat, Long costNo, Long baNo,  Long curNo,String curName, String chkStatNo,
            Date chkDate, Double chkAmt, Date preparedDate, String desc, Long payToaccno,String payToName, Date postDate,String chkStatus, String glPost) {
        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1023_CHEQUE_VOUCHER_POST");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_FINAL_SETTLEMENT_TYPE", finalsSettlementType, Types.VARCHAR)
                .addValue("P_FINAL_SETTLEMENT_DATE", settlementDate, Types.DATE)       
                .addValue("P_VOUCHERTYPE_NO", vTypeNo, Types.BIGINT)
                .addValue("P_CHECK_NO", chekNo, Types.BIGINT)
                .addValue("P_CHECKBOOK_ID", chekBookId, Types.VARCHAR)                
                .addValue("P_DIS_CHECKID", disChecked, Types.VARCHAR)                
                .addValue("P_VOID_FLG", voidFlag, Types.BIGINT)                
                .addValue("P_MANUAL_FLG", manualFlag, Types.BIGINT)
                .addValue("P_EXCHANGE_RATE", exchangRate, Types.DOUBLE)
                .addValue("P_ACTIVE_STAT", activeStat, Types.BIGINT)
                .addValue("P_COST_NO", costNo, Types.BIGINT)    
                .addValue("P_BA_NO", baNo, Types.BIGINT)               
                .addValue("P_CUR_NO", curNo, Types.BIGINT)
                .addValue("P_CUR_NAME", curName, Types.VARCHAR)                
                .addValue("P_CHECK_STAT_NO", chkStatNo, Types.VARCHAR)                
                .addValue("P_CHECK_DATE", chkDate, Types.DATE)                
                .addValue("P_CHECK_AMT", chkAmt, Types.DOUBLE)
                .addValue("P_PREPARE_DATE", preparedDate, Types.DATE)                
                .addValue("P_DESCR", desc, Types.VARCHAR)                
                .addValue("P_PAY_TO_ACC_NO", payToaccno, Types.BIGINT)
                .addValue("P_PAY_TO_NAME", payToName, Types.VARCHAR)                
               .addValue("P_POST_DATE", postDate, Types.DATE) 
                .addValue("P_CHECK_STATUS", chkStatus, Types.VARCHAR)   
                .addValue("P_GL_POST", glPost, Types.BIGINT)
                
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("P_MGS", null, Types.VARCHAR);

        Map<String, Object> result = call.execute(in);
        return result;
    }
    
    
     @Override
    public MoneyCheckPay saveMoneyCheckPay(MoneyCheckPay data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("MONEYCHECKPAY_NO", data.MONEYCHECKPAY_NO);
        params.put("CHECK_NO", data.CHECK_NO );
        params.put("SCHEDULE_NO", data.SCHEDULE_NO );
        params.put("SUPPLIER_NO", data.SUPPLIER_NO );
        params.put("COST_NO", data.COST_NO);
        params.put("PAY_AMT", data.PAY_AMT);
        params.put("SUPPLIER_NAME", data.SUPPLIER_NAME);
        params.put("COST_NAME", data.COST_NAME);  
        
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            data.MONEYCHECKPAY_NO = (keyDao.getPk("AC_MONEYCHECKPAY"));
          
            params.put("MONEYCHECKPAY_NO", data.MONEYCHECKPAY_NO);          
            sql.append("  INSERT INTO AC_MONEYCHECKPAY (MONEYCHECKPAY_NO,");
            sql.append("  CHECK_NO,");
            sql.append("  SCHEDULE_NO,");
            sql.append("  SUPPLIER_NO,");
            sql.append("  COST_NO,");
            sql.append("  PAY_AMT,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:MONEYCHECKPAY_NO,");
            sql.append("  :CHECK_NO,");
            sql.append("  :SCHEDULE_NO,");
            sql.append("  :SUPPLIER_NO,");
            sql.append("  :COST_NO,");
            sql.append("  :PAY_AMT,");
            sql.append("  :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;

        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("  UPDATE AC_MONEYCHECKPAY");
            sql.append("  CHECK_NO = :CHECK_NO,");
            sql.append("  SCHEDULE_NO = :SCHEDULE_NO,");
            sql.append("  SUPPLIER_NO = :SUPPLIER_NO,");
            sql.append("  COST_NO = :COST_NO,");
            sql.append("  PAY_AMT = :PAY_AMT,");          

            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("  WHERE MONEYCHECKPAY_NO = :MONEYCHECKPAY_NO");
            db.update(sql.toString(), params);
        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_MONEYCHECKPAY WHERE MONEYCHECKPAY_NO = :MONEYCHECKPAY_NO");
            db.update(sql.toString(), params);
        }

        return data;
    }

    
     @Override
    public ServiceCheckPay saveServiceCheckPay(ServiceCheckPay data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("SERVICECHECKPAY_NO", data.SERVICECHECKPAY_NO);
        params.put("CHECK_NO", data.CHECK_NO );
        params.put("BILL_NO", data.BILL_NO );
        params.put("LC_TYPE", data.LC_TYPE );
        params.put("LC_DATE", data.LC_DATE);
        params.put("IMPORT_NO", data.IMPORT_NO);
        params.put("SUPPDOC_NO", data.SUPPDOC_NO);
        params.put("SUPPINVOICE_NO", data.SUPPINVOICE_NO);        
        params.put("SUPPLIER_NO", data.SUPPLIER_NO );
        params.put("COST_NO", data.COST_NO );
        params.put("PI_NO", data.PI_NO);
        params.put("V_NO", data.V_NO);
        params.put("INVOICE_VALUE", data.INVOICE_VALUE);
        params.put("ACCEPTANCE_VALUE", data.ACCEPTANCE_VALUE);   
        
        params.put("PAY_AMT", data.PAY_AMT);      
        params.put("EXCHANGE_RATE", data.EXCHANGE_RATE);      
        params.put("CUR_NO", data.CUR_NO); 
        params.put("BBLC_NO", data.BBLC_NO);  
        params.put("DEDUCTION", data.DEDUCTION);  

        params.put("AUDITED_VALUE", data.AUDITED_VALUE);  
        params.put("REF_NO", data.REF_NO);  
        
        params.put("SUPPDOC_ID", data.SUPPDOC_ID);  
        params.put("SUPPINVOICE_ID", data.SUPPINVOICE_ID);  
        params.put("SUPPLIER_NAME", data.SUPPLIER_NAME);  
        params.put("ITEM_TYPE", data.ITEM_TYPE);  
        
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);
        
        if (data.SQL_STATE == KEY.SQL_INSERT) {

            data.SERVICECHECKPAY_NO = (keyDao.getPk("AC_SERVICECHECKPAY"));
          
            params.put("SERVICECHECKPAY_NO", data.SERVICECHECKPAY_NO);          
            sql.append("  INSERT INTO AC_SERVICECHECKPAY (SERVICECHECKPAY_NO,");
            sql.append("  CHECK_NO,");
            sql.append("  BILL_NO,");
            sql.append("  LC_TYPE,");
            sql.append("  LC_DATE,");
            sql.append("  IMPORT_NO,");
            sql.append("  SUPPDOC_NO,");
            sql.append("  SUPPINVOICE_NO,");
            sql.append("  SUPPLIER_NO,");
            sql.append("  COST_NO,");
            sql.append("  PI_NO,");            
            sql.append("  V_NO,");
            sql.append("  INVOICE_VALUE,");
            sql.append("  ACCEPTANCE_VALUE,");
            sql.append("  PAY_AMT,");
            sql.append("  EXCHANGE_RATE,");
            sql.append("  CUR_NO,");
            sql.append("  BBLC_NO,");
            sql.append("  DEDUCTION,");
            sql.append("  REF_NO,");
          
            
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:SERVICECHECKPAY_NO,");
             sql.append("  :CHECK_NO,");
            sql.append("  :BILL_NO,");
            sql.append("  :LC_TYPE,");
            sql.append("  :LC_DATE,");
            sql.append("  :IMPORT_NO,");
            sql.append("  :SUPPDOC_NO,");
            sql.append("  :SUPPINVOICE_NO,");
            sql.append("  :SUPPLIER_NO,");
            sql.append("  :COST_NO,");
            sql.append("  :PI_NO,");            
            sql.append("  :V_NO,");
            sql.append("  :INVOICE_VALUE,");
            sql.append("  :ACCEPTANCE_VALUE,");
            sql.append("  :PAY_AMT,");
            sql.append("  :EXCHANGE_RATE,");
            sql.append("  :CUR_NO,");
            sql.append("  :BBLC_NO,");
            sql.append("  :DEDUCTION,");
            sql.append("  :REF_NO,");
            sql.append("  :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;

        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("  UPDATE AC_SERVICECHECKPAY");
            sql.append(" CHECK_NO= :CHECK_NO,");
            sql.append("  BILL_NO=:BILL_NO,");
            sql.append(" LC_TYPE= :LC_TYPE,");
            sql.append(" LC_DATE= :LC_DATE,");
            sql.append(" IMPORT_NO= :IMPORT_NO,");
            sql.append(" SUPPDOC_NO= :SUPPDOC_NO,");
            sql.append(" SUPPINVOICE_NO= :SUPPINVOICE_NO,");
            sql.append(" SUPPLIER_NO= :SUPPLIER_NO,");
            sql.append(" COST_NO= :COST_NO,");
            sql.append(" PI_NO= :PI_NO,");            
            sql.append(" V_NO= :V_NO,");
            sql.append(" INVOICE_VALUE= :INVOICE_VALUE,");
            sql.append(" ACCEPTANCE_VALUE= :ACCEPTANCE_VALUE,");
            sql.append(" PAY_AMT= :PAY_AMT,");
            sql.append(" EXCHANGE_RATE= :EXCHANGE_RATE,");
            sql.append(" CUR_NO= :CUR_NO,");
            sql.append(" BBLC_NO= :BBLC_NO,");
            sql.append(" DEDUCTION= :DEDUCTION,");
            sql.append(" REF_NO= :REF_NO,");       

            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append("  WHERE SERVICECHECKPAY_NO = :SERVICECHECKPAY_NO");
            db.update(sql.toString(), params);
        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_SERVICECHECKPAY WHERE SERVICECHECKPAY_NO = :SERVICECHECKPAY_NO");
            db.update(sql.toString(), params);
        }

        return data;
    }


}
