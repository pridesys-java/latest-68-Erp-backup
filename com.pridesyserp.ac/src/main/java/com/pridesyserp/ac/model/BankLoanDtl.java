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
public class BankLoanDtl extends Model {

    public String LOANDTL_NO;
    public String BANKLOAN_NO;
    public Date PAYMENT_DATE;
    public Double OPENING_BALANCE;
    public Double SCHEDULE_PAYMENT;
    public Double AMOUNT;
    public Double INTEREST;
    public Double EXTRA_PAYMENT;
    public Double TOTAL_PAYMENT;
    public Double CLOSING_BALANCE;
    public Double CUMULATIVE_INTEREST; 

}
