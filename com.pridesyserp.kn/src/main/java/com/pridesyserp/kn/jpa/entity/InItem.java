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
@Table(name = "IN_ITEM")
public class InItem extends Model {

    @Id
    @Column(updatable = false)
    public Long ITEM_NO;

    @Column
    public String ITEM_ID;

    @Column
    public String ITEM_NAME;

    @Column
    public String DESCR;

    @Column
    public Long SUBITEM_OF;

    @Column
    public Long EXPIREABLE;

    @Column
    public Long FOREIGN_FLAG;

    @Column
    public Long UOM_NO;

    @Column
    public Long UOC_NO;

    @Column
    public String SP_TYPE;

    @Column
    public Long LVL_NO;

    @Column
    public Long ASSET_FLAG;

    @Column
    public Long SRL_FLAG;

    @Column
    public Long INITIAL_PRICE;

    @Column
    public String REORDER_TYPE;

    @Column
    public String BRAND;

    @Column
    public String MODEL_INFO;

    @Column
    public String ORIGIN;

    @Column
    public String GROUP_FLAG;

    @Column
    public Long COST_PER;

    @Column
    public Long NON_STOCK_FLAG;

    @Column
    public Long SL;

    @Column
    public Long PR;

    @Column
    public Long INV;

    @Column
    public Long FA;

    @Column
    public Long OO;

    @Column
    public Long PD;

    @Column
    public Long IGNOR_BUDGET;

    @Column
    public Long MANUFACTURER_NO;

    @Column
    public Long PUR_ACC_NO;

    @Column
    public Long PUR_RET_ACC_NO;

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
    public Long PACKING_UOM;

    @Column
    public Long WASTAGE_FLAG;

    @Column
    public Long PRD_OP_QTY;

    @Column
    public Long ITEMSIZE_NO;

    @Column
    public String COL7;

    @Column
    public String COL8;

    @Column
    public String COL9;

    @Column
    public String COL10;

    @Column
    public Long WASTAGE_ITEM_NO;

    @Column
    public Long SL_UOM_NO;

    @Column
    public Long PR_UOM_NO;

    @Column
    public Long INV_UOM_NO;

    @Column
    public Long PD_UOM_NO;

    @Column
    public Long EXCLUDE_REQ_FLAG;

    @Column
    public Long PACK_NO;

    @Column
    public String BATCH_ISSUE_TYPE;

    @Column
    public Long DISCOUNT_PER;

    @Column
    public String HS_CODE;

    @Column
    public Long REF_COMPANY_NO;

    @Column
    public String OLD_ITEM_NO;

    @Column
    public Long TRADE_ITEM_FLAG;

    @Column
    public Long COLOR_NO;

    @Column
    public Long CI_NO;

    @Column
    public Long PACKING_GROUP_FLAG;

    @Column
    public Long SRL_RANGE_FLAG;

    @Column
    public Long RATE_SHOW;

    @Column
    public Long DELIVERY_SL;

    @Column
    public Long BATCH_LENGTH;

    @Column
    public Long SERIAL_LENGTH;

    @Column
    public Long BKUP_SUBITEM_OF;

    @Column
    public String DISCOUNT_ON;

    @Column
    public Long DISCOUNT_AMOUNT;

    @Column
    public String STATUS;

    @Column
    public String DISCOUNT_TYPE;

    @Column
    public String OLD_GROUP_CODE;

    @Column
    public Long NO_WASTAGE_CONSUMPTION_FLG;

    @Column
    public Long STANDARD_COST;

    @Column
    public Long SALES_ACC_NO;

    @Column
    public Long SALES_RET_ACC_NO;

    @Column
    public Long INACTIVE_STAT;

    @Column
    public Long CONVERT_TO_ITEM_NO;

    @Column
    public String COMPOSITION;

    @Column
    public String CONSTRUCTION;

    @Column
    public String YARN_COUNT;

    @Column
    public String WEAVING;

    @Column
    public String WIDTH;

    @Column
    public Long VERSION_NO;

    @Column
    public String SHRINKAGE_DESC;

    @Column
    public String WEIGHT_BA;

    @Column
    public String WEIGHT;

    @Column
    public String COLOR;

    @Column
    public String WARP_CONSUMPTION;

    @Column
    public String WEFT_CONSUMPTION;

    @Column
    public Long T_ENDS;

    @Column
    public String SHRINKAGE_WIDTH;

    @Column
    public String D1;

    @Column
    public String E1;

    @Column
    public Long GR;

    @Column
    public Long CATEGORY_ID;

    @Column
    public Long UNIT_ID;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Double UNIT_CONVERTION;

    @Column
    public Long WEIGHT_UOM_NO;

    @Column
    public Long ITEM_TYPE;

    @Column
    public Long COSTHEAD_NO;

    @Column
    public String SHRINKAGE_AHW;

    @Column
    public String SHRINKAGE_WEFT_AHW;

    @Column
    public String FABRIC_TYPE;

    @Column
    public Long MC_PIC;

    @Column
    public Long REED_COUNT;

    @Column
    public Long BEAM_WIDTH;

    @Column
    public Long EPI;

    @Column
    public Long PPI;

    @Column
    public Long REED_ENDS;

    @Column
    public String YARN_TYPE;

    @Column
    public String FINISH;

    @Column
    public Long CATEGORY_NO;

    @Column
    public Long WITHOUT_RATE_FLAG;

    @Column
    public Long CONSUMPTION_UOM;

    @Column
    public String SKU_REL_WITH;

    @Column
    public Long SOURCE_REQUIRED;

    @Column
    public String SMP_CODE;

    @Column
    public Long CHECK_STAT;

    @Column
    public Date CHECK_DATE;

    @Column
    public Long CHECK_BY;

    @Column
    public Long APPROVE_STAT;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long APPROVED_BY;

    @Column
    public Long HAZARD_STAT;

    @Column
    public Long USE_AREA_FLAG;

    @Column
    public Long COST_HEAD_ID;

    @Column
    public Long WEIGHT_MU_ID;

    @Column
    public Long PACK_UNIT_ID;

    @Column
    public String WIDTH_OVERALL;

    @Column
    public String ELONGATION;

    @Column
    public String GROWTH;

    @Column
    public String RECOVERY_AW;

    @Column
    public String NLS_ITEM_NAME;

    @Column
    public Long CONVERSION_FACTOR;

    @Column
    public Long VAT;

    @Column
    public Long SD;

    @Column
    public Long COMMON_ITEM_FLAG;

    @Column
    public Double REED_WIDTH;

    @Column
    public String ANALYSIS_REF;

    @Column
    public String DESK_LOOM_REF;

    @Column
    public Long BARCODE_FLAG;

    @Column
    public String TEXTURE;

    @Column
    public String GAUGE;

    @Column
    public String FEATURE;

    @Column
    public String CERTIFICATION_NAME;

    @Column
    public String QUALITY;

    @Column
    public Long BRAND_NO;

    @Column
    public Long ORIGIN_NO;

    @Column
    public String ORIGIN_DETAILS;

    @Column
    public String ITEM_VISIBLE_TYPE;

    @Column
    public String PRINT_FLAG;

    @Column
    public String PRINT_DESIGN_NO;

    @Column
    public Long TILES_TYPE_NO;

    @Column
    public Long TILES_PRODUCTTYPE_NO;

    @Column
    public String ITEM_SIZE;

    @Column
    public String COLOR_CODE;

    @Column
    public Long ARCHIVE_FLAG;

    @Column
    public Long MINUTE_PER_KG;

    @Column
    public Long YARN_COUNT_TYPE;

    @Transient
    public List<InItemcomposition> IN_ITEMCOMPOSITION;

    @Transient
    public List<InItemcolorgroup> IN_ITEMCOLORGROUP;

    @Transient
    public List<InStoreitem> IN_STOREITEM;

    @Transient
    public List<InItemsource> IN_ITEMSOURCE;

    @Transient
    public List<InItemWiseProcess> IN_ITEM_WISE_PROCESS;

    
    @Transient
    public List<InItemConsumption> IN_ITEM_CONSUMPTION;


    @Transient
    public List<KnAccdefloc> GR_ACCDEFLOC;

    

    @Transient
    public List<InWastPcCal> IN_WAST_PC_CAL;

    @Transient
    public List<PrSetupProcess> PR_SETUP_PROCESS;



    



    //#IMPORT_SECTION#



}
