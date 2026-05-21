/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author masum
 */
@Entity
@Table(name = "AC_BANKLOAN")
class BankLoan {

    @Id
    @Column
    public Long BANKLOAN_NO;
    @Column
    public Long BANKLOAN_ID;
    @Column
    public Long LOAN_NO;
    @Column
    public Long ACC_NO;
    @Column
    public Long LOAN_COST_NO;
    @Column
    public Date LOAN_START_DATE;
    @Column
    public Long PRINCIPAL_AMOUNT;
    @Column
    public Long PAYMENT_POLICY;
    @Column
    public Long ANNUAL_INTAREST_RATE;
    @Column
    public Long INTEREST_TYPE;
    @Column
    public Long LOAN_PERIOD;
    @Column
    public Long NO_OF_PAYMENT_PER_YEAR;
    @Column
    public Date MATURITY_DATE;
    @Column
    public Long IMPORT_LC_NO;
    @Column
    public Date IMPORT_LC_DATE;
    @Column
    public Long CONTRACT_NO;
    @Column
    public Date EXPORT_LC_DATE;
    @Column
    public Long COST_CENTER_NO;
    @Column
    public String LOAN_ID;
    @Column
    public Long APPROVED_STATUS;
    @Column
    public Long BANKLOAN_SANCTION_NO;
    @Column
    public Long PREV_PRINCIPAL_AMOUNT;
    @Column
    public Long FORWARD_STAT;
    @Column
    public Long LOAN_DUE;

    @Transient
    public List<BankLoanDtl> DTL_LIST;

}
