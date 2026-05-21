package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_STOREITEM")
public class InStoreitem extends Model {

    @Id
    @Column(updatable = false)
    public Long STOREITEM_NO;
    @Column
    public Long LOC_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Long REORDER_DAYS;

    @Column
    public Long REORDER_LEVEL;

    @Column
    public Long MINIMUM_LEVEL;

    @Column
    public Long MAXIMUM_LEVEL;

    @Column
    public String INV_METHOD;

    @Column
    public Date OB_DATE;

    @Column
    public Double OB_QTY;

    @Column
    public Double OB_RATE;

    @Column
    public Double OB_TOTAL;

    @Column
    public Long ASSET_ACC_NO;

    @Column
    public Long SALES_ACC_NO;

    @Column
    public Long SALES_RET_ACC_NO;

    @Column
    public Long TRN_ACC_NO;

    @Column
    public Long ADJ_ACC_NO;

    @Column
    public Long COP_ACC_NO;

    @Column
    public Long DEFAULT_REQ_STORE;

    @Column
    public Long PUR_ACC_NO;

    @Column
    public Long PUR_RET_ACC_NO;

    @Column
    public Long LOAN_ACC_NO;

    @Column
    public Long BU_NO;

    @Transient
    public String ITEM_NAME;

    @Transient
    public Long ASSIGN_SETUP_FLAG;

    @Transient
    public Long STORE_NO;

    @Transient
    public Long ITEM_ID;

    @Transient
    public String STORE_NAME;

}
