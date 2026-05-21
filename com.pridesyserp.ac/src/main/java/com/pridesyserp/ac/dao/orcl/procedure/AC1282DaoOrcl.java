/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1282Dao;
import com.pridesyserp.ac.model.Moneypay;
import com.pridesyserp.ac.model.MoneypayDist;
import com.pridesyserp.ac.model.Moneypaydtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1282DaoOrcl implements AC1282Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;

    @Autowired
    SpRepo spRepo;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1282DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public Moneypay saveMoneypay(Moneypay data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("MONEYPAY_NO", data.MONEYPAY_NO);
        params.put("MONEYPAY_ID", data.MONEYPAY_ID);
        params.put("PAY_DATE", data.PAY_DATE);
        params.put("DESCR", data.DESCR);
        params.put("V_NO", data.V_NO);
        params.put("GL_POSTDATE", data.GL_POSTDATE);
        
        params.put("PAY_VTYPE_NO", data.PAY_VTYPE_NO);
        params.put("PAYMENT_FORM", data.PAYMENT_FORM);
        
        //NDB
        params.put("VOUCHER_TYPE", data.VOUCHER_TYPE);
        params.put("PRDATE", data.PRDATE);
        params.put("GL_POST_FLAG", data.GL_POST_FLAG);
        params.put("V_ID", data.V_ID);        
     
        //END  //NDB

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);
        params.put("BA_NO", data.BA_NO);
        
        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.MONEYPAY_NO = db.queryForObject(" SELECT S_AC_MONEYPAY.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("MONEYPAY_NO", data.MONEYPAY_NO);
           data.MONEYPAY_ID = keyDao.getId("AC_MONEYPAY", "MONEYPAY_ID", data.MONEYPAY_NO , data.NewDate, "MRPY", "Money_Req");
           DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
           String keyDate = formatter.format(data.PAY_DATE);
           data.TRN_LIST = data.MONEYPAY_ID +" " + "(" + keyDate + ")";
           
           params.put("MONEYPAY_ID", data.MONEYPAY_ID);
            sql.append("    INSERT INTO AC_MONEYPAY (");
            sql.append("    MONEYPAY_NO,");
            sql.append("    MONEYPAY_ID,");
            sql.append("    PAY_DATE,");
            sql.append("    DESCR,");
            sql.append("    V_NO,");
            sql.append("    GL_POSTDATE,");
            sql.append("    PAY_VTYPE_NO,");
            sql.append("    PAYMENT_FORM,");           
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    BA_NO,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :MONEYPAY_NO,");          
            sql.append("    :MONEYPAY_ID,");
            sql.append("    :PAY_DATE,");
            sql.append("    :DESCR,");
            sql.append("    :V_NO,");
            sql.append("    :GL_POSTDATE,");
            sql.append("    :PAY_VTYPE_NO,");
            sql.append("    :PAYMENT_FORM,");    
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :BA_NO,");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_MONEYPAY SET ");
           sql.append("   PAY_DATE= :PAY_DATE,");
            sql.append("   DESCR= :DESCR,");
            sql.append("   V_NO= :V_NO,");
            sql.append("   GL_POSTDATE= :GL_POSTDATE,");
            sql.append("  PAY_VTYPE_NO=  :PAY_VTYPE_NO,");
            sql.append("  PAYMENT_FORM=  :PAYMENT_FORM,");    
            sql.append("  COMPANY_NO=  :COMPANY_NO,");
            sql.append("  BA_NO=  :BA_NO,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

            sql.append("    WHERE MONEYPAY_NO = :MONEYPAY_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_MONEYPAY WHERE MONEYPAY_NO = :MONEYPAY_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    @Override
    public Moneypaydtl saveMoneypaydtl(Moneypaydtl data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("MONEYPAYDTLNO", data.MONEYPAYDTLNO);
        params.put("MONEYPAY_NO", data.MONEYPAY_NO);
        params.put("MONEYREQ_NO", data.MONEYREQ_NO);
        params.put("MONEYSCHEDULE_NO", data.MONEYSCHEDULE_NO);
        params.put("SUPPLIER_NO", data.SUPPLIER_NO);
        params.put("WO_NO", data.WO_NO);
        
          params.put("PAY_AMT", data.PAY_AMT);
        params.put("EXCHANGE_RATE", data.EXCHANGE_RATE);
        params.put("CUR_NO", data.CUR_NO);
        params.put("COST_NO", data.COST_NO);
        params.put("DEDUCTION", data.DEDUCTION);
           params.put("AUDITED_VALUE", data.AUDITED_VALUE);
         //NON DB
      
        params.put("COST_NAME", data.COST_NAME);
        params.put("INVOICE_VALUE", data.INVOICE_VALUE);
        params.put("DOC_NO", data.DOC_NO);
        params.put("LC_DATE", data.LC_DATE);

          //END NON DB

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.MONEYPAYDTLNO = db.queryForObject(" SELECT S_AC_MONEYPAYDTL.NEXTVAL  FROM DUAL ", params1, Long.class);

            params.put("MONEYPAYDTLNO", data.MONEYPAYDTLNO);          
         
            sql.append("    INSERT INTO AC_MONEYPAYDTL (");
            sql.append("    MONEYPAYDTLNO,");
            sql.append("    MONEYPAY_NO,");
            sql.append("    MONEYREQ_NO,");
            sql.append("    MONEYSCHEDULE_NO,");
            sql.append("    SUPPLIER_NO,");
            sql.append("    WO_NO,");
            sql.append("    PAY_AMT,");
            sql.append("    EXCHANGE_RATE,");
            sql.append("    CUR_NO,");
            sql.append("    COST_NO,");
            sql.append("    DEDUCTION,");
             sql.append("   AUDITED_VALUE,");
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :MONEYPAYDTLNO,");         
            sql.append("    :MONEYPAY_NO,");
            sql.append("    :MONEYREQ_NO,");
            sql.append("    :MONEYSCHEDULE_NO,");
            sql.append("    :SUPPLIER_NO,");
            sql.append("    :WO_NO,");
            sql.append("    :PAY_AMT,");
            sql.append("    :EXCHANGE_RATE,");
            sql.append("    :CUR_NO,");
            sql.append("    :COST_NO,");
            sql.append("    :DEDUCTION,");
             sql.append("   :AUDITED_VALUE,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_MONEYPAYDTL SET ");
             sql.append("    MONEYREQ_NO=:MONEYREQ_NO,");
            sql.append("    MONEYSCHEDULE_NO=:MONEYSCHEDULE_NO,");
            sql.append("   SUPPLIER_NO= :SUPPLIER_NO,");
            sql.append("   WO_NO= :WO_NO,");
            sql.append("   PAY_AMT= :PAY_AMT,");
            sql.append("  EXCHANGE_RATE=  :EXCHANGE_RATE,");
            sql.append("   CUR_NO =:CUR_NO,");
            sql.append("  COST_NO = :COST_NO,");
            sql.append("  DEDUCTION=  :DEDUCTION,");
             sql.append("  AUDITED_VALUE= :AUDITED_VALUE,");
            sql.append("  COMPANY_NO=  :COMPANY_NO,");
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

            sql.append("    WHERE MONEYPAYDTLNO = :MONEYPAYDTLNO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_MONEYPAYDTL WHERE MONEYPAYDTLNO = :MONEYPAYDTLNO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
     @Override
    public MoneypayDist saveMoneypayDist(MoneypayDist data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("MONEYPAY_DIST_NO", data.MONEYPAY_DIST_NO);
        params.put("TRAN_DATE", data.TRAN_DATE);
        params.put("MONEYPAY_NO", data.MONEYPAY_NO);
        params.put("DR_CR_TYPE", data.DR_CR_TYPE);
        params.put("ACC_NO", data.ACC_NO);
        params.put("DR", data.DR);
        
         params.put("CR", data.CR);
         params.put("DESCR", data.DESCR);
         params.put("CURRENCY_NO", data.CURRENCY_NO);
         params.put("EXCHANGE_RATE", data.EXCHANGE_RATE);
         params.put("COST_NO", data.COST_NO);
         params.put("BA_NO", data.BA_NO);
         params.put("CHEQUE_NO", data.CHEQUE_NO);
         params.put("CHEQUE_DATE", data.CHEQUE_DATE);
         params.put("BANK_NAME", data.BANK_NAME);

         params.put("BANK_ACCNO", data.BANK_ACCNO);
         params.put("CHK_REC_NO", data.CHK_REC_NO);
         params.put("CHK_REC_DATE", data.CHK_REC_DATE);

         params.put("CHK_VOID_DATE", data.CHK_VOID_DATE);
         params.put("CHK_DESCRIPTION", data.CHK_DESCRIPTION);
           params.put("CHK_DEP_DATE", data.CHK_DEP_DATE);

         //NON DB
         params.put("ACC_NAME", data.ACC_NAME);
         params.put("COST_NAME", data.COST_NAME);
         params.put("BA_NAME", data.BA_NAME);

          //END NON DB

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.MONEYPAY_DIST_NO = db.queryForObject(" SELECT S_AC_MONEYPAY_DIST.NEXTVAL  FROM DUAL ", params1, Long.class);

            params.put("MONEYPAY_DIST_NO", data.MONEYPAY_DIST_NO);          
         
            sql.append("    INSERT INTO AC_MONEYPAY_DIST (");
            sql.append("    MONEYPAY_DIST_NO,");
            sql.append("    TRAN_DATE,");
            sql.append("    MONEYPAY_NO,");
            sql.append("    DR_CR_TYPE,");
            sql.append("    ACC_NO,");
            sql.append("    DR,");
            sql.append("    CR,");
            sql.append("    DESCR,");
            sql.append("    CURRENCY_NO,");
            sql.append("    EXCHANGE_RATE,");
            sql.append("    COST_NO,");
            sql.append("    BA_NO,");
            sql.append("    CHEQUE_NO,");
            sql.append("    CHEQUE_DATE,");
            sql.append("    BANK_NAME,");
            sql.append("    BANK_ACCNO,");
            sql.append("    CHK_REC_NO,");
            sql.append("    CHK_REC_DATE,");
            sql.append("    CHK_DEP_DATE,");
            sql.append("    CHK_VOID_DATE,");
            sql.append("    CHK_DESCRIPTION,");     
            sql.append("    COMPANY_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :MONEYPAY_DIST_NO,");        
            sql.append("    :TRAN_DATE,");
            sql.append("    :MONEYPAY_NO,");
            sql.append("    :DR_CR_TYPE,");
            sql.append("    :ACC_NO,");
            sql.append("    :DR,");
            sql.append("    :CR,");
            sql.append("    :DESCR,");
            sql.append("    :CURRENCY_NO,");
            sql.append("    :EXCHANGE_RATE,");
            sql.append("    :COST_NO,");
            sql.append("    :BA_NO,");
            sql.append("    :CHEQUE_NO,");
            sql.append("    :CHEQUE_DATE,");
            sql.append("    :BANK_NAME,");
            sql.append("    :BANK_ACCNO,");
            sql.append("    :CHK_REC_NO,");
            sql.append("    :CHK_REC_DATE,");
            sql.append("    :CHK_DEP_DATE,");
            sql.append("    :CHK_VOID_DATE,");
            sql.append("    :CHK_DESCRIPTION,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_MONEYPAY_DIST SET ");
            sql.append("   TRAN_DATE= :TRAN_DATE,");
            sql.append("  MONEYPAY_NO=  :MONEYPAY_NO,");
            sql.append("  DR_CR_TYPE=  :DR_CR_TYPE,");
            sql.append("  ACC_NO=  :ACC_NO,");
            sql.append("  DR=  :DR,");
            sql.append("  CR=  :CR,");
            sql.append("  DESCR=  :DESCR,");
            sql.append("  CURRENCY_NO=  :CURRENCY_NO,");
            sql.append("  EXCHANGE_RATE=  :EXCHANGE_RATE,");
            sql.append("  COST_NO=  :COST_NO,");
            sql.append("  BA_NO=  :BA_NO,");
            sql.append("  CHEQUE_NO=  :CHEQUE_NO,");
            sql.append(" CHEQUE_DATE=   :CHEQUE_DATE,");
            sql.append("  BANK_NAME=  :BANK_NAME,");
            sql.append("  BANK_ACCNO=  :BANK_ACCNO,");
            sql.append("  CHK_REC_NO=  :CHK_REC_NO,");
            sql.append(" CHK_REC_DATE=   :CHK_REC_DATE,");
            sql.append("  CHK_DEP_DATE=  :CHK_DEP_DATE,");
            sql.append("  CHK_VOID_DATE=  :CHK_VOID_DATE,");
            sql.append("  CHK_DESCRIPTION=  :CHK_DESCRIPTION,");
             sql.append("  COMPANY_NO=  :COMPANY_NO,");
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

            sql.append("    WHERE MONEYPAY_DIST_NO = :MONEYPAY_DIST_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_MONEYPAY_DIST WHERE MONEYPAY_DIST_NO = :MONEYPAY_DIST_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }
    
    
      
    
    @Override   
    public String moneyPayDelete(Long  monePayNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_MONEYPAYDTL WHERE MONEYPAY_NO = :MONEYPAY_NO");
        parms.put("MONEYPAY_NO", monePayNo);
        db.update(sql.toString(), parms);
        
        
         sql = new StringBuilder();
        sql.append(" DELETE FROM AC_MONEYPAY_DIST WHERE MONEYPAY_NO = :MONEYPAY_NO");
        parms.put("MONEYPAY_NO", monePayNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_MONEYPAY WHERE MONEYPAY_NO = :MONEYPAY_NO");
        parms.put("MONEYPAY_NO", monePayNo);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }

    
    @Override
    public Map saveProcessVoucher(Moneypay master) {

        Map<String, Object> param = new HashMap();
        param.put("P_MONEYPAY_NO", master.MONEYPAY_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);
        param.put("P_V_NO", master.V_NO);
       

        Map result = spRepo.callProcedure(null, "PS_AC1282_POST_VOUCHER", param);

        return result;

    }


}
