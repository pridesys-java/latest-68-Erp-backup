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
public class Voucher extends Model {

    public String V_NO;
    public String V_ID;
    public Long VTYPE_NO;
    public Long PERIOD_NO;
    public Date V_DATE;
    public String VOID_FLAG;
    public String MODULE;
    public Long PAID_TO;
    public Long RECEIVE_FROM;
    public Long COST_NO;
    public String NARRATION;
    public Long CHECK_FLAG;
    public Long POST_FLG;
    public Date OLD_V_DATE;
    public Date POST_DATE;
    public Date CHECK_DATE;
    public Long SQL_STATE;
    public Long POST_BY;
    public Long CHECK_BY;
    public String PREPARED_DATE;
    public String PREPARED_BY;
    public String APPROVE_BY;
    public String CHECK_BY_NAME;
    public Date APPROVE_DATE;
    public Long V_BA_NO;
    public String BA_NAME;
    public Long STATUS_NO;
    public Long NEXT_STATUS_NO;
    public Long VOUCHER_DTL_CHANGE_FLAG;
    
    public List<VoucherDtl> voucherDtlList;
}
