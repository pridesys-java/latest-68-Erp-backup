package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_INVOICESIZEDTL")
public class GrInvoicesizedtl extends Model {

    @Id
    @Column(updatable = false)
    public Long INVOICESIZEDTL_NO;

    @Column
    public Long INVOICEDTL_NO;

    @Column
    public Long BUYERCOLOR_NO;

    @Column
    public Long STYLESIZE_NO;

    @Column
    public Double INVOICE_QTY;

    @Column
    public Double INVOICE_RATE;

    @Column
    public Double RATE_CONVERSION;

    @Column
    public Long ORDERSIZEDTL_NO;

    @Column
    public String GMT_SIZE;

    @Column
    public Long ORDERCOLOR_NO;
    @Transient
    public String ACC_NAME;

    @Transient
    public Double CARTON_HEIGHT;
    @Transient
    public Double CARTON_LENGTH;

    @Transient
    public Double CARTON_QTY;

    @Transient
    public Double CARTON_WIDTH;
    @Transient
    public Double CM_RATE;
    @Transient
    public Long COMM_PO_NO;

    @Transient
    public Double EXP_QTY;
    @Transient
    public Long FOB;

    @Transient
    public Long INVOICE_NO;
    @Transient
    public Long ORDERDTL_NO;
    @Transient
    public String OUR_REF;

    @Transient
    public Double RATE;

    @Transient
    public String STYLE;

    @Transient
    public Double TXT_GMT_QTY;

    @Transient
    public String TXT_PO;

    @Transient
    public Double SIZE_QTY;

    @Transient
    public Double PREV_INV_QTY;

}
