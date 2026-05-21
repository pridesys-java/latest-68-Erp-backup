/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dto;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public class BillPaymentDto extends Model {

    public Long BILL_PAYNO;
    public String BILL_PAYID;
    public Date PAY_DATE;
    public String DESCR;
    public Long V_NO;
    public Date GL_POSTDATE;
    public Long PAY_VTYPE_NO;
    public String PAYMENT_FORM;
    // @Transient
    public String TYPE_NAME;

    public String SUPPLIER_NAME;

    public List<BillPaymentDtlDto> DTL_LIST;

    public List<BillPaymentdistDto> DTL_LIST_DIST;

    public Date POST_DATE;

    public Long GL_CHECK;

    public Long VOUCHER_OPTION;

    public Date PRDATE;

    public String TRN_LIST;
     public String V_ID;
     
  

}
