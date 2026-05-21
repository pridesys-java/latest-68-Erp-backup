/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.model;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author pridesys
 */
public class BankLoan extends Model {

    public String BANKLOAN_NO;
    public String BANKLOAN_ID;
    public long BANK_NO;
    public Long LOAN_TYPE_NO; 
    public String LOAN_NO;
    public String LOAN_COST_NO;
    public String ACC_NO;
    public Date LOAN_START_DATE;
    public Double PRINCIPAL_AMOUTN;
    public long PAYMENT_POLICY;
    public Double ANNUAL_INTAREST_RATE;
    public long INTEREST_TYPE;
    public long LOAN_PERIOD;
    public long NO_OF_PAYMENT_PER_YEAR;
    public long IMPORT_LC_NO;
    public Date IMPORT_LC_DATE;
    public long CONTRACT_NO;
    public Date EXPORT_LC_DATE;
    public long COST_CENTER_NO;
    public long LOAN_NATURE;
    public long LOAN_CATEGORY;
    public String LOAN_ID;
    public String APPROVED_STATUS; 
    public String INTEREST_TYPE_DIS; 
    public String LOAN_NATURE_DIS; 
    public String LOAN_TYPE_DIS; 
    public String PAYMENT_POLICY_DIS; 
    public String CATEGORY_DIS;
    public Integer CHCK_LOAN_CAL;
     public String BANK_NAME;
     
   public String LEDGER;
     public String COST_NAME;
    
    public static String BANK_NUMBER; 
    public List<BankLoanDtl> bankLoanDtl;
    
     public static String LC_DOCUMENT_ID; 
}
