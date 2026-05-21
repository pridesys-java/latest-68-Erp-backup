package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_REQDTL")
public class InReqdtl extends Model {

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
    public String ITEM_DESCRIPTION;

    @Column
    public String ITEM_COLOR;

    @Column
    public String ITEM_SIZE;

    @Column
    public Double UNIT_CONVERSION;

    @Column
    public Long OUR_REF_NO;

    @Column
    public Long LOT;

    @Column
    public Double WIDTH;

    @Column
    public Long ORDERFAB_NO;

    @Column
    public Long ORDERACC_NO;

    @Column
    public Long BOOKINGMANUAL_NO;

    @Column
    public Long GMT_QTY;

    @Column
    public Double UNIT_CONSUMP;

    @Column
    public Double WASTAGE_PC;

    @Column
    public Long REF_COMPANY_NO;

    @Column
    public String PO_NO;

    @Column
    public String QC_NOTES;

    @Column
    public String ITEM_CODE_SPEC;

    @Column
    public Long LOT_BOM_NO;

    @Column
    public Double WARP_QTY;

    @Column
    public String REF_CODE;

    @Column
    public Double ACTUAL_QTY;

    @Column
    public Double MARKER_LENGTH;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Double PACK_REQ_QTY;

    @Column
    public String DISPLAY_ITEM_NAME;

    @Column
    public Long SOURCE_NO;

    @Column
    public Long USEDPLACE_NO;

    @Column
    public Long REF_TRND_NO;

    @Column
    public String ITEM_QUALITY;

    @Column
    public Double UNIT_PRICE;

    @Transient
    public String I_NAME;
    @Transient
    public List<InReqdtlSrl> DTL_LIST;

    @Transient
    public String ITEM_NAME;

    @Transient
    public Long SRL_FLAG;

    @Transient
    public Long SRL_RANGE_FLAG;

    @Transient
    public String UOM;
    @Transient
    public String UOM_NAME;

    @Transient
    public String SOURCE_TYPE;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public Long STATUS_SQL;

    @Transient
    public String STORE_NAME;
    @Transient
    public String ITEM_ID;

    @Transient
    public String MANUFACTURER_NAME;

    @Transient
    public String BU_NAME;

    @Transient
    public String DESCR;

    @Transient
    public String REQ_TO_NAME;

    @Transient
    public Double STOCK_QTY;
    
    @Transient
    public Long PER_PACK_UNIT;
    
    @Transient
    public Long PACK_COUNT;

}
// DESCR
