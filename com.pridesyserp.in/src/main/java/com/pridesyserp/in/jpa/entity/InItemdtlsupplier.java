package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEMDTLSUPPLIER")
public class InItemdtlsupplier extends Model {

    @Id
    @Column(updatable = false)
    public Long ITEMDTLSUPPLIER_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long UOM_NO;

    @Column
    public Double UNIT_PRICE;

    @Column
    public Long ITEM_NO;

    @Column
    public Long LEAD_TIME;

    @Column
    public Long MANUFECTURER_NO;

    @Transient
    public String SUPPLIER_NAME;

}
