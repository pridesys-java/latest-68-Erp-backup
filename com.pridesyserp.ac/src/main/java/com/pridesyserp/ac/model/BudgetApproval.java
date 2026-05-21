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
public class BudgetApproval extends Model {
    
    public String APPROVAL_NO;
    public Long EMP_NO;
    public String APRV_FLAG;
     
    public String DESCR ;
    public Long BUDGET_NO;
    public Long STEP_NO;
    public Date APPROVE_DATE;
    public Long APPROVE_BY; 
    
    public Long SQL_STATE;
}