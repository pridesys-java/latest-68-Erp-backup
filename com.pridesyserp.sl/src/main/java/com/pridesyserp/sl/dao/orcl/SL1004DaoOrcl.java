/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.sl.dao.SL1004Dao;
import com.pridesyserp.sl.dto.SL1004DtlDto;
import com.pridesyserp.sl.dto.SL1004Dto;
import com.pridesyserp.sl.jpa.entity.SlReturn;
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
public class SL1004DaoOrcl implements SL1004Dao {

    private final NamedParameterJdbcTemplate db;


    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
     @Autowired
    private KeyDao keyDao;

    @Autowired
    public SL1004DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public SL1004Dto saveSlreturn(SL1004Dto slReturn) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("SR_NO", slReturn.SR_NO);
        params.put("SR_ID", slReturn.SR_ID);
        params.put("SI_NO", slReturn.SI_NO);
        params.put("RETURN_DATE", slReturn.RETURN_DATE);
        params.put("ADJ_VAT", slReturn.ADJ_VAT);
        params.put("ADJ_DISCOUNT", slReturn.ADJ_DISCOUNT);
        params.put("ADJ_GRAND_TOTAL", slReturn.ADJ_GRAND_TOTAL);
        params.put("ADJ_SALES_TOTAL", slReturn.ADJ_SALES_TOTAL);

        params.put("EMP_NO", slReturn.EMP_NO);
        params.put("DESCRIPTION", slReturn.DESCRIPTION);
        params.put("AC_VOUCHER_NO", slReturn.AC_VOUCHER_NO);

        params.put("VOID_FLG", slReturn.VOID_FLG);
        params.put("ADJ_COM_AMT", slReturn.ADJ_COM_AMT);
        params.put("ADJ_VAT_AMT", slReturn.ADJ_VAT_AMT);
         params.put("ADJ_OTHERS_AMT", slReturn.ADJ_OTHERS_AMT);
        
        
        params.put("ADJ_AIT_AMT", slReturn.ADJ_AIT_AMT);
        params.put("AC_POST_FLAG", slReturn.AC_POST_FLAG);

        params.put("GL_POSTING_DATE", slReturn.GL_POSTING_DATE);
        params.put("DISCOUNT_ITEM", slReturn.DISCOUNT_ITEM);

        params.put("DISCOUNT_INVOICE", slReturn.DISCOUNT_INVOICE);
        params.put("ROUND_DIFF", slReturn.ROUND_DIFF);
        params.put("REF_TRN_NO", slReturn.REF_TRN_NO);

        params.put("SO_NO", slReturn.SO_NO);
        params.put("LO_NO", slReturn.LO_NO);
        params.put("ACC_NO", slReturn.ACC_NO);

        params.put("AIT_FLAG", slReturn.AIT_FLAG);
        params.put("INC_FLAG", slReturn.INC_FLAG);
        params.put("SC_FLAG", slReturn.SC_FLAG);

        params.put("AIT_VALUE", slReturn.AIT_VALUE);
        params.put("INC_VALUE", slReturn.INC_VALUE);
        params.put("SC_VALUE", slReturn.SC_VALUE);
        params.put("REF_NO", slReturn.REF_NO);
        // not DB
        params.put("CUSTOMER_NAME", slReturn.CUSTOMER_NAME);
        params.put("EMP_NAME", slReturn.EMP_NAME);
        params.put("EMP_ID", slReturn.EMP_ID);
        params.put("GL_POSTDATE", slReturn.GL_POSTDATE);
        params.put("V_NO", slReturn.V_NO);
        params.put("COM_SUM", slReturn.COM_SUM);

        params.put("VAT_SUM", slReturn.VAT_SUM);
        params.put("OTHER_SUM", slReturn.OTHER_SUM);
        params.put("AIT_SUM", slReturn.AIT_SUM);
        params.put("TRADE_DISCOUNT", slReturn.TRADE_DISCOUNT);

        params.put("NET_TOTAL", slReturn.NET_TOTAL);
        params.put("GRAND_TOTAL", slReturn.GRAND_TOTAL);
        params.put("INVOICE_COST_NO", slReturn.INVOICE_COST_NO);
        params.put("COST_NAME", slReturn.COST_NAME);

        params.put("CONTRACT_NO", slReturn.CONTRACT_NO);
        params.put("ORDER_DATE", slReturn.ORDER_DATE);
        params.put("SO_ID", slReturn.SO_ID);
        params.put("CUSTOMER_ID", slReturn.CUSTOMER_ID);
        params.put("SALES_TYPE", slReturn.SALES_TYPE);

        params.put("DISCOUNT_PCT", slReturn.DISCOUNT_PCT);
        params.put("TRN_ID", slReturn.TRN_ID);
        params.put("V_ID", slReturn.V_ID);
        params.put("REF_TRN_DATE", slReturn.REF_TRN_DATE);
        params.put("TRN_DATE", slReturn.TRN_DATE);
        params.put("REF_TRN_ID", slReturn.REF_TRN_ID);
        params.put("INVOICE_DATE", slReturn.DISCOUNT_ITEM);
        params.put("SI_ID", slReturn.SI_ID);
        params.put("SR_LIST", slReturn.ROUND_DIFF);
        params.put("SALES_TYPE_NO", slReturn.SR_LIST);
        params.put("SL_NO", slReturn.SL_NO);
        params.put("OUT_STAT", slReturn.OUT_STAT);

        params.put("COMPANY_NO", slReturn.COMPANY_NO);
        params.put("SS_CREATOR", slReturn.SS_CREATOR);
        params.put("SS_CREATED_ON", slReturn.SS_CREATED_ON);
        params.put("SS_MODIFIER", slReturn.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", slReturn.SS_MODIFIED_ON);
        params.put("SS_OG_NO", slReturn.SS_OG_NO);
        params.put("PS_NODE_ID", slReturn.PS_NODE_ID);

        params.put("CUSTOMER_NAME", slReturn.CUSTOMER_NAME);

        params.put("TRN_ID", slReturn.TRN_ID);

        params.put("V_NO", slReturn.V_NO);
        params.put("V_NO", slReturn.V_NO);

        if (slReturn.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            slReturn.SR_NO = db.queryForObject(" SELECT S_SL_RETURN.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("SR_NO", slReturn.SR_NO);
            slReturn.SR_ID = String.valueOf(keyDao.getId("SL_RETURN", "SR_ID", null));
            params.put("SR_ID", slReturn.SI_ID);

            sql.append("  INSERT INTO SL_RETURN  (SR_NO,");
            sql.append("  SR_ID,");
            sql.append("  SI_NO,");
            sql.append("  RETURN_DATE,");
            sql.append("  ADJ_VAT,");
            sql.append("  ADJ_DISCOUNT,");
            sql.append("  ADJ_GRAND_TOTAL,");
            sql.append("  ADJ_SALES_TOTAL,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  EMP_NO,");
            sql.append("  DESCRIPTION,");
            sql.append("  AC_VOUCHER_NO,");
            sql.append("  VOID_FLG,");
            sql.append("  ADJ_COM_AMT,");
            sql.append("  ADJ_VAT_AMT,");
            sql.append("  ADJ_OTHERS_AMT,");
            sql.append("  ADJ_AIT_AMT,");
            sql.append("  AC_POST_FLAG,");
            sql.append("  GL_POSTING_DATE,");
            sql.append("  DISCOUNT_ITEM,");
            sql.append("  DISCOUNT_INVOICE,");
            sql.append("  ROUND_DIFF,");
            sql.append("  REF_TRN_NO,");
            sql.append("  SO_NO,");
            sql.append("  LO_NO,");
            sql.append("  ACC_NO,");
            sql.append("  AIT_FLAG,");
            sql.append("  INC_FLAG,");
            sql.append("  SC_FLAG,");
            sql.append("  AIT_VALUE,");
            sql.append("  INC_VALUE,");
            sql.append("  SC_VALUE,");
            sql.append("  REF_NO");

            sql.append("  VALUES (:SR_NO,");
            sql.append("  :SR_ID,");
            sql.append("  :SI_NO,");
            sql.append("  :RETURN_DATE,");
            sql.append("  :ADJ_VAT,");
            sql.append("  :ADJ_DISCOUNT,");
            sql.append("  :ADJ_GRAND_TOTAL,");
            sql.append("  :ADJ_SALES_TOTAL,");
            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :EMP_NO,");
            sql.append("  :DESCRIPTION,");
            sql.append("  :AC_VOUCHER_NO,");
            sql.append("  :VOID_FLG,");
            sql.append("  :ADJ_COM_AMT,");
            sql.append("  :ADJ_VAT_AMT,");
            sql.append("  :ADJ_OTHERS_AMT,");
            sql.append("  :ADJ_AIT_AMT,");
            sql.append("  :AC_POST_FLAG,");
            sql.append("  :GL_POSTING_DATE,");
            sql.append("  :DISCOUNT_ITEM,");
            sql.append("  :DISCOUNT_INVOICE,");
            sql.append("  :ROUND_DIFF,");
            sql.append("  :REF_TRN_NO,");
            sql.append("  :SO_NO,");
            sql.append("  :LO_NO,");
            sql.append("  :ACC_NO,");
            sql.append("  :AIT_FLAG,");
            sql.append("  :INC_FLAG,");
            sql.append("  :SC_FLAG,");
            sql.append("  :AIT_VALUE,");
            sql.append("  :INC_VALUE,");
            sql.append("  :SC_VALUE,");
            sql.append("  :REF_NO");
            db.update(sql.toString(), params);
            slReturn.SQL_STATE = KEY.SQL_UPDATE;

        } else if (slReturn.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE SL_RETURN");
            sql.append(" SET SI_NO= :SI_NO,");
            sql.append(" RETURN_DATE= :RETURN_DATE,");
            sql.append("  ADJ_VAT=:ADJ_VAT,");
            sql.append(" ADJ_DISCOUNT=:ADJ_DISCOUNT,");
            sql.append(" ADJ_GRAND_TOTAL=:ADJ_GRAND_TOTAL,");
            sql.append("  ADJ_SALES_TOTAL=:ADJ_SALES_TOTAL,");
            sql.append("  EMP_NO=:EMP_NO,");
            sql.append(" DESCRIPTION=:DESCRIPTION,");
            sql.append("  AC_VOUCHER_NO=:AC_VOUCHER_NO,");
            sql.append("  VOID_FLG=:VOID_FLG,");
            sql.append(" ADJ_COM_AMT=:ADJ_COM_AMT,");
            sql.append("  ADJ_VAT_AMT=:ADJ_VAT_AMT,");
            sql.append("  ADJ_OTHERS_AMT=:ADJ_OTHERS_AMT,");
            sql.append("  ADJ_AIT_AMT=:ADJ_AIT_AMT,");
            sql.append(" AC_POST_FLAG=:AC_POST_FLAG,");
            sql.append("  GL_POSTING_DATE=:GL_POSTING_DATE,");
            sql.append("  DISCOUNT_ITEM=:DISCOUNT_ITEM,");
            sql.append("  DISCOUNT_INVOICE=:DISCOUNT_INVOICE,");
            sql.append(" ROUND_DIFF=:ROUND_DIFF,");
            sql.append(" REF_TRN_NO=:REF_TRN_NO,");
            sql.append("  SO_NO=:SO_NO,");
            sql.append("  LO_NO=:LO_NO,");
            sql.append(" ACC_NO=:ACC_NO,");
            sql.append(" AIT_FLAG=:AIT_FLAG,");
            sql.append("  INC_FLAG=:INC_FLAG,");
            sql.append("  SC_FLAG=:SC_FLAG,");
            sql.append("  AIT_VALUE=:AIT_VALUE,");
            sql.append("  INC_VALUE=:INC_VALUE,");
            sql.append("  SC_VALUE=:SC_VALUE,");
            sql.append("  REF_NO=:REF_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");

            sql.append(" WHERE SR_NO = :SR_NO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        } else if (slReturn.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SL_RETURN WHERE SR_NO = :SR_NO");
            db.update(sql.toString(), params);
        }

        return slReturn;

    }

    @Override
    public SL1004DtlDto saveSlIReturndtl(SL1004DtlDto retnDtl) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("SR_DTL_NO", retnDtl.SR_DTL_NO);
        params.put("SR_NO", retnDtl.SR_NO);
        params.put("ITEM_NO", retnDtl.ITEM_NO);
        params.put("QNTY", retnDtl.QNTY);
        params.put("SALES_AMOUNT", retnDtl.SALES_AMOUNT);
        params.put("TRND_NO", retnDtl.TRND_NO);
        params.put("ADJ_DISC_AMOUNT", retnDtl.ADJ_DISC_AMOUNT);
        params.put("COST_NO", retnDtl.COST_NO);
        params.put("ADJ_COM_AMT", retnDtl.ADJ_COM_AMT);
        params.put("ADJ_VAT_AMT", retnDtl.ADJ_VAT_AMT);
        params.put("ADJ_OTHERS_AMT", retnDtl.ADJ_OTHERS_AMT);
        params.put("ADJ_AIT_AMT", retnDtl.ADJ_AIT_AMT);

        params.put("PER_PACK_UOC_QNTY", retnDtl.PER_PACK_UOC_QNTY);
        params.put("SO_DTL_NO", retnDtl.SO_DTL_NO);
        params.put("LO_DTL_NO", retnDtl.LO_DTL_NO);

        //Not DB
        params.put("LABEL_ONE", retnDtl.LABEL_ONE);
        params.put("LABEL_TWO", retnDtl.LABEL_TWO);
        params.put("ADJ_AMT", retnDtl.ADJ_AMT);

        params.put("ADJ_COMM", retnDtl.ADJ_COMM);
        params.put("ADJ_AIT", retnDtl.ADJ_AIT);
        params.put("ADJ_RTN_AMT", retnDtl.ADJ_RTN_AMT);

        params.put("COMPANY_NO", retnDtl.COMPANY_NO);
        params.put("SS_CREATOR", retnDtl.SS_CREATOR);
        params.put("SS_CREATED_ON", retnDtl.SS_CREATED_ON);
        params.put("SS_MODIFIER", retnDtl.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", retnDtl.SS_MODIFIED_ON);
        params.put("SS_OG_NO", retnDtl.SS_OG_NO);
       params.put("PS_NODE_ID", retnDtl.PS_NODE_ID);

        if (retnDtl.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            retnDtl.SR_DTL_NO = db.queryForObject(" SELECT S_SL_RETURNDTL.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("SR_DTL_NO", retnDtl.SR_DTL_NO);
            sql.append("  INSERT INTO SL_RETURNDTL (SR_DTL_NO,");
            sql.append("  SR_NO,");
            sql.append("  ITEM_NO,");
            sql.append("  QNTY,");
            sql.append("  SALES_AMOUNT,");
            sql.append("  TRND_NO,");
            sql.append("  ADJ_DISC_AMOUNT,");
            sql.append("  TRND_NO,");
            sql.append("  COST_NO,");
            sql.append("  ADJ_COM_AMT,");
            sql.append("  ADJ_VAT_AMT,");
            sql.append("  ADJ_OTHERS_AMT,");
            sql.append("  ADJ_AIT_AMT,");
            sql.append("  PER_PACK_UOC_QNTY,");
            sql.append("  SO_DTL_NO,");
            sql.append("  LO_DTL_NO,");

            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:SR_DTL_NO,");
            sql.append("  :SR_NO,");
            sql.append("  :ITEM_NO,");
            sql.append("  :QNTY,");
            sql.append("  :SALES_AMOUNT,");
            sql.append("  :TRND_NO,");
            sql.append("  :ADJ_DISC_AMOUNT,");
            sql.append("  :TRND_NO,");
            sql.append("  :COST_NO,");
            sql.append("  :ADJ_COM_AMT,");
            sql.append("  :ADJ_VAT_AMT,");
            sql.append("  :ADJ_OTHERS_AMT,");
            sql.append("  :ADJ_AIT_AMT,");
            sql.append("  :PER_PACK_UOC_QNTY,");
            sql.append("  :SO_DTL_NO,");
            sql.append("  :LO_DTL_NO,");

            sql.append("  :SS_CREATOR,");
            sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), params);
            retnDtl.SQL_STATE = KEY.SQL_UPDATE;

        } else if (retnDtl.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("  UPDATE SL_INVOICEDTL");
            sql.append("  SET SR_NO=:SR_NO,");
            sql.append(" ITEM_NO=: ITEM_NO,");
            sql.append("  QNTY=:QNTY,");
            sql.append("  SALES_AMOUNT=:SALES_AMOUNT,");
            sql.append(" TRND_NO=: TRND_NO,");
            sql.append("  ADJ_DISC_AMOUNT=:ADJ_DISC_AMOUNT,");
            sql.append("  TRND_NO=:TRND_NO,");
            sql.append("  COST_NO=:COST_NO,");
            sql.append("  ADJ_COM_AMT=:ADJ_COM_AMT,");
            sql.append("  ADJ_VAT_AMT=:ADJ_VAT_AMT,");
            sql.append(" ADJ_OTHERS_AMT=: ADJ_OTHERS_AMT,");
            sql.append(" ADJ_AIT_AMT=: ADJ_AIT_AMT,");
            sql.append(" PER_PACK_UOC_QNTY=: PER_PACK_UOC_QNTY,");
            sql.append(" SO_DTL_NO=: SO_DTL_NO,");
            sql.append(" LO_DTL_NO=: LO_DTL_NO,");

            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_MODIFIER = :SS_MODIFIER");
            sql.append(" WHERE SR_DTL_NO = :SR_DTL_NO");
            db.update(sql.toString(), params);

        } else if (retnDtl.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM SL_INVOICEDTL WHERE SR_DTL_NO = :SR_DTL_NO");
            db.update(sql.toString(), params);
        }

        //  VoucherType.VTYPE_NUMBER = vType.VTYPE_NO;
        return retnDtl;
    }

    
     @Override
    public Map procPostDatabaseCommit(SlReturn master) {
        Map<String, Object> param = new HashMap();
      
        param.put("P_SR_NO", master.SR_NO);
        param.put("P_SR_ID", master.SR_ID);
        param.put("P_RETURN_DATE", master.RETURN_DATE);
        param.put("P_SI_NO", master.SI_NO);
        param.put("P_COM_SUM", master.COM_SUM);       
        param.put("P_VAT_SUM", master.VAT_SUM);
        param.put("P_OTHER_SUM", master.OTHER_SUM);
        param.put("P_AIT_SUM", master.AIT_SUM);
        param.put("P_TRADE_DISCOUNT", master.TRADE_DISCOUNT);
        param.put("P_NET_TOTAL", master.NET_TOTAL);
        param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
        param.put("P_INVOICE_COST_NO", master.INVOICE_COST_NO);
        param.put("P_DESCRIPTION", master.DESCRIPTION);

       Map result =    spRepo.callProcedure(null, "PS_SL1004_POST_DATABASE_COMMIT", param);
        master.OUT_STAT = ParserUtils.getLong(result, "P_OUT_STAT");

        return result;
    }
    
     @Override
    public Map savePost(SlReturn slreturn) {

        Map<String, Object> param = new HashMap();
        param.put("P_SR_NO", slreturn.SR_NO);
        param.put("P_SI_NO", slreturn.SI_NO);
        param.put("P_AC_POST_FLAG", slreturn.AC_POST_FLAG);
        param.put("P_GL_POSTDATE", slreturn.GL_POSTDATE);
        param.put("P_ADJ_GRAND_TOTAL", slreturn.ADJ_GRAND_TOTAL);
        param.put("P_ADJ_DISCOUNT", slreturn.ADJ_DISCOUNT);
        param.put("P_ADJ_COM_AMT", slreturn.ADJ_COM_AMT);
        param.put("P_ADJ_AIT_AMT", slreturn.ADJ_AIT_AMT);
        param.put("P_ADJ_SALES_TOTAL", slreturn.ADJ_SALES_TOTAL);
        param.put("P_V_NO", slreturn.V_NO);

        param.put("P_V_ID", null);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1004_SALES_RETURN_POST", param);
        return result;

    }
    
    @Override
    public Map delete(SlReturn master) {
        

        Map<String, Object> param = new HashMap();
        param.put("P_SR_NO", master.SR_NO);
        param.put("P_SR_ID", master.SR_ID);
        param.put("P_RETURN_DATE", master.RETURN_DATE);
        param.put("P_SI_NO", master.SI_NO);
        param.put("P_COM_SUM", master.COM_SUM);

        param.put("P_VAT_SUM", master.VAT_SUM);
        param.put("P_OTHER_SUM", master.OTHER_SUM);
        param.put("P_AIT_SUM", master.AIT_SUM);
        param.put("P_TRADE_DISCOUNT", master.TRADE_DISCOUNT);
        param.put("P_NET_TOTAL", master.NET_TOTAL);
        param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
        param.put("P_INVOICE_COST_NO", master.INVOICE_COST_NO);
        param.put("P_DESCRIPTION", master.DESCRIPTION);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1004_POST_DATABASE_COMMIT", param);
        return result;
    }
    
    
    @Override
    public Map procAfterSave(SlReturn master) {

        Map<String, Object> param = new HashMap();
        param.put("P_SR_NO", master.SR_NO);
        param.put("P_SR_ID", master.SR_ID);
        param.put("P_RETURN_DATE", master.RETURN_DATE);
        param.put("P_SI_NO", master.SI_NO);
        param.put("P_COM_SUM", master.COM_SUM);

        param.put("P_VAT_SUM", master.VAT_SUM);
        param.put("P_OTHER_SUM", master.OTHER_SUM);
        param.put("P_AIT_SUM", master.AIT_SUM);
        param.put("P_TRADE_DISCOUNT", master.TRADE_DISCOUNT);
        param.put("P_NET_TOTAL", master.NET_TOTAL);
        param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
        param.put("P_INVOICE_COST_NO", master.INVOICE_COST_NO);
        param.put("P_DESCRIPTION", master.DESCRIPTION);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1004_POST_DATABASE_COMMIT", param);
      // master.OUT_STAT = ParserUtils.getLong(result, "OUT_STAT");

        return result;

    }
    
}
