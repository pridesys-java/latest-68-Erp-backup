/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author masum
 */
@Entity
@Table(name = "AC_BANKLOANDTL")
public class BankLoanDtl {

    @Id
    public String LOANDTL_NO;
    @Column
    public String BANKLOAN_NO;
    @Column
    public Date PAYMENT_DATE;
    @Column
    public Double OPENING_BALANCE;
    @Column
    public Double SCHEDULE_PAYMENT;
    @Column
    public Double AMOUNT;
    @Column
    public Double INTEREST;
    @Column
    public Double EXTRA_PAYMENT;
    @Column
    public Double TOTAL_PAYMENT;
    @Column
    public Double CLOSING_BALANCE;
    @Column
    public Double CUMULATIVE_INTEREST;
    @Column
    public Date PAY_SCHEDULE_DATE;
    @Column
    public Long PRINCIPAL_AMOUNT;
    @Column
    public Long INTEREST_AMOUNT;
    @Column
    public Long EXTRA_AMOUNT;
    @Column
    public Long TOTAL_AMOUNT;
    @Column
    public Long AVAILABLE_LOAN;
    @Column
    public Long SETTLEMENT_FLAG;
    @Column
    public Long SCHEDULE_SL;

}
