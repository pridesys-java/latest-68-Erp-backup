package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_MONEYREQDTL")
public class AcMoneyreqdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long MONEYREQDTL_NO;

    @Column
    public Long MONEYREQ_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long WO_NO;

    @Column
    public Long UOM_NO;

    @Column
    public Long MONEYREQ_QTY;

    @Column
    public Long APPROVED_QTY;

    @Column
    public Long TOTAL_AMT;

    @Column
    public String NOTE;

    @Column
    public Long PARTICULAR_NO;

    @Column
    public Long RATE;

}
