package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LOANADVLEDGER")
public class HrLoanadvledger extends Model {

    @Column
    public Long LOANADV_NO;

    @Id
    @Column(updatable = false)
    public Long TRAN_NO;

    @Column
    public Long INSTALLMENT_NO;

    @Column
    public Double INSTALLMENT_AMT;

    @Column
    public Double PAID_AMT;

    @Column
    public String DESCR;

    @Column
    public String PAID_FLAG;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public Double INIT_INTEREST_AMT;

    @Column
    public Double RECEIVE_INTEREST_AMT;

    @Column
    public Double GROSS_SALARY;

    @Column
    public Double PRINCIPLE_AMOUNT;

    @Column
    public Double STARTING_BALANCE;

    @Column
    public Date RECEIVED_DATE;

    @Column
    public Long RE_INSTALLMENT_FLG;

    @Column
    public Double CHARGE;

    @Column
    public Long UPDATE_BY_SALARY;

    @Column
    public Long REF_TRAN_NO;

    @Column
    public Date LOANADV_EFFECT_DATE;

    @Column
    public Double ACT_INTEREST_AMOUNT;

    @Column
    public Double DELAY_INTEREST_AMOUNT;

    @Column
    public Double INT_STARTING_BALANCE;

    @Column
    public Double ADDED_DELAY_AMOUNT;

    @Column
    public Double DEDUCT_PAID_AMOUNT;

    @Column
    public Double WASA_LOAN_OLD_FLAG;

    @Column
    public Double ADDED_PRINCIPAL_AMT;

    @Column
    public Double REMAINING_INTEREST;
    
    @Column
    public Double ACT_INTEREST_AMOUNT_BKP;

    @Column
    public String UPDATE_STAT;

    @Column
    public Double INTEREST_PER;

    //#IMPORT_SECTION#
}
