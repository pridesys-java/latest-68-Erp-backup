package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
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
    public Long OB_QTY;

    @Column
    public Long OB_RATE;

    @Column
    public Long OB_TOTAL;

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

    //#IMPORT_SECTION#
}
