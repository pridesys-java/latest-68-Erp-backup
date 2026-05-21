package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_LOANREQDTL")
public class InLoanreqdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long REQDTL_NO;

    @Column
    public Long REQ_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Double REQ_QTY;

    @Column
    public Double APPROVED_QTY;

    @Column
    public String ISSUED_FLAG;

    @Column
    public Double PENDING_QTY;

    @Column
    public Long UOM_NO;

    @Column
    public Long APP_UOM_NO;

    @Column
    public String DESCRIPTION;

    @Column
    public Long REQ_TO;

    @Column
    public Long REF_COMPANY_NO;

    @Column
    public String QC_NOTES;

    @Column
    public Long LOT_BOM_NO;

    @Column
    public String REF_CODE;

    @Column
    public Double RATE;

    @Column
    public Double UNIT_PRICE_APROX;

    @Transient
    public String I_NAME;

    @Transient
    public String ITEM_ID;

    @Transient
    public String ITEM_NAME;

    @Transient
    public String UOM_NAME;

    @Transient
    public String STORE_NAME;

    @Transient
    public Long PACK_COUNT;

    @Transient
    public String ITEM_DESCR;
    @Transient
    public String BRAND;
    @Transient
    public String ORIGIN;
    @Transient
    public String MODEL_INFO;
    @Transient
    public String MANUFACTURER_NAME;

}
