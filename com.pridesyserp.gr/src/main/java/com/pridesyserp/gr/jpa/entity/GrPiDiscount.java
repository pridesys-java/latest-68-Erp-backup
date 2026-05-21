package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_PI_DISCOUNT")
public class GrPiDiscount extends Model {

    @Id
    @Column(updatable = false)
    public Long PI_DISCOUNT_NO;

    @Column
    public Long SUPPINVOICEDTL_NO;

    @Column
    public Long IMPORTPI_NO;

    @Column
    public Long OUR_REF_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Double DISCOUNT_AMT;

    @Column
    public String DISCOUNT_REASON;

    @Transient
    public String SEASON_DETAIL;

    @Transient
    public String STYLE;
    @Transient
    public String ITEM_NAME;
    @Transient
    public String OUR_REF;
    @Transient
    public String ITEM_TYPE;
    @Transient
    public String BUYER_NAME;

    @Transient
    public String PI_DISCOUNT_ID;

}
