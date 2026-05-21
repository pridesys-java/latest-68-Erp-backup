/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public class BillChkDtl extends Model {

    public String BILL_CKECKDTL_NO;
    public Long CHECK_NO;
    public Long BILL_NO;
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
    public Long COMPANY_NO;

    public Long SUPPLIER_NO;
    public Long COST_NO;
    public Long BBLC_NO;
    public Long DEDUCTION;

    public Double AUDITED_VALUE;
    public String MSG;
    public Long SQL_STATE;

    public String SUPPLIER_NAME;
    public String COST_NAME;

    public String DOC_NO;

    public Double DUE_AMT;
    public Double TOTAL_PAY;

}
