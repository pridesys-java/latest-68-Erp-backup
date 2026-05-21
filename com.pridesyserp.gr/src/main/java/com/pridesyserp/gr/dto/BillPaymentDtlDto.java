/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dto;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public class BillPaymentDtlDto extends Model {

// @Id
    //@Column(updatable = false)
    public Long BILL_PAYDTLNO;

    public Long BILL_PAYNO;

    public String LC_TYPE;

    public Date LC_DATE;

    public Long IMPORT_NO;

    public Long SUPPINVOICE_NO;

    public Long PI_NO;

    public Double INVOICE_VALUE;

    public Double ACCEPTANCE_VALUE;

    public Double PAY_AMT;

    public Double EXCHANGE_RATE;

    public Long CUR_NO;

    public String REF_NO;

    public Long SUPPLIER_NO;

    public Long BILL_NO;

    public Long COST_NO;

    public Long BBLC_NO;

    public Double DEDUCTION;

    public Double AUDITED_VALUE;

    //  @Transient
    public String SUPPLIER_NAME;

    public String DOCUMTNE_ID;

    public String CUR_NAME;

    public String DOC_NO;
    public String SUPPINVOICE_ID;
    public String SUPPDOC_ID;
    public String BBLC_ID;
    public String ITEM_TYPE;
    public String DOC_ID;
    public String INVOICE_NO;
    public String ACCEPTANCE_VALUE_BASE;
    public String WO_ID;
    public String COST_NAME;
    public Long ACC_NO;
    public Double Bill_VALUE_BASE;
}
