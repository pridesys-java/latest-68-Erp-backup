/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1028Dao;
import com.pridesyserp.gr.dto.BillPaymentDtlDto;
import com.pridesyserp.gr.dto.BillPaymentDto;
import com.pridesyserp.gr.dto.BillPaymentdistDto;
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
public class GR1028DaoOrcl implements GR1028Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    private KeyDao keyDao;

    @Autowired
    public GR1028DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public BillPaymentDto saveBillPayment(BillPaymentDto billPayment) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BILL_PAYNO", billPayment.BILL_PAYNO);
        params.put("BILL_PAYID", billPayment.BILL_PAYID);
        params.put("PAY_DATE", billPayment.PAY_DATE);
        params.put("DESCR", billPayment.DESCR);
        params.put("V_NO", billPayment.V_NO);
        params.put("PAY_VTYPE_NO", billPayment.PAY_VTYPE_NO);
        params.put("GL_POSTDATE", billPayment.GL_POSTDATE);
        params.put("PAYMENT_FORM", billPayment.PAYMENT_FORM);

        // // @Transient
        params.put("TYPE_NAME", billPayment.TYPE_NAME);
        params.put("SUPPLIER_NAME", billPayment.SUPPLIER_NAME);
        params.put("PRDATE", billPayment.PRDATE);
        params.put("TRN_LIST", billPayment.TRN_LIST);

        params.put("POST_DATE", billPayment.POST_DATE);
        params.put("GL_CHECK", billPayment.GL_CHECK);
        params.put("VOUCHER_OPTION", billPayment.VOUCHER_OPTION);
        params.put("V_ID", billPayment.V_ID);

        params.put("SS_CREATED_ON", billPayment.SS_CREATED_ON);
        params.put("SS_OG_NO", billPayment.SS_OG_NO);
        params.put("SS_MODIFIER", billPayment.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", billPayment.SS_MODIFIED_ON);
        params.put("SS_CREATOR", billPayment.SS_CREATOR);
        params.put("COMPANY_NO", billPayment.COMPANY_NO);
        params.put("PS_NODE_ID", billPayment.PS_NODE_ID);

        if (billPayment.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            //  billPayment.BILL_PAYNO = db.queryForObject(" SELECT S_IN_BILL_PAYMENT.NEXTVAL  FROM DUAL ", params1, Long.class);
            //  params.put("BILL_PAYNO", billPayment.BILL_PAYNO);
            //  billPayment.BILL_PAYID = String.valueOf(keyDao.getId("IN_BILL_PAYMENT", "BILL_PAYID", null));
            //  params.put("BILL_PAYID", billPayment.BILL_PAYID);
            sql.append("  INSERT INTO IN_BILL_PAYMENT (BILL_PAYNO,");
            sql.append("  BILL_PAYID,");
            sql.append("  PAY_DATE,");
            sql.append("  DESCR,");
            sql.append("  V_NO,");
            // sql.append("  GL_POSTDATE,");
            sql.append("  PAYMENT_FORM,");
            sql.append("  PAY_VTYPE_NO,");

            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:BILL_PAYNO,");
            sql.append("  :BILL_PAYID,");
            sql.append("  :PAY_DATE,");
            sql.append("  :DESCR,");
            sql.append("  :V_NO,");
            // sql.append("  :GL_POSTDATE,");
            sql.append("  :PAYMENT_FORM,");
            sql.append("  :PAY_VTYPE_NO,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            billPayment.SQL_STATE = KEY.SQL_UPDATE;

        } else if (billPayment.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE IN_BILL_PAYMENT");
            sql.append(" SET PAY_DATE = :PAY_DATE,");
            sql.append(" DESCR = :DESCR,");
            sql.append(" V_NO = :V_NO,");
            //  sql.append(" GL_POSTDATE = :GL_POSTDATE,");
            sql.append(" PAYMENT_FORM  = :PAYMENT_FORM ,");
            sql.append(" PAY_VTYPE_NO = :PAY_VTYPE_NO,");

            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            //   sql.append(" SS_COMPANY_NO = :SS_COMPANY_NO");
            sql.append(" WHERE BILL_PAYNO = :BILL_PAYNO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        } else if (billPayment.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM IN_BILL_PAYMENT WHERE BILL_PAYNO = :BILL_PAYNO");
            db.update(sql.toString(), params);
        }

        return billPayment;

    }

    @Override
    public BillPaymentDtlDto saveBillPaymentDtl(BillPaymentDtlDto billPaymentDtl) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BILL_PAYDTLNO", billPaymentDtl.BILL_PAYDTLNO);
        params.put("BILL_PAYNO", billPaymentDtl.BILL_PAYNO);
        params.put("LC_TYPE", billPaymentDtl.LC_TYPE);
        params.put("LC_DATE", billPaymentDtl.LC_DATE);
        params.put("IMPORT_NO", billPaymentDtl.IMPORT_NO);
        params.put("SUPPINVOICE_NO", billPaymentDtl.SUPPINVOICE_NO);
        params.put("PI_NO", billPaymentDtl.PI_NO);
        params.put("INVOICE_VALUE", billPaymentDtl.INVOICE_VALUE);

        params.put("ACCEPTANCE_VALUE", billPaymentDtl.ACCEPTANCE_VALUE);
        params.put("PAY_AMT", billPaymentDtl.PAY_AMT);
        params.put("EXCHANGE_RATE", billPaymentDtl.EXCHANGE_RATE);
        params.put("CUR_NO", billPaymentDtl.CUR_NO);
        params.put("REF_NO", billPaymentDtl.REF_NO);
        params.put("SUPPLIER_NO", billPaymentDtl.SUPPLIER_NO);
        params.put("BILL_NO", billPaymentDtl.BILL_NO);
        params.put("COST_NO", billPaymentDtl.COST_NO);

        params.put("BBLC_NO", billPaymentDtl.BBLC_NO);
        params.put("DEDUCTION", billPaymentDtl.DEDUCTION);
        params.put("AUDITED_VALUE", billPaymentDtl.AUDITED_VALUE);

        // // @Transient
        params.put("SUPPLIER_NAME", billPaymentDtl.SUPPLIER_NAME);
        params.put("DOCUMTNE_ID", billPaymentDtl.DOCUMTNE_ID);
        params.put("CUR_NAME", billPaymentDtl.CUR_NAME);
        params.put("DOC_NO", billPaymentDtl.DOC_NO);

        params.put("SUPPINVOICE_ID", billPaymentDtl.SUPPINVOICE_ID);
        params.put("SUPPDOC_ID", billPaymentDtl.SUPPDOC_ID);
        params.put("BBLC_ID", billPaymentDtl.BBLC_ID);
        params.put("ITEM_TYPE", billPaymentDtl.ITEM_TYPE);

        params.put("DOC_ID", billPaymentDtl.DOC_ID);
        params.put("INVOICE_NO", billPaymentDtl.INVOICE_NO);
        params.put("ACCEPTANCE_VALUE_BASE", billPaymentDtl.ACCEPTANCE_VALUE_BASE);
        params.put("WO_ID", billPaymentDtl.WO_ID);

        params.put("COST_NAME", billPaymentDtl.COST_NAME);
        params.put("ACC_NO", billPaymentDtl.ACC_NO);
        params.put("Bill_VALUE_BASE", billPaymentDtl.Bill_VALUE_BASE);

        params.put("SS_CREATED_ON", billPaymentDtl.SS_CREATED_ON);
        params.put("SS_OG_NO", billPaymentDtl.SS_OG_NO);
        params.put("SS_MODIFIER", billPaymentDtl.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", billPaymentDtl.SS_MODIFIED_ON);
        params.put("SS_CREATOR", billPaymentDtl.SS_CREATOR);
        params.put("COMPANY_NO", billPaymentDtl.COMPANY_NO);
        params.put("PS_NODE_ID", billPaymentDtl.PS_NODE_ID);

        if (billPaymentDtl.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            billPaymentDtl.BILL_PAYDTLNO = db.queryForObject(" SELECT S_IN_BILL_PAYMENTDTL.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("BILL_PAYDTLNO", billPaymentDtl.BILL_PAYDTLNO);
            sql.append("  INSERT INTO IN_BILL_PAYMENTDTL (BILL_PAYDTLNO,");
            sql.append("  BILL_PAYNO,");
            sql.append("  LC_TYPE,");
            sql.append("  LC_DATE,");
            sql.append("  IMPORT_NO,");
            sql.append("  SUPPINVOICE_NO,");
            sql.append("  PI_NO,");
            sql.append("  INVOICE_VALUE,");
            sql.append("  ACCEPTANCE_VALUE,");
            sql.append("  PAY_AMT,");
            sql.append("  EXCHANGE_RATE,");
            sql.append("  CUR_NO,");
            sql.append("  REF_NO,");
            sql.append("  SUPPLIER_NO,");
            sql.append("  BILL_NO,");
            sql.append("  COST_NO,");
            sql.append("  BBLC_NO,");
            sql.append("  DEDUCTION,");
            sql.append("  AUDITED_VALUE,");

            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:BILL_PAYDTLNO,");
            sql.append("  :BILL_PAYNO,");
            sql.append("  :LC_TYPE,");
            sql.append("  :LC_DATE,");
            sql.append("  :IMPORT_NO,");
            sql.append("  :SUPPINVOICE_NO,");
            sql.append("  :PI_NO,");
            sql.append("  :INVOICE_VALUE,");
            sql.append("  :ACCEPTANCE_VALUE,");
            sql.append("  :PAY_AMT,");
            sql.append("  :EXCHANGE_RATE,");
            sql.append("  :CUR_NO,");
            sql.append("  :REF_NO,");
            sql.append("  :SUPPLIER_NO,");
            sql.append("  :BILL_NO,");
            sql.append("  :COST_NO,");
            sql.append("  :BBLC_NO,");
            sql.append("  :DEDUCTION,");
            sql.append("  :AUDITED_VALUE,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            billPaymentDtl.SQL_STATE = KEY.SQL_UPDATE;

        } else if (billPaymentDtl.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE IN_BILL_PAYMENTDTL");
            sql.append(" SET LC_TYPE = :LC_TYPE,");
            sql.append("  LC_DATE=:LC_DATE,");
            sql.append("  IMPORT_NO=:IMPORT_NO,");
            sql.append(" SUPPINVOICE_NO= :SUPPINVOICE_NO,");
            sql.append(" PI_NO= :PI_NO,");
            sql.append("  INVOICE_VALUE=:INVOICE_VALUE,");
            sql.append(" ACCEPTANCE_VALUE= :ACCEPTANCE_VALUE,");
            sql.append(" PAY_AMT= :PAY_AMT,");
            sql.append(" EXCHANGE_RATE= :EXCHANGE_RATE,");
            sql.append("  CUR_NO=:CUR_NO,");
            sql.append("  REF_NO=:REF_NO,");
            sql.append("  SUPPLIER_NO=:SUPPLIER_NO,");
            sql.append(" BILL_NO= :BILL_NO,");
            sql.append("  COST_NO=:COST_NO,");
            sql.append("  BBLC_NO=:BBLC_NO,");
            sql.append("  DEDUCTION=:DEDUCTION,");
            sql.append(" AUDITED_VALUE= :AUDITED_VALUE,");

            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");

            sql.append(" WHERE BILL_PAYDTLNO = :BILL_PAYDTLNO");
            db.update(sql.toString(), params);
        } else if (billPaymentDtl.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM IN_BILL_PAYMENTDTL WHERE BILL_PAYDTLNO = :BILL_PAYDTLNO");
            db.update(sql.toString(), params);
        }

        return billPaymentDtl;

    }

    @Override
    public BillPaymentdistDto saveBillPaymentdist(BillPaymentdistDto billPaymeniDist) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BILL_PAYDISTNO", billPaymeniDist.BILL_PAYDISTNO);
        params.put("TRAN_DATE", billPaymeniDist.TRAN_DATE);
        params.put("BILL_PAYNO", billPaymeniDist.BILL_PAYNO);
        params.put("DR_CR_TYPE", billPaymeniDist.DR_CR_TYPE);
        params.put("ACC_NO", billPaymeniDist.ACC_NO);
        params.put("DR", billPaymeniDist.DR);
        params.put("CR", billPaymeniDist.CR);
        params.put("DESCR", billPaymeniDist.DESCR);
        params.put("EXCHANGE_RATE", billPaymeniDist.EXCHANGE_RATE);
        params.put("COST_NO", billPaymeniDist.COST_NO);
        params.put("BA_NO", billPaymeniDist.BA_NO);
        params.put("CHEQUE_NO", billPaymeniDist.CHEQUE_NO);
        params.put("CHEQUE_DATE", billPaymeniDist.CHEQUE_DATE);
        params.put("BANK_NAME", billPaymeniDist.BANK_NAME);
        params.put("BANK_ACCNO", billPaymeniDist.BANK_ACCNO);

        params.put("CHK_REC_NO", billPaymeniDist.CHK_REC_NO);
        params.put("CHK_REC_DATE", billPaymeniDist.CHK_REC_DATE);
        params.put("CHK_DEP_DATE", billPaymeniDist.CHK_DEP_DATE);
        params.put("CHK_VOID_DATE", billPaymeniDist.CHK_VOID_DATE);
        params.put("CHK_DESCRIPTION", billPaymeniDist.CHK_DESCRIPTION);
        params.put("CURRENCY_NO", billPaymeniDist.CURRENCY_NO);

        // // @Transient
        params.put("ACC_NAME", billPaymeniDist.ACC_NAME);
        params.put("CR_EX", billPaymeniDist.CR_EX);
        params.put("DR_EX", billPaymeniDist.DR_EX);
        params.put("BA_NAME", billPaymeniDist.BA_NAME);
        params.put("COST_NAME", billPaymeniDist.COST_NAME);
        params.put("C_NAME", billPaymeniDist.C_NAME);

        params.put("SS_CREATED_ON", billPaymeniDist.SS_CREATED_ON);
        params.put("SS_OG_NO", billPaymeniDist.SS_OG_NO);
        params.put("SS_MODIFIER", billPaymeniDist.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", billPaymeniDist.SS_MODIFIED_ON);
        params.put("SS_CREATOR", billPaymeniDist.SS_CREATOR);
        params.put("COMPANY_NO", billPaymeniDist.COMPANY_NO);
        params.put("PS_NODE_ID", billPaymeniDist.PS_NODE_ID);

        if (billPaymeniDist.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            billPaymeniDist.BILL_PAYDISTNO = db.queryForObject(" SELECT S_IN_BILL_PAYMENTDIST.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("BILL_PAYDISTNO", billPaymeniDist.BILL_PAYDISTNO);
            sql.append("  INSERT INTO IN_BILL_PAYMENTDIST (BILL_PAYDISTNO,");
            sql.append("  TRAN_DATE,");
            sql.append("  BILL_PAYNO,");
            sql.append("  DR_CR_TYPE,");
            sql.append("  ACC_NO,");
            sql.append("  DR,");
            sql.append("  CR,");
            sql.append("  DESCR,");
            sql.append("  CURRENCY_NO,");
            sql.append("  EXCHANGE_RATE,");
            sql.append("  COST_NO,");
            sql.append("  BA_NO,");
            sql.append("  CHEQUE_NO,");
            sql.append("  CHEQUE_DATE,");
            sql.append("  BANK_NAME,");
            sql.append("  BANK_ACCNO,");
            sql.append("  CHK_REC_NO,");
            sql.append("  CHK_REC_DATE,");
            sql.append("  CHK_DEP_DATE,");
            sql.append("  CHK_VOID_DATE,");
            sql.append("  CHK_DESCRIPTION,");

            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:BILL_PAYDISTNO,");
            sql.append("  :TRAN_DATE,");
            sql.append("  :BILL_PAYNO,");
            sql.append("  :DR_CR_TYPE,");
            sql.append("  :ACC_NO,");
            sql.append("  :DR,");
            sql.append("  :CR,");
            sql.append("  :DESCR,");
            sql.append("  :CURRENCY_NO,");
            sql.append("  :EXCHANGE_RATE,");
            sql.append("  :COST_NO,");
            sql.append("  :BA_NO,");
            sql.append("  :CHEQUE_NO,");
            sql.append("  :CHEQUE_DATE,");
            sql.append("  :BANK_NAME,");
            sql.append("  :BANK_ACCNO,");
            sql.append("  :CHK_REC_NO,");
            sql.append("  :CHK_REC_DATE,");
            sql.append("  :CHK_DEP_DATE,");
            sql.append("  :CHK_VOID_DATE,");
            sql.append("  :CHK_DESCRIPTION,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            billPaymeniDist.SQL_STATE = KEY.SQL_UPDATE;

        } else if (billPaymeniDist.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE IN_BILL_PAYMENTDIST");
            sql.append(" SET TRAN_DATE = :TRAN_DATE,");
            sql.append("  BILL_PAYNO=:BILL_PAYNO,");
            sql.append(" DR_CR_TYPE= :DR_CR_TYPE,");
            sql.append(" ACC_NO= :ACC_NO,");
            sql.append("  DR=:DR,");
            sql.append(" CR= :CR,");
            sql.append("  DESCR=:DESCR,");
            sql.append("  CURRENCY_NO=:CURRENCY_NO,");
            sql.append(" EXCHANGE_RATE= :EXCHANGE_RATE,");
            sql.append("  COST_NO=:COST_NO,");
            sql.append(" BA_NO= :BA_NO,");
            sql.append(" CHEQUE_NO= :CHEQUE_NO,");
            sql.append("  CHEQUE_DATE=:CHEQUE_DATE,");
            sql.append("  BANK_NAME=:BANK_NAME,");
            sql.append(" BANK_ACCNO= :BANK_ACCNO,");
            sql.append(" CHK_REC_NO= :CHK_REC_NO,");
            sql.append("  CHK_REC_DATE=:CHK_REC_DATE,");
            sql.append("  CHK_DEP_DATE=:CHK_DEP_DATE,");
            sql.append("  CHK_VOID_DATE=:CHK_VOID_DATE,");
            sql.append("  CHK_DESCRIPTION=:CHK_DESCRIPTION,");

            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            sql.append(" WHERE BILL_PAYDISTNO = :BILL_PAYDISTNO");

            db.update(sql.toString(), params);
        } else if (billPaymeniDist.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM IN_BILL_PAYMENTDIST WHERE BILL_PAYDISTNO = :BILL_PAYDISTNO");
            db.update(sql.toString(), params);
        }

        return billPaymeniDist;

    }

    @Override

    public Boolean removeBill(Long billPayNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        sql = new StringBuilder();
        sql.append(" DELETE FROM  IN_BILL_PAYMENTDTL  WHERE BILL_PAYNO=:BILL_PAYNO");
        parms.put("BILL_PAYNO", billPayNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM  IN_BILL_PAYMENT  WHERE BILL_PAYNO=:BILL_PAYNO");
        parms.put("BILL_PAYNO", billPayNo);
        db.update(sql.toString(), parms);

        return true;
    }
    
    @Override
    public Map savePostVoucher(BillPaymentDto master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BILL_PAYNO", master.BILL_PAYNO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1028_POST_VOUCHER", param);
        return result;

    }
    
    @Override
    public Map saveVoucher(BillPaymentDto master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BILL_PAYNO", master.BILL_PAYNO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1030_POST_VOUCHER", param);
        return result;

    }
}
//IN_BILL_PAYMENT
//IN_BILL_PAYMENTDIST
    //IN_BILL_PAYMENTDTL
