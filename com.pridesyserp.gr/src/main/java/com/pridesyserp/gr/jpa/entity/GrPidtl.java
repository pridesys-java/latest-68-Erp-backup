package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_PIDTL")
public class GrPidtl extends Model {

    @Id
    @Column(updatable = false)
    public Long PIDTL_NO;

    @Column
    public Long PI_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public String SEASON;

    @Column
    public Long QUANTITY;

    @Column
    public Double VALUE;

    @Column
    public Long ITEM_NO;

    @Column
    public String DESCRIPTION;

    @Column
    public Double ITEM_QTY;

    @Column
    public Long UOM_NO;

    @Column
    public Double UNIT_CONSUM;

    @Column
    public Double UNIT_RATE;

    @Column
    public Double GMT_ORDER_QTY;

    @Column
    public Long PIBOOKING_NO;

    @Column
    public Long ACTIVE_STATUS;

    @Column
    public Long OUR_REF_NO;

    @Column
    public String FILE_NO;

    @Column
    public Long ORDERFAB_NO;

    @Column
    public Long ORDERACC_NO;

    @Column
    public String HS_CODE;

    @Transient
    public String ITEM_NAME;

    @Transient
    public String UNIT;

    @Transient
    public String STAT;

    @Transient
    public String BUYER;

    @Transient
    public String OUR_REF2;

    @Transient
    public String STYLE;

    @Transient
    public String BUYER_ID;

 


    
    
    //#IMPORT_SECTION#



}
