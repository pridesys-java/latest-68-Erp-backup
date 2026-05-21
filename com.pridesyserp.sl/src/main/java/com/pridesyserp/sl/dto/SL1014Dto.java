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
 * @author LENOVO SL_INVOICE
 */
public class SL1014Dto extends Model {

    public Long SI_NO;

    public String SI_ID;

    public Date INVOICE_DATE;

    public Long SO_NO;

    public Long CUSTOMER_NO;

    public Date MATURITY_DATE;

    public String DESCRIPTION;

    public String SALES_TYPE;

    public Double GRAND_TOTAL;

    public Double SALES_TOTAL;

    public Double VAT;

    public Double DISCOUNT;

    public Long EMP_NO;

    public Long COST_NO;

    public Long INST_CHARGE;

    public Double VAT_PCT;

    public Double DISCOUNT_PCT;

    public Long BU_NO;

    public Long AGINGPERIOD_NO;

    public Long CUSTTYPE_INSTPOL_NO;

    public Long INSTPOL_NO;

    public Long AC_VOUCHER_NO;

    public Long DISCOUNT_COST_NO;

    public Long VAT_COST_NO;

    public String VOID_FLAG;

    public Double COMMISSION;

    public Double AIT;

    public Double OTHER;

    public Long AC_POST_FLAG;

    public Long CURRENCY_NO;

    public Double EXCHANGE_RATE;

    public Date GL_POSTDATE;

    public Date SHIFT_ORDER_DATE;

    public Date SUBMISSION_DATE;

    public Long CONTRACT_NO;

    public Date BL_DATE;

    public Long EXP_NO;

    public Date EXP_DATE;

    public Date PA_DATE;

    public String SHIPMENT_MODE;

    public String INVOICE_TYPE;

    public Date INVOICE_DATE_TO;

    public Long SLA_NO;

    public Date INVOICE_DATE_FROM;

    public Long SLA_AMENDMENT_NO;

    public Long ACC_NO;

    public Long DISCOUNT_ACC_NO;

    public Long VAT_ACC_NO;

    public Long SALES_ACC_NO;

    public Long SALES_RET_ACC;

    public Long AIT_ACC;

    public Long OTHERS_ACC;

    public Long COM_ACC;

    public Long OTHERS_CLEARING_ACC;

    public Long VAT_CLEARING_ACC;

    public Long ROUND_DIFF_ACC_NO;

    public Long APPROVE_BY;

    public Long DISCOUNT_ITEM;

    public Long DISCOUNT_INVOICE;

    public Double ROUND_DIFF;

    public Long SALES_TYPE_NO;

    public Long FILE_NO;

    public Long FILE_SIZE;

    public String FILE_NAME;

    public String FILE_EXT;

    public Double TC_CHECKED_BY;

    public Date TC_CHECKED_DATE;

    public Double TC_CHECKED_FLAG;

    public Long SALES_EMP_NO;

    public Date APPROVE_DATE;

    public Long LO_NO;

    public Double LOAN_TRND_NO;

    public String NEGOTIATOR;

    public String REF_CUSTOMER_NAME;

    public Long CUST_CONTACT_PERSON_DTL_NO;

    public String NOTE;

///////--------------
    public List<SlInvoicedtlDto> DTL_LIST;
    public List<SlCollectionDto> DTL_LIST_COLLECTION;
    public String CUSTOMER_NAME;

    public String BU_NAME;

    public String ACC_NAME;

    public Long TRN_NO;

    public String TRN_ID;

    public Date TRN_DATE;

    public String DEL_TYPE;

    public Long CURR_BU;

    public Long ORDER_TYPE;

    public Long ORDER_FORM;

    public String NARATION;

    public Long POST_FLAG;

    public Long V_NO;

    public Long Approve;
    public Long CHECK_FLAG;
    public Long APPROVE_FLAG;

}
