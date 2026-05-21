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
public class CheckRegister extends Model {

    public String REGISTER_NO;
    public Long COST_NO;
    public Long CHECK_AMT;
    public Long PAY_TO_ACC_NO;
    public Long CHECK_NO;
    public String PAY_TO_NAME;
    public String DESCR;
    public Long BA_NO;
    public String BA_NAME;
    public Long SQL_STATE;

    public String FINAL_SETTLEMENT_TYPE;
    public Date FINAL_SETTLEMENT_DATE;
    public Long VOUCHERTYPE_NO;
    public String CHECKBOOK_ID;
    public String DIS_CHECKID;
    public Long VOID_FLG;
    public Long MANUAL_FLG;
    public Double EXCHANGE_RATE;
    public Long ACTIVE_STAT;
    public Long CUR_NO;
    public String CUR_NAME;
    public String CHECK_STAT_NO;
    public Date CHECK_DATE;

    public Date PREPARE_DATE;

    public Date POST_DATE;
    public Long GL_POST;

    public Double SUM_AMT;

    public Long SIGNATORY_EMP_NO;
    public Long CHEQUE_COMPANY_NO;

    public Long PAY_TO_ACC_CHK;
    public Long TTL_AMOUNT_CHK;

    public Long VOID_VOUCHER;
    public Long V_NO;

    public String STATUS;

    public String COST_NAME;
    public String DR_CR;
    public Double DR;
    public Double CR;
    public Double BASE_AMOUNT_DR;
    public Double BASE_AMOUNT_CR;
    public List<CheckStat> chkStatList;
    public List<ChequeAuth> chequeAuthList;
  //public List<ChequeAuth> chequeAuthList;
    public String ACC_NAME;
}
