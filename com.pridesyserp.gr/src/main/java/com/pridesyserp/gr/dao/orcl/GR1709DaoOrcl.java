/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1709Dao;
import java.util.Calendar;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class GR1709DaoOrcl implements GR1709Dao {

    private static Logger logger = LoggerFactory.getLogger(GR2702DaoOrcl.class);

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    private KeyDao keyDao;

    @Autowired
    public GR1709DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public int one_colorMultiplePart(Map<String,Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_PLAN_DASHBOard.p_one_split_multiple_color(:P_USER_NO,:P_SEWINGPLAN_NO,:P_COMPANY_NO,:P_NO_OF_COLOR,:P_SEWINGPLANDTL_NO ,:P_CUT_QTY)} ";

            db.update(sql, params);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int setPlanHaltGrantDtlMethod(Map<String,Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_PLAN_DASHBOARD.P_PLAN_HALT_GRANT_DTL(:P_USER_NO,:P_SEWINGPLAN_NO)} ";

            db.update(sql, params);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int setPlanHaltRevokeDtlMethod(Map<String,Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_PLAN_DASHBOARD.P_PLAN_HALT_REVOKE_DTL(:P_USER_NO,:P_SEWINGPLAN_NO)} ";

            db.update(sql, params);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int learningCurveSmvInsert(Map<String,Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder(); 
        try {
            sql.append("{call K_GR_PLAN_DASHBOard.P_LEARNING_CURVE_SMV_INSERT(:P_FORM_SMV, :P_TO_SMV, :P_PLANMETHOD_NO, :P_SL_NO, :G_COMPANY_NO, :G_USER_NO )}");
            spRepo.callProcedure("K_GR_PLAN_DASHBOard", "P_LEARNING_CURVE_SMV_INSERT", params, true);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int learningCurveSmvUpdate(Map<String,Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder(); 
        try {
//            sql.append("{call K_GR_PLAN_DASHBOard.P_LEARNING_CURVE_SMV_UPDATE(:P_FORM_SMV,:P_TO_SMV, :P_PLANMETHOD_NO, :P_SL_NO, :G_COMPANY_NO,:G_USER_NO)}");
            spRepo.callProcedure("K_GR_PLAN_DASHBOard", "P_LEARNING_CURVE_SMV_UPDATE", params, true);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int learningCurveSmvDelete(Map<String,Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder(); 
        try {
//            sql.append("{call K_GR_PLAN_DASHBOard.P_LEARNING_CURVE_SMV_DELETE(P_PLANMETHOD_SMV_NO NUMBER, G_COMPANY_NO NUMBER, G_USER_NO NUMBER)}");
            spRepo.callProcedure("K_GR_PLAN_DASHBOard", "P_LEARNING_CURVE_SMV_DELETE", params, true);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

//    @Override
//    public BillPaymentDtlDto saveBillPaymentDtl(BillPaymentDtlDto billPaymentDtl) {
//        StringBuilder sql = new StringBuilder();
//        Map<String, Object> params = new HashMap<>();
//
//        params.put("BILL_PAYDTLNO", billPaymentDtl.BILL_PAYDTLNO);
//        params.put("BILL_PAYNO", billPaymentDtl.BILL_PAYNO);
//        params.put("LC_TYPE", billPaymentDtl.LC_TYPE);
//        params.put("LC_DATE", billPaymentDtl.LC_DATE);
//        params.put("IMPORT_NO", billPaymentDtl.IMPORT_NO);
//        params.put("SUPPINVOICE_NO", billPaymentDtl.SUPPINVOICE_NO);
//        params.put("PI_NO", billPaymentDtl.PI_NO);
//        params.put("INVOICE_VALUE", billPaymentDtl.INVOICE_VALUE);
//
//        params.put("ACCEPTANCE_VALUE", billPaymentDtl.ACCEPTANCE_VALUE);
//        params.put("PAY_AMT", billPaymentDtl.PAY_AMT);
//        params.put("EXCHANGE_RATE", billPaymentDtl.EXCHANGE_RATE);
//        params.put("CUR_NO", billPaymentDtl.CUR_NO);
//        params.put("REF_NO", billPaymentDtl.REF_NO);
//        params.put("SUPPLIER_NO", billPaymentDtl.SUPPLIER_NO);
//        params.put("BILL_NO", billPaymentDtl.BILL_NO);
//        params.put("COST_NO", billPaymentDtl.COST_NO);
//
//        params.put("BBLC_NO", billPaymentDtl.BBLC_NO);
//        params.put("DEDUCTION", billPaymentDtl.DEDUCTION);
//        params.put("AUDITED_VALUE", billPaymentDtl.AUDITED_VALUE);
//
//        // // @Transient
//        params.put("SUPPLIER_NAME", billPaymentDtl.SUPPLIER_NAME);
//        params.put("DOCUMTNE_ID", billPaymentDtl.DOCUMTNE_ID);
//        params.put("CUR_NAME", billPaymentDtl.CUR_NAME);
//        params.put("DOC_NO", billPaymentDtl.DOC_NO);
//
//        params.put("SUPPINVOICE_ID", billPaymentDtl.SUPPINVOICE_ID);
//        params.put("SUPPDOC_ID", billPaymentDtl.SUPPDOC_ID);
//        params.put("BBLC_ID", billPaymentDtl.BBLC_ID);
//        params.put("ITEM_TYPE", billPaymentDtl.ITEM_TYPE);
//
//        params.put("DOC_ID", billPaymentDtl.DOC_ID);
//        params.put("INVOICE_NO", billPaymentDtl.INVOICE_NO);
//        params.put("ACCEPTANCE_VALUE_BASE", billPaymentDtl.ACCEPTANCE_VALUE_BASE);
//        params.put("WO_ID", billPaymentDtl.WO_ID);
//
//        params.put("COST_NAME", billPaymentDtl.COST_NAME);
//        params.put("ACC_NO", billPaymentDtl.ACC_NO);
//        params.put("Bill_VALUE_BASE", billPaymentDtl.Bill_VALUE_BASE);
//
//        params.put("SS_CREATED_ON", billPaymentDtl.SS_CREATED_ON);
//        params.put("SS_OG_NO", billPaymentDtl.SS_OG_NO);
//        params.put("SS_MODIFIER", billPaymentDtl.SS_MODIFIER);
//        params.put("SS_MODIFIED_ON", billPaymentDtl.SS_MODIFIED_ON);
//        params.put("SS_CREATOR", billPaymentDtl.SS_CREATOR);
//        params.put("COMPANY_NO", billPaymentDtl.COMPANY_NO);
//        params.put("PS_NODE_ID", billPaymentDtl.PS_NODE_ID);
//
//        if (billPaymentDtl.SQL_STATE == KEY.SQL_INSERT) {
//
//            // sequence generate
//            Map<String, Object> params1 = new HashMap<>();
//            billPaymentDtl.BILL_PAYDTLNO = db.queryForObject(" SELECT S_IN_BILL_PAYMENTDTL.NEXTVAL  FROM DUAL ", params1, Long.class);
//            params.put("BILL_PAYDTLNO", billPaymentDtl.BILL_PAYDTLNO);
//            sql.append("  INSERT INTO IN_BILL_PAYMENTDTL (BILL_PAYDTLNO,");
//            sql.append("  BILL_PAYNO,");
//            sql.append("  LC_TYPE,");
//            sql.append("  LC_DATE,");
//            sql.append("  IMPORT_NO,");
//            sql.append("  SUPPINVOICE_NO,");
//            sql.append("  PI_NO,");
//            sql.append("  INVOICE_VALUE,");
//            sql.append("  ACCEPTANCE_VALUE,");
//            sql.append("  PAY_AMT,");
//            sql.append("  EXCHANGE_RATE,");
//            sql.append("  CUR_NO,");
//            sql.append("  REF_NO,");
//            sql.append("  SUPPLIER_NO,");
//            sql.append("  BILL_NO,");
//            sql.append("  COST_NO,");
//            sql.append("  BBLC_NO,");
//            sql.append("  DEDUCTION,");
//            sql.append("  AUDITED_VALUE,");
//
//            sql.append("  SS_CREATOR,");
//            sql.append("  SS_CREATED_ON,");
//            sql.append("  SS_OG_NO,");
//            sql.append("  COMPANY_NO)");
//            sql.append("  VALUES (:BILL_PAYDTLNO,");
//            sql.append("  :BILL_PAYNO,");
//            sql.append("  :LC_TYPE,");
//            sql.append("  :LC_DATE,");
//            sql.append("  :IMPORT_NO,");
//            sql.append("  :SUPPINVOICE_NO,");
//            sql.append("  :PI_NO,");
//            sql.append("  :INVOICE_VALUE,");
//            sql.append("  :ACCEPTANCE_VALUE,");
//            sql.append("  :PAY_AMT,");
//            sql.append("  :EXCHANGE_RATE,");
//            sql.append("  :CUR_NO,");
//            sql.append("  :REF_NO,");
//            sql.append("  :SUPPLIER_NO,");
//            sql.append("  :BILL_NO,");
//            sql.append("  :COST_NO,");
//            sql.append("  :BBLC_NO,");
//            sql.append("  :DEDUCTION,");
//            sql.append("  :AUDITED_VALUE,");
//            sql.append("  :SS_CREATOR,");
//            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
//            sql.append("  :SS_OG_NO,");
//            sql.append("  :COMPANY_NO)");
//
//            db.update(sql.toString(), params);
//            billPaymentDtl.SQL_STATE = KEY.SQL_UPDATE;
//
//        } else if (billPaymentDtl.SQL_STATE == KEY.SQL_UPDATE) {
//
//            sql.append(" UPDATE IN_BILL_PAYMENTDTL");
//            sql.append(" SET LC_TYPE = :LC_TYPE,");
//            sql.append("  LC_DATE=:LC_DATE,");
//            sql.append("  IMPORT_NO=:IMPORT_NO,");
//            sql.append(" SUPPINVOICE_NO= :SUPPINVOICE_NO,");
//            sql.append(" PI_NO= :PI_NO,");
//            sql.append("  INVOICE_VALUE=:INVOICE_VALUE,");
//            sql.append(" ACCEPTANCE_VALUE= :ACCEPTANCE_VALUE,");
//            sql.append(" PAY_AMT= :PAY_AMT,");
//            sql.append(" EXCHANGE_RATE= :EXCHANGE_RATE,");
//            sql.append("  CUR_NO=:CUR_NO,");
//            sql.append("  REF_NO=:REF_NO,");
//            sql.append("  SUPPLIER_NO=:SUPPLIER_NO,");
//            sql.append(" BILL_NO= :BILL_NO,");
//            sql.append("  COST_NO=:COST_NO,");
//            sql.append("  BBLC_NO=:BBLC_NO,");
//            sql.append("  DEDUCTION=:DEDUCTION,");
//            sql.append(" AUDITED_VALUE= :AUDITED_VALUE,");
//
//            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
//            sql.append(" SS_MODIFIER = :SS_MODIFIER");
//
//            sql.append(" WHERE BILL_PAYDTLNO = :BILL_PAYDTLNO");
//            db.update(sql.toString(), params);
//        } else if (billPaymentDtl.SQL_STATE == KEY.SQL_DELETE) {
//
//            sql.append(" DELETE FROM IN_BILL_PAYMENTDTL WHERE BILL_PAYDTLNO = :BILL_PAYDTLNO");
//            db.update(sql.toString(), params);
//        }
//
//        return billPaymentDtl;
//
//    }
//
//    @Override
//    public BillPaymentdistDto saveBillPaymentdist(BillPaymentdistDto billPaymeniDist) {
//        StringBuilder sql = new StringBuilder();
//        Map<String, Object> params = new HashMap<>();
//
//        params.put("BILL_PAYDISTNO", billPaymeniDist.BILL_PAYDISTNO);
//        params.put("TRAN_DATE", billPaymeniDist.TRAN_DATE);
//        params.put("BILL_PAYNO", billPaymeniDist.BILL_PAYNO);
//        params.put("DR_CR_TYPE", billPaymeniDist.DR_CR_TYPE);
//        params.put("ACC_NO", billPaymeniDist.ACC_NO);
//        params.put("DR", billPaymeniDist.DR);
//        params.put("CR", billPaymeniDist.CR);
//        params.put("DESCR", billPaymeniDist.DESCR);
//        params.put("EXCHANGE_RATE", billPaymeniDist.EXCHANGE_RATE);
//        params.put("COST_NO", billPaymeniDist.COST_NO);
//        params.put("BA_NO", billPaymeniDist.BA_NO);
//        params.put("CHEQUE_NO", billPaymeniDist.CHEQUE_NO);
//        params.put("CHEQUE_DATE", billPaymeniDist.CHEQUE_DATE);
//        params.put("BANK_NAME", billPaymeniDist.BANK_NAME);
//        params.put("BANK_ACCNO", billPaymeniDist.BANK_ACCNO);
//
//        params.put("CHK_REC_NO", billPaymeniDist.CHK_REC_NO);
//        params.put("CHK_REC_DATE", billPaymeniDist.CHK_REC_DATE);
//        params.put("CHK_DEP_DATE", billPaymeniDist.CHK_DEP_DATE);
//        params.put("CHK_VOID_DATE", billPaymeniDist.CHK_VOID_DATE);
//        params.put("CHK_DESCRIPTION", billPaymeniDist.CHK_DESCRIPTION);
//        params.put("CURRENCY_NO", billPaymeniDist.CURRENCY_NO);
//
//        // // @Transient
//        params.put("ACC_NAME", billPaymeniDist.ACC_NAME);
//        params.put("CR_EX", billPaymeniDist.CR_EX);
//        params.put("DR_EX", billPaymeniDist.DR_EX);
//        params.put("BA_NAME", billPaymeniDist.BA_NAME);
//        params.put("COST_NAME", billPaymeniDist.COST_NAME);
//        params.put("C_NAME", billPaymeniDist.C_NAME);
//
//        params.put("SS_CREATED_ON", billPaymeniDist.SS_CREATED_ON);
//        params.put("SS_OG_NO", billPaymeniDist.SS_OG_NO);
//        params.put("SS_MODIFIER", billPaymeniDist.SS_MODIFIER);
//        params.put("SS_MODIFIED_ON", billPaymeniDist.SS_MODIFIED_ON);
//        params.put("SS_CREATOR", billPaymeniDist.SS_CREATOR);
//        params.put("COMPANY_NO", billPaymeniDist.COMPANY_NO);
//        params.put("PS_NODE_ID", billPaymeniDist.PS_NODE_ID);
//
//        if (billPaymeniDist.SQL_STATE == KEY.SQL_INSERT) {
//
//            // sequence generate
//            Map<String, Object> params1 = new HashMap<>();
//            billPaymeniDist.BILL_PAYDISTNO = db.queryForObject(" SELECT S_IN_BILL_PAYMENTDIST.NEXTVAL  FROM DUAL ", params1, Long.class);
//            params.put("BILL_PAYDISTNO", billPaymeniDist.BILL_PAYDISTNO);
//            sql.append("  INSERT INTO IN_BILL_PAYMENTDIST (BILL_PAYDISTNO,");
//            sql.append("  TRAN_DATE,");
//            sql.append("  BILL_PAYNO,");
//            sql.append("  DR_CR_TYPE,");
//            sql.append("  ACC_NO,");
//            sql.append("  DR,");
//            sql.append("  CR,");
//            sql.append("  DESCR,");
//            sql.append("  CURRENCY_NO,");
//            sql.append("  EXCHANGE_RATE,");
//            sql.append("  COST_NO,");
//            sql.append("  BA_NO,");
//            sql.append("  CHEQUE_NO,");
//            sql.append("  CHEQUE_DATE,");
//            sql.append("  BANK_NAME,");
//            sql.append("  BANK_ACCNO,");
//            sql.append("  CHK_REC_NO,");
//            sql.append("  CHK_REC_DATE,");
//            sql.append("  CHK_DEP_DATE,");
//            sql.append("  CHK_VOID_DATE,");
//            sql.append("  CHK_DESCRIPTION,");
//
//            sql.append("  SS_CREATOR,");
//            sql.append("  SS_CREATED_ON,");
//            sql.append("  SS_OG_NO,");
//            sql.append("  COMPANY_NO)");
//            sql.append("  VALUES (:BILL_PAYDISTNO,");
//            sql.append("  :TRAN_DATE,");
//            sql.append("  :BILL_PAYNO,");
//            sql.append("  :DR_CR_TYPE,");
//            sql.append("  :ACC_NO,");
//            sql.append("  :DR,");
//            sql.append("  :CR,");
//            sql.append("  :DESCR,");
//            sql.append("  :CURRENCY_NO,");
//            sql.append("  :EXCHANGE_RATE,");
//            sql.append("  :COST_NO,");
//            sql.append("  :BA_NO,");
//            sql.append("  :CHEQUE_NO,");
//            sql.append("  :CHEQUE_DATE,");
//            sql.append("  :BANK_NAME,");
//            sql.append("  :BANK_ACCNO,");
//            sql.append("  :CHK_REC_NO,");
//            sql.append("  :CHK_REC_DATE,");
//            sql.append("  :CHK_DEP_DATE,");
//            sql.append("  :CHK_VOID_DATE,");
//            sql.append("  :CHK_DESCRIPTION,");
//            sql.append("  :SS_CREATOR,");
//            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
//            sql.append("  :SS_OG_NO,");
//            sql.append("  :COMPANY_NO)");
//
//            db.update(sql.toString(), params);
//            billPaymeniDist.SQL_STATE = KEY.SQL_UPDATE;
//
//        } else if (billPaymeniDist.SQL_STATE == KEY.SQL_UPDATE) {
//
//            sql.append(" UPDATE IN_BILL_PAYMENTDIST");
//            sql.append(" SET TRAN_DATE = :TRAN_DATE,");
//            sql.append("  BILL_PAYNO=:BILL_PAYNO,");
//            sql.append(" DR_CR_TYPE= :DR_CR_TYPE,");
//            sql.append(" ACC_NO= :ACC_NO,");
//            sql.append("  DR=:DR,");
//            sql.append(" CR= :CR,");
//            sql.append("  DESCR=:DESCR,");
//            sql.append("  CURRENCY_NO=:CURRENCY_NO,");
//            sql.append(" EXCHANGE_RATE= :EXCHANGE_RATE,");
//            sql.append("  COST_NO=:COST_NO,");
//            sql.append(" BA_NO= :BA_NO,");
//            sql.append(" CHEQUE_NO= :CHEQUE_NO,");
//            sql.append("  CHEQUE_DATE=:CHEQUE_DATE,");
//            sql.append("  BANK_NAME=:BANK_NAME,");
//            sql.append(" BANK_ACCNO= :BANK_ACCNO,");
//            sql.append(" CHK_REC_NO= :CHK_REC_NO,");
//            sql.append("  CHK_REC_DATE=:CHK_REC_DATE,");
//            sql.append("  CHK_DEP_DATE=:CHK_DEP_DATE,");
//            sql.append("  CHK_VOID_DATE=:CHK_VOID_DATE,");
//            sql.append("  CHK_DESCRIPTION=:CHK_DESCRIPTION,");
//
//            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
//            sql.append(" SS_MODIFIER = :SS_MODIFIER");
//            sql.append(" WHERE BILL_PAYDISTNO = :BILL_PAYDISTNO");
//
//            db.update(sql.toString(), params);
//        } else if (billPaymeniDist.SQL_STATE == KEY.SQL_DELETE) {
//
//            sql.append(" DELETE FROM IN_BILL_PAYMENTDIST WHERE BILL_PAYDISTNO = :BILL_PAYDISTNO");
//            db.update(sql.toString(), params);
//        }
//
//        return billPaymeniDist;
//
//    }
//
//    @Override
//    public Boolean removeBill(Long billPayNo) {
//        StringBuilder sql = new StringBuilder();
//        Map<String, Object> parms = new HashMap<>();
//
//        sql = new StringBuilder();
//        sql.append(" DELETE FROM  IN_BILL_PAYMENTDTL  WHERE BILL_PAYNO=:BILL_PAYNO");
//        parms.put("BILL_PAYNO", billPayNo);
//        db.update(sql.toString(), parms);
//
//        sql = new StringBuilder();
//        sql.append(" DELETE FROM  IN_BILL_PAYMENT  WHERE BILL_PAYNO=:BILL_PAYNO");
//        parms.put("BILL_PAYNO", billPayNo);
//        db.update(sql.toString(), parms);
//
//        return true;
//    }
//    
//    @Override
//    public Map savePostVoucher(BillPaymentDto master) {
//
//        Map<String, Object> param = new HashMap();
//        param.put("P_BILL_PAYNO", master.BILL_PAYNO);
//        param.put("P_POST_DATE", master.POST_DATE);
//        param.put("P_GL_CHECK", master.GL_CHECK);
//        
//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
//
//        Map result = spRepo.callProcedure(null, "PS_GR1028_POST_VOUCHER", param);
//        return result;
//
//    }
//    
//    @Override
//    public Map saveVoucher(BillPaymentDto master) {
//
//        Map<String, Object> param = new HashMap();
//        param.put("P_BILL_PAYNO", master.BILL_PAYNO);
//        param.put("P_POST_DATE", master.POST_DATE);
//        param.put("P_GL_CHECK", master.GL_CHECK);
//
//        param.put("G_COMPANY_NO", auth.getCompanyNo());
//        param.put("G_USER_NO", auth.getUserNo());
//
//        Map result = spRepo.callProcedure(null, "PS_GR1030_POST_VOUCHER", param);
//        return result;
//
//    }
}
//IN_BILL_PAYMENT
//IN_BILL_PAYMENTDIST
    //IN_BILL_PAYMENTDTL
