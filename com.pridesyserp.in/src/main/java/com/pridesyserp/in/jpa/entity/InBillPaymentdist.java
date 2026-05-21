package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_BILL_PAYMENTDIST")
public class InBillPaymentdist extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_PAYDISTNO;

    @Column
    public Date TRAN_DATE;

    @Column
    public Long BILL_PAYNO;

    @Column
    public String DR_CR_TYPE;

    @Column
    public Long ACC_NO;

    @Column
    public Double DR;

    @Column
    public Double CR;

    @Column
    public String DESCR;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long COST_NO;

    @Column
    public Long BA_NO;

    @Column
    public String CHEQUE_NO;

    @Column
    public Date CHEQUE_DATE;

    @Column
    public String BANK_NAME;

    @Column
    public String BANK_ACCNO;

    @Column
    public String CHK_REC_NO;

    @Column
    public Date CHK_REC_DATE;

    @Column
    public Date CHK_DEP_DATE;

    @Column
    public Date CHK_VOID_DATE;

    @Column
    public String CHK_DESCRIPTION;

    @Transient
    public String ACC_NAME;

    @Transient
    public String BA_NAME;
    @Transient
    public String COST_NAME;

    @Transient
    public String C_NAME;
    @Transient
    public Double amountTk1;

}
