package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_BILL_PAYMENTDTL")
public class InBillPaymentdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_PAYDTLNO;

    @Column
    public Long BILL_PAYNO;

    @Column
    public String LC_TYPE;

    @Column
    public Date LC_DATE;

    @Column
    public Long IMPORT_NO;

    @Column
    public Long SUPPINVOICE_NO;

    @Column
    public Long PI_NO;

    @Column
    public Double INVOICE_VALUE;

    @Column
    public Double ACCEPTANCE_VALUE;

    @Column
    public Double PAY_AMT;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long CUR_NO;

    @Column
    public String REF_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long BILL_NO;

    @Column
    public Long COST_NO;

    @Column
    public Long BBLC_NO;

    @Column
    public Double DEDUCTION;

    @Column
    public Double AUDITED_VALUE;

    @Transient
    public String SUPPLIER_NAME;

    @Transient
    public String DOCUMTNE_ID;

    @Transient
    public String CUR_NAME;

    @Transient
    public String DOC_NO;

    @Transient
    public String COST_NAME;
    @Transient
    public String WO_ID;

    @Transient
    public String INVOICE_NO;

}
