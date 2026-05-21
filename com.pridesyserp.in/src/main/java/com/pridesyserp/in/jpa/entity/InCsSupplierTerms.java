package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_CS_SUPPLIER_TERMS")
@Data
public class InCsSupplierTerms extends Model {

    @Id
    @Column(updatable = false)
    public Long CS_SUPPLIER_TERMS_NO;
    @Column
    public Long CS_NO;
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
    public Long SL_NO;
    @Column
    public String SUPPLIER_TERMS;
    @Column
    public Long SUPPLIER_NO;
    @Column
    public Long CS_SUPPLIER_NO;
}
