package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURDOCACCEPTANCE")
public class InPurdocacceptance extends Model {

    @Id
    @Column(updatable = false)
    public Long ACCEPTANCE_NO;

    @Column
    public Long PURCONTRACT_NO;

    @Column
    public Date ACCEPTANCE_DATE;

    @Column
    public Double ACCEPT_AMOUNT;

    @Column
    public Long V_NO;

    @Column
    public Long CUR_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Date POST_DATE;

    @Column
    public Long COST_NO;

    @Column
    public String DESCR;

    @Column
    public Long WO_NO;

    @Column
    public Long BILL_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long ACC_NO;

    @Transient
    public Long GL_POST;

    @Transient
    public String ACC_NAME;
    @Transient
    public String BILL_ID;

    @Transient
    public Date BILL_DATE;
    @Transient
    public String C_NAME;

    @Transient
    public Double BILL_AMOUNT;

    @Transient
    public Double MRR_VALUE;
    @Transient
    public Double RETURN_VALUE;
    @Transient
    public Double LOAN_VAL;
    @Transient
    public Double ACCEPT_VALUE_BASE;

    @Transient
    public Double TOTAL_PREVIOUS_VALUE;
    @Transient
    public Double BALANCE;
    @Transient
    public String V_ID;
    @Transient
    public Date EXPIRY_DATE;
    @Transient
    public Date OPENING_DATE;
    @Transient
    public String PURDOCUMENT_ID;
    @Transient
    public String CUR_NAME;
    @Transient
    public String DOCTYPE_NAME;
    @Transient
    public String PAYMENT_STATUS;
    @Transient
    public String SUPPLIER_NAME;
    @Transient
    public Double BILL_ACCEPT_AMOUNT;
    @Transient
    public Double DUE_ACCEPT_AMOUNT;
    @Transient
    public Double TOTAL_VALUE;
    @Transient
    public Long CHECK_FLAG_OPTION;
    @Transient
    public String COST_NAME;

}
