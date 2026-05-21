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
//@Table(name ="AC_MONEYADJUST") 
public class Moneyadjust extends Model {

    public Long MONEYADJUST_NO;
    public String MONEYADJUST_ID;

    public Date MONEYADJUST_DATE;

    public Long MONEYSCHEDULE_NO;

    public Long BILL_NO;

    public Long V_NO;

    public Double ADJUST_VALUE;

    public String STAT;

    public Double STATUS_NO;

    public Double NEXT_STATUS_NO;

    public Long APPSET_NO;

    public Long APPROVE_BY;

    public Date APPROVE_DATE;

    public Long APPROVE_FLAG;

    //Tran
    public String V_ID;
    public Date V_DATE;
    public String COST_NAME;
    public Double DR;
    public Double PENDING_VALUE;
    public String MONEYSCHEDULE_ID;
    public String WO_ID;
    public Date WO_DATE;
    public String SUPPLIER;
    public Double BILL_AMT;
    public Double ADVANCE_AMOUNT;
    public Double BALANCE;
     public Date NewDate;
}
