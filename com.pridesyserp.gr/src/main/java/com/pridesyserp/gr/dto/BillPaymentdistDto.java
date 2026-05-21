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
public class BillPaymentdistDto extends Model {

    public Long BILL_PAYDISTNO;
    public Date TRAN_DATE;
    public Long BILL_PAYNO;
    public String DR_CR_TYPE;
    public Long ACC_NO;
    public Double DR;
    public Double CR;

    public String DESCR;
    public Long CURRENCY_NO;
    public Double EXCHANGE_RATE;
    public Long COST_NO;
    public Long BA_NO;
    public String CHEQUE_NO;
    public Date CHEQUE_DATE;
    public String BANK_NAME;
    public String BANK_ACCNO;
    public String CHK_REC_NO;
    public Date CHK_REC_DATE;
    public Date CHK_DEP_DATE;
    public Date CHK_VOID_DATE;
    public String CHK_DESCRIPTION;

    // @Transient
    public String ACC_NAME;
    public Double CR_EX;
    public Double DR_EX;
    public String BA_NAME;

    public String COST_NAME;
     public String C_NAME;
  

}
