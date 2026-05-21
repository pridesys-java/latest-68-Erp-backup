package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_WORKORDERDTL")
public class InWorkorderdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long WODTL_NO;

    @Column
    public Long WO_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Long UOM_NO;

    @Column
    public Double UNIT_PRICE;

    @Column
    public Double ORDER_QTY;

    @Column
    public Double TOLERANCE_PER;

    @Column
    public Long SUPPOFFER_NO;

    @Column
    public String DESCRIPTION;

    @Column
    public Double PER_PACK_UOC_QNTY;

    @Column
    public Long PREQDTL_NO;

    @Column
    public Double ITEM_DISCOUNT;

    @Column
    public Double ACT_UNIT_PRICE;

    @Column
    public Double VAT_PCT;

    @Column
    public Double TAX_PCT;

    @Column
    public Long SOURCE_NO;

    @Column
    public Double UNIT_CONVERSION;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Double PACK_QTY;

    @Column
    public Double PACK_RATE;

    @Column
    public Double LAST_UNIT_PRICE;

    @Column
    public Double LAST_PUR_QTY;

    @Column
    public Date LAST_PUR_DATE;

    @Column
    public Long CSDTL_NO;

    @Column
    public String BRAND_MFG;

    @Column
    public Double STORE_STOCK;

    @Column
    public Double GROUP_STOCK;

    @Column
    public Double INFO_UNIT_PRICE;

    @Column
    public Long TAX_INCLUDED_FLAG;

    @Column
    public Long VAT_INCLUDED_FLAG;

    @Column
    public Long VAT_NOTE_NO;
    
    @Column
    public Long PURGROUPDTL_NO;
    
    @Transient
    public String DESCR;

    @Transient
    public String BRAND;

    @Transient
    public String ORIGIN;

    @Transient
    public String MODEL_INFO;

    @Transient
    public String MANUFACTURER_NAME;

    @Transient
    public Long PREQ_NO;

    @Transient
    public String WO_REFERENCE;

    @Transient
    public Double CTRL_ORDER_QTY;

    @Transient
    public Double VALUE;

    @Transient
    public Double TOTAL_AMOUNT;

    @Transient
    public String DISCOUNT_AMOUNT_BOTTOM;

    @Transient
    public String ITEM_ID;

    @Transient
    public Long APP_LEVEL;
    @Transient
    public Long USER_LEVEL;

    @Transient
    public String ITEM_NAME;
    @Transient
    public String UOM_SHORT;

    @Transient
    public String UOM;

    @Transient
    public String GROUP_ITEM_NAME;

    @Transient
    public Double CTRL_VAT_AMT;
    @Transient
    public Double CTRL_TAX_AMT;

    @Transient
    public Long SUBITEM_OF;

    @Transient
    public Double PACK_PRICE;

    @Transient
    public Double AMOUNT;

    @Transient
    public Double CTRL_UOC_QTY;

    @Transient
    public Double CTRL_PACK_QTY;

    @Transient
    public Double TOTAL_BASE_VALUE;

    @Transient
    public Double EXCHANGE_RATE;

    @Transient
    public Double PACK_UNIT_QUANTITY;

    @Transient
    public Double PARENT_UNIT_QUANTITY;

    @Transient
    public Double TAX_AMOUNT;

    @Transient
    public Double TOTAL_AMOUNT_TK;

    @Transient
    public Double TOTAL_VALUE;

    @Transient
    public Double DISCOUNT_PCT;
    @Transient
    public String REQ_BRAND_MFG;

    @Transient
    public String BRAND_MODEL_ORIGIN;

    @Transient
    public String ITEM_DESC;

    @Transient
    public String COL6;
    @Transient
    public String COL5;
    @Transient
    public String COL4;
    @Transient
    public String COL3;

    @Transient
    public String COL2;
    @Transient
    public String COL1;

    @Transient
    public String PACKING_SHORT;
    @Transient
    public String UOC;

    @Transient
    public String UOC_SHORT;

    @Transient
    public String DETAIL_DESCRIPTION;

    @Transient
    public Double VAT_TAX_PCT;

    @Transient
    public Double VAT_TAX_AMT;
    @Transient
    public Double VAT_AMOUNT;

    @Transient
    public String SOURCE_TYPE;

    @Transient
    public String PACK_UOM_NAME;

    @Transient
    public Long BASE_RELATION;
    
    @Transient
    public String SOURCE_REQUIRED;
    
    @Transient
    public Double DISCOUNT_AMOUNT;
    
    @Transient
    public Double CTRL_DISCOUNT_PCT;
    
    @Transient
    public Double CTRL_TOT_VAT_AMT;
    
    @Transient
    public Double CTRL_TOT_TAX_AMT;
    
    @Transient
    public Double CTRL_PACK_PRICE;
    
    @Transient
    public Long SETTLED;

}
