package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_SUPPINVOICEDTL")
public class GrSuppinvoicedtl extends Model {

    @Id
    @Column(updatable = false)
    public Long SUPPINVOICEDTL_NO;

    @Column
    public Long SUPPINVOICE_NO;

    @Column
    public Long PI_NO;

    @Column
    public Double INV_VALUE;

    @Column
    public String DESCR;

    @Column
    public Double MRR_VALUE;

    @Column
    public Double ACCEPTANCE_VALUE;

    @Column
    public Double AUDITED_VALUE;

    @Column
    public Double DISCOUNT_AMT;

    @Transient
    public List<GrPiDiscount> DTL_LIST_PI_DISCOUNT;

    @Transient
    public List<GrSuppinvoicemrr> DTL_LIST_SUPPINVOICEMRR;

    @Transient
    public Double PENDING;

    @Transient
    public Double BALANCE;

    @Transient
    public String PI_ID;

    @Transient
    public Date PI_DATE;

    @Transient
    public Double RCV_MRR_VALUE;
    @Transient
    public Double PRE_INVOICE_VALUE;

    @Transient
    public Double PRE_ACCEPTANCE_VALUE;
    
      @Transient
    public Double PI_VALUE;
      


}
