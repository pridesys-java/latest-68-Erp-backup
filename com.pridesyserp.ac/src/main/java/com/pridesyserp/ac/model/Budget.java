/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.util.List;

/**
 *
 * @author pridesys
 */
public class Budget extends Model {

    public String BUDGET_NO;
    public Long ACC_NO;
    public String ACC_NAME;
    public Long BUDGET_PERIOD_NO;
    public String REMARKS;
    public String DESCR;
    public String BU_NAME;
    public Double RCV_AMT;
    public Double REQ_AMT;

    public Double APPROVE_AMT;
    public Double APP_AMT;

    public Double CONSUMED_AMT;
    public Double PENDING_AMT;

    public Double TRANSFER_AMT;
    public String BU_NAME_TR;
    public Long BU_NO_TR;
    public String ACC_NAME_TR;
    public Long ACC_NO_TR;

    public String ACC_CODE;
    public String STATUS_NAME;

    public String Draft;
    public String STATUS_BY;
    public Long BUDGETTRANS_NO;

    public Boolean CHECK;
    public Boolean CHECK_FLAG;

    public Long BU_NO;
    public Double REVISED_AMT;
    public Double AMT;
    public Long APPROVE_FLAG;
    public Long APPROVE_BY;
    public String COMMENTS_BU;
    public String COMMENTS_FIN_CHK;
    public String COMMENTS_VERIFY;
    public String COMMENTS_APPROVE;
    public String STATUS;
    //public String REMARKS;
    public Long TOTAL;
    public Long SQL_STATE;
    public static String BUDGET_PERIOD;
    public List<BudgetDtl> budgetDtlList;
    public Integer Valid;
    public Integer SaveDtl = 1;
   // public List<BudgetApproval> budgetApprovalList;

}
