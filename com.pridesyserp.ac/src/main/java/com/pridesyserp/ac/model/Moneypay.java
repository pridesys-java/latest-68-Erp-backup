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
//@Table(name ="AC_MONEYPAY") 
public class Moneypay extends Model {

    public Long MONEYPAY_NO;
    public String MONEYPAY_ID;
    public Date PAY_DATE;
    public String DESCR;
    public Long V_NO;
    public Date GL_POSTDATE;
    public Long PAY_VTYPE_NO;
    public String PAYMENT_FORM;
    public String VOUCHER_TYPE;
    public Date PRDATE;
    public Long GL_POST_FLAG;
    public String V_ID;
    public Date POST_DATE;
    public Long GL_CHECK;
    public String TRN_LIST;
    public Date NewDate;
    public Long BA_NO;
    public String BA_NAME;

    public List<Moneypaydtl> DTL_LIST;
    public List<MoneypayDist> DTL_LIST_DIST;
}
