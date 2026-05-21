package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_BILL_CHARGE")
public class InBillCharge extends Model {

    @Id
    @Column(updatable = false)
    public Long CHARGE_NO;

    @Column
    public Long BILL_NO;

    @Column
    public Long CHARGE_ID;

    @Column
    public Long ACC_NO;

    @Column
    public Double AMOUNT;

    @Column
    public String NOTE;
    
    @Column
    public String ADDITIONAL_CHARGE_PAYEE_FLAG;

    @Transient
    public String CHARGE_TERM;

    @Transient
    public Double AMOUNT_IN_LOCAL;

}
