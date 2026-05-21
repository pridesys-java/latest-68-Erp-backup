package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EL_PAYMENT")
public class HrElPayment extends Model {

    @Id
    @Column(updatable = false)
    public Long EL_PAYMENT_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long LEAVE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date START_DATE;

    @Column
    public Date END_DATE;

    @Column
    public Date TRAN_DATE;

    @Column
    public Double OP_DAYS;

    @Column
    public Double AVAIL_DAYS;

    @Column
    public Double ENJOY_DAYS;

    @Column
    public Double BALANCE_DAYS;

    @Column
    public Double PAYMENT_DAYS;

    @Column
    public Double GROSS_SALARY;

    @Column
    public Long DAY_DIV_FACTOR;

    @Column
    public Double PERDAY_SALARY;

    @Column
    public Double EL_AMOUNT;

    @Column
    public Double DED_AMOUNT;

    @Column
    public Double TOTAL_PAY;

    @Column
    public Date PAID_DATE;

    @Column
    public Double PAID_AMOUNT;

    @Column
    public Double CASH_AMOUNT;

    @Column
    public Double CHEQUE_AMOUNT;

    @Column
    public Long DED_ELEMENT_NO;

    @Column
    public Long TRAN_NO;

    @Column
    public Date PROCESS_FROM_DATE;

    @Column
    public Date PROCESS_TO_DATE;

    @Column
    public Double BASIC_SALARY;

    @Column
    public Long MST_TRAN_NO;

    @Transient
    public String EMP_LIST_NO;
    @Transient
    public String GROSS_TYPE;
    
        @Transient
    public Long HR_LEAVE_HOUR;
        
         @Transient
    public String EMP_NAME_ID;

}
