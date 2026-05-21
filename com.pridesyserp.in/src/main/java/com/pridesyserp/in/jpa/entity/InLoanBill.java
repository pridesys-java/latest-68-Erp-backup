package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_LOAN_BILL")
public class InLoanBill extends Model {

    @Id
    @Column(updatable = false)
    public Long LOANBILL_NO;

    @Column
    public Long BILL_NO;

    @Column
    public Long LO_NO;

    @Column
    public Long TRN_NO;

    @Column
    public Long RCV_VAL;

//    @Column
//    public Long ALLOCATE_VAL;

    @Column
    public Long LREQ_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public String DESCR;

    @Column
    public Long PENDING_VAL;

    @Column
    public Long ITEM_NO;

    @Column
    public Double LOAN_RATE;

    @Column
    public Double ALLOCATE_QTY;

    @Column
    public Long LO_DTL_NO;

    @Column
    public Double LN_RCV_QTY;

    @Column
    public Double PENDING_QTY;

    @Column
    public Double EXCHANGE_RATE;

    @Transient
    public String ITEM_NAME;

    @Transient
    public String LO_ID;

}
