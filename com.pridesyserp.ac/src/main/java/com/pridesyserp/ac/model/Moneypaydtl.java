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
//@Table(name ="AC_MONEYPAYDTL")
public class Moneypaydtl extends Model{ 

public Long MONEYPAYDTLNO;

public Long MONEYPAY_NO;

public Long MONEYREQ_NO;

public Long MONEYSCHEDULE_NO;

public Long SUPPLIER_NO;

public Long WO_NO;

public Double PAY_AMT;

public Double EXCHANGE_RATE;

public Long CUR_NO;

public Long COST_NO;

public Double DEDUCTION;

public Double AUDITED_VALUE;

//trans

public String COST_NAME;
public Double INVOICE_VALUE;
public String DOC_NO;
public Date LC_DATE;


} 
