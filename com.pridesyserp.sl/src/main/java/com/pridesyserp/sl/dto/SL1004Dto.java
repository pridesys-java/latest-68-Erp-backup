/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dto;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public class SL1004Dto extends Model {

//   @Id
//    @Column(updatable = false)
    public Long SR_NO;

//    @TableId
//    @Column(updatable = false)
    public String SR_ID;

    public Long SI_NO;

    public Date RETURN_DATE;

    public Double ADJ_VAT;

    public Double ADJ_DISCOUNT;

    public Double ADJ_GRAND_TOTAL;

    public Double ADJ_SALES_TOTAL;

    public Long EMP_NO;

    public String DESCRIPTION;

    public Long AC_VOUCHER_NO;

    public String VOID_FLG;

    public Double ADJ_COM_AMT;

    public Double ADJ_VAT_AMT;

    public Double ADJ_OTHERS_AMT;

    public Double ADJ_AIT_AMT;

    public Long AC_POST_FLAG;

    public Date GL_POSTING_DATE;

    public Long DISCOUNT_ITEM;

    public Long DISCOUNT_INVOICE;

    public Long ROUND_DIFF;

    public Long REF_TRN_NO;

    public Long SO_NO;

    public Long LO_NO;

    public Long ACC_NO;

    public Long AIT_FLAG;

    public Long INC_FLAG;

    public Long SC_FLAG;

    public Long AIT_VALUE;

    public Long INC_VALUE;

    public Long SC_VALUE;

    public Long REF_NO;

    //@Transient
    public String CUSTOMER_NAME;

    public String EMP_NAME;

    public String EMP_ID;

 public List<SL1004DtlDto> DTL_LIST;
    public Date GL_POSTDATE;

    public Long V_NO;

    public Double COM_SUM;

    public Double VAT_SUM;

    public Double OTHER_SUM;

    public Double AIT_SUM;

    public Double TRADE_DISCOUNT;

    public Double NET_TOTAL;

    public Double GRAND_TOTAL;

    public Long INVOICE_COST_NO;

    public String COST_NAME;

    public String CONTRACT_NO;

    public String ORDER_DATE;

    public String SO_ID;

    public String CUSTOMER_ID;

    public String SALES_TYPE;

    public String DISCOUNT_PCT;

    public String TRN_ID;

    public String V_ID;

    public String REF_TRN_DATE;

    public String TRN_DATE;

    public String REF_TRN_ID;

    public String INVOICE_DATE;

    public String SI_ID;

    public String SR_LIST;

    public Long SL_NO;

    public Long OUT_STAT;

}
