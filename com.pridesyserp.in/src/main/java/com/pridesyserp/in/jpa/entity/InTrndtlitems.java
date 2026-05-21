package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_TRNDTLITEMS")
public class InTrndtlitems extends Model {

    @Id
    @Column(updatable = false)
    public Long TRNDTLITEMS_NO;

    @Column
    public Long WORKORDERDTLITEMS_NO;

    @Column
    public Long WODTL_NO;

    @Column
    public String DESCRIPTION;

    @Column
    public Long ORDER_QTY;

    @Column
    public String BRAND;

    @Column
    public String ORIGIN;

    @Column
    public Long TRND_NO;

}
