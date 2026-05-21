package com.pridesyserp.in.jpa.entity;


import com.pridesyserp.core.model.Model;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_CS_ADDITIONAL_CHARGE")
@Data
public class InCsAdditionalCharge extends Model {

    @Id
    @Column(updatable = false)
    public Long ADDITIONAL_CHARGE_NO;
    @Column
    public Long CS_NO;
    @Column
    public Long CHARGE_ID;
    @Column
    public Long ACC_NO;
    @Column
    public Long AMOUNT;
    @Column
    public String NOTE;
    @Column
    public Long SUPPLIER_NO_1;
    @Column
    public Long SUPPLIER_NO_2;
    @Column
    public Long SUPPLIER_NO_3;
    @Column
    public Long SUPPLIER_NO_4;
    @Column
    public Long SUPPLIER_NO_5;
    @Column
    public String ADDITIONAL_CHARGE_PAYEE_FLAG;
    @Column
    public Long SUPPLIER_NO;
    @Column
    public Long CS_SUPPLIER_NO;
}

