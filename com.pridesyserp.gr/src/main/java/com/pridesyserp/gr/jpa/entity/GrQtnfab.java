package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_QTNFAB")
public class GrQtnfab extends Model {

    @Id
    @Column(updatable = false)
    public Long QTNFAB_NO;
    @Column
    public Long QTN_NO;
    @Column
    public Long ITEM_HEAD;
    @Column
    public String USED_PLACE;
    @Column
    public Long ITEM_NO;
    @Column
    public String ITEM_DESC;
    @Column
    public String NOTE;
    @Column
    public Double WIDTH;
    @Column
    public Long SUPPLIER_NO;
    @Column
    public String NOMINEE_STATUS;
    @Column
    public Double ACT_CONSUMP;
    @Column
    public Double WASTAGE_PC;
    @Column
    public Double WASTAGE_VALUE;
    @Column
    public Double TOTAL_CONSUMP;
    @Column
    public Long UOM_NO;
    @Column
    public Double UNIT_RATE;
    @Column
    public Double QUOTED_RATE;
    @Column
    public Long USEDPLACE_NO;
    @Column
    public Long ORDER_SL;
    @Column
    public String ITEM_COLOR;
    @Column
    public String COLOR_CODE;
    @Column
    public Long COSTHEAD_NO;
    @Column
    public Long PACK_UOM_NO;
    @Column
    public Double UNIT_CONVERSION;

    //#IMPORT_SECTION#

}
