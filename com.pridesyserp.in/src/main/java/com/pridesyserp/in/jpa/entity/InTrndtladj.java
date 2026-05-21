package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_TRNDTLADJ")
public class InTrndtladj extends Model {

    @Id
    @Column(updatable = false)
    public Long TRNDTLADJ_NO;

    @Column
    public Long TRNADJ_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Long ISU_RCV_QTY;

    @Column
    public Double UNIT_PRICE;

    @Column
    public Long UOM_NO;

    @Column
    public Long PHY_STOCK_QTY;

    @Column
    public String DESCR;

    @Column
    public Double ACT_UNIT_PRICE;

    @Column
    public Double PHY_ADJUSTED_RATE;

    @Column
    public Double ADJ_INC_RATE;

    @Column
    public Double ADJ_DEC_RATE;

    @Column
    public String ITEM_DESCRIPTION;

    @Column
    public String ITEM_COLOR;

    @Column
    public String ITEM_SIZE;

    @Column
    public Double UNIT_CONVERSION;

    @Column
    public String ITEM_CODE_SPEC;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Long PACK_QTY;

    @Column
    public Long SOURCE_NO;

    @Column
    public String COL1;

    @Column
    public String COL2;

    @Column
    public String COL3;

    @Column
    public String COL4;

    @Column
    public String COL5;

    @Column
    public String COL6;

    @Column
    public String COL7;

    @Column
    public String COL8;

    @Column
    public String COL9;

    @Column
    public String COL10;

    @Column
    public String MODEL_INFO;

    @Column
    public Long BRAND_NO;

    @Column
    public Long ORIGIN_NO;

    @Column
    public Double PHY_STOCK_AMT;

    //#IMPORT_SECTION#
}
