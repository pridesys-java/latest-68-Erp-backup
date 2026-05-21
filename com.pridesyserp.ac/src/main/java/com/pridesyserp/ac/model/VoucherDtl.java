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
 * @author Jubayer
 */
public class VoucherDtl extends Model {

    public Long VDTL_NO;
    public Long ACC_NO;
    public String ACC_CODE;
    public String ACC_NAME;
    public Long BA_NO;
    public String NARRATION;
    public Long COST_NO;
    public Long REF_NO;
    public Long CUR_NO;
    public Long MAP_ACC_NO;
    public Double EXCHANG_RATE;
    public Double DR;
    public Double CR;
    public Long VTYPE_NO;
    public Date POST_DATE;
    public String CHK_REC_NO;
    public Date CHK_REC_DATE;
    public String CHEQUE_NO;
    public Date CHEQUE_DATE;
    public String BANK_NAME;
    public String BANK_ACCNO;
    public Date CHK_DEP_DATE;
    public Date CHK_VOID_DATE;
    public Long SQL_STATE;

    public String DR_CR;
    public String ACC_PATH;
    public String MAP_ACC_NAME;

    public String BA_NAME;
    public String COST_NAME;

    public String REF_NAME;
    public String CUR_NAME;

    public String C_NAME_RATE;
     public String VOID_FLAG;
    
    public Double DR_EX;
    public Double CR_EX;
    public String TYPE_NAME;

    public String CHK_DESCRIPTION;
    public String V_NARRATION;
    public Long V_NO;
    public Long N_VNO;
    public String N_VID;
    public String V_ERROR;
     public String VOUCHER_ID;
     
    public Double BASE_DR;
    public Double BASE_CR;
    public String INVOICE_NO;
    public Date DUE_DATE;

}
