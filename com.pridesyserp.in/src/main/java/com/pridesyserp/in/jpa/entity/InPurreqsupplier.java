package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURREQSUPPLIER")
public class InPurreqsupplier extends Model {

    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public Long PREQ_NO;

    @Column
    public Long SUPPLIER_NO;

    @Transient
    public String SUPPLIER_NAME;

    @Transient
    public String SUPPLIER;

}
