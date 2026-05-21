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
public class BudgetTransfer extends Model {

    public String BUDGETTRANS_NO;
    public String BUDGETTRANS_ID;
    public Long PERIOD_NO;
    public Long FROM_BU_NO;
    public Long FROM_BUDGET_NO;
    public Long TO_BU_NO;
    public Long TO_BUDGET_NO;

    public Long FROM_ACC_NO;

    public Date TRANSFER_DATE;
    public String TRANSFER_TYPE;
    public Long SUBMIT_BY;
    public Date SUBMIT_DATE;

    public Long SQL_STATE;
}
