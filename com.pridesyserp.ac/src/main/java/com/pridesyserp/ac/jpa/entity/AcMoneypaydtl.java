package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_MONEYPAYDTL")
public class AcMoneypaydtl extends Model {

    @Id
    @Column(updatable = false)
    public Long MONEYPAYDTLNO;

    @Column
    public Long MONEYPAY_NO;

    @Column
    public Long MONEYREQ_NO;

    @Column
    public Long MONEYSCHEDULE_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long WO_NO;

    @Column
    public Double PAY_AMT;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long CUR_NO;

    @Column
    public Long COST_NO;

    @Column
    public Double DEDUCTION;

    @Column
    public Double AUDITED_VALUE;

}
