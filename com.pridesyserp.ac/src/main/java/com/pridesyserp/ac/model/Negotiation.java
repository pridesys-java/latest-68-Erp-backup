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
 * @author LENOVO
 */
public class Negotiation extends Model {
    
    public Long  NEGOTIATION_NO;
    public Date NEGOTIATION_DATE;
    public String NEGOTIATION_DESCR;
    public Double NEG_EXCHANGE_RATE;
    public Double NEG_AMT;
    public Double RISD_AMT;
    public Date REALIZATION_DATE;
    public Double EXCHANGE_RATE;   
    public Date GL_POST_REALDATE;
    public Long COST_NO;
    public Long NEG_CURRENCY_NO;
    public Long NEGO_VNO;     
    public Long SALESCONTRACT_NO;   
    public Date GL_POST_NEGODATE;
    public String TRN_TYPE;
    public Long GR_FLAG;
    public Date APPLICATION_DATE;
    public String BANK_REF_NO;
    public Long ACC_NO;
    public String VTYPE_NO;
    public String DOC_AMENDMENT;
    public String CUSTOMER_NAME;
    public Long CUSTOMER_NO;
    public String COST_NAME;
    public Long OWN_BANKDTL_NO;
    public Long CUR_NO;
    public String C_NAME;
    public String CURRENCY;
     public String DISPLAY;
     public Long CURRENCY_NO;
     public String FILE_NAME;
     public Long LC_VALUE;
    public String OWN_BANKDTL;
    
     public Long PO_VALUE;
     public String REAL_CURRENC;
     public String NEG_CURRENC;
     public String MODULE;
     public String PCT_OF;
     public String LOAN_TYPE;
     public Long NEG_RISD_AMT;
     public String NEGO_ATTACHMENT;
     public Double AMOUNT_IN_TK;
     public Long GL_CHECK;
     public String V_ID;
     public Double NEG_BASE_AMT;
     
      public String REAL_CURRENCY;
      public String NEG_CURRENCY;
   
     public boolean VOUCHER_POST_FLAG;
     
    public static Long NEGO_NO;
    public static Double DR;
    public static Double CR;
    public static Long FUND_DISTRIBUTION_NO; 
    public static Long CURR_NO;
    public static Long ACOUNT_NO;
    
    public static Long ACCNO;
    public static Date NEGODATE;
    public static Long SALESCONTRACTNO;
    public static String BANKREFNO;
    public static Long CUSTOMERNO;
    public static Long COSTNO;
    public static String NEGOESCR;
    public static Double NEGEXCHANGERATE;
    
    
    
  
    
     
    public List<NegoDtl> negoDtl;
    public List<NegoFund> negoFundList;
  
    
}