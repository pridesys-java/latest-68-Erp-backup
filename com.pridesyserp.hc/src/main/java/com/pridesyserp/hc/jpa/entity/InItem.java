package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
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
	public Double INITIAL_PRICE;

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
	public Double PRD_OP_QTY;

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
	public Double DISCOUNT_PER;

	@Column
	public String HS_CODE;

	@Column
	public Long REF_COMPANY_NO;

	@Column
	public String OLD_ITEM_NO;

	@Column
	public Double TRADE_ITEM_FLAG;

	@Column
	public Double COLOR_NO;

	@Column
	public Double CI_NO;

	@Column
	public Double PACKING_GROUP_FLAG;

	@Column
	public Double SRL_RANGE_FLAG;

	@Column
	public Double RATE_SHOW;

	@Column
	public Double DELIVERY_SL;

	@Column
	public Double BATCH_LENGTH;

	@Column
	public Double SERIAL_LENGTH;

	@Column
	public Double BKUP_SUBITEM_OF;

	@Column
	public String DISCOUNT_ON;

	@Column
	public Double DISCOUNT_AMOUNT;

	@Column
	public String STATUS;

	@Column
	public String DISCOUNT_TYPE;

	@Column
	public String OLD_GROUP_CODE;

	@Column
	public Double NO_WASTAGE_CONSUMPTION_FLG;

	@Column
	public Double STANDARD_COST;

	@Column
	public Double SALES_ACC_NO;

	@Column
	public Double SALES_RET_ACC_NO;

	@Column
	public Long INACTIVE_STAT;

	@Column
	public Double CONVERT_TO_ITEM_NO;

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
	public Double VERSION_NO;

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
	public Double T_ENDS;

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
	public Double MC_PIC;

	@Column
	public Double REED_COUNT;

	@Column
	public Double BEAM_WIDTH;

	@Column
	public Long EPI;

	@Column
	public Long PPI;

	@Column
	public Double REED_ENDS;

	@Column
	public String YARN_TYPE;

	@Column
	public String FINISH;

	@Column
	public Double CATEGORY_NO;

	@Column
	public Double WITHOUT_RATE_FLAG;

	@Column
	public Double CONSUMPTION_UOM;

	@Column
	public String SKU_REL_WITH;

	@Column
	public Double SOURCE_REQUIRED;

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
	public Double COST_HEAD_ID;

	@Column
	public Double WEIGHT_MU_ID;

	@Column
	public Double PACK_UNIT_ID;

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
	public Double VAT;

	@Column
	public Double SD;

	@Column
	public Long COMMON_ITEM_FLAG;

	@Column
	public Double REED_WIDTH;

	@Column
	public Double VAL;

	@Column
	public String ANALYSIS_REF;

	@Column
	public String DESK_LOOM_REF;

	@Column
	public Double BARCODE_FLAG;

	@Column
	public Double BALE_FLAG;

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
	public String ITEM_VISIBLE_TYPE;

	@Column
	public String COLOR_CODE;

	@Column
	public Long ARCHIVE_FLAG;

	@Column
	public Long KN;

	@Column
	public Double MINUTE_PER_KG;

	@Column
	public Double PRINT_DESIGN_NO;

	@Column
	public Long PRINT_FLAG;

	@Column
	public String ORIGIN_DETAILS;

	@Column
	public Long TILES_PRODUCTTYPE_NO;

	@Column
	public String ITEM_SIZE;

	@Column
	public Long EXPIRY_MAIL_FLAG;

	@Column
	public Double EXPIRY_MAIL_LEAD_DAY;

	@Column
	public Long DIA;

	@Column
	public String CARRYING_CAPACITY;

	@Column
	public Long REED_COUNT_PER;

	@Column
	public Long TILES_TYPE_NO;

	@Column
	public Long YARN_COUNT_TYPE;

	@Column
	public String C1;

	@Column
	public Double SUPPLIER_NO;

	@Column
	public Long FLAMMABLE_FLAG;

	@Column
	public Long ITEM_TYPE_NO;

	@Column
	public Long ITEM_TAG_NO;

	@Column
	public Long FLAMMABLE_FLAG2;

	@Column
	public String CAPACITY_VALUE;

	@Column
	public Double OLD_PRODUCT_ID;

	@Column
	public String SIZE_VALUE;

	@Column
	public String SHORT_NAME;

	@Column
	public Long BY_PRODUCT_FLAG;

	@Column
	public Long PACKING_ITEM_FLAG;

	@Column
	public Double FINISH_EPI;

	@Column
	public Double FINISH_PPI;

	@Column
	public Double REED_SPACE;

	@Column
	public String TENSIL_WARP;

	@Column
	public String TENSIL_WEFT;

	@Column
	public String TEAR_WARP;

	@Column
	public String TEAR_WEFT;

	@Column
	public Double RPM;

	@Column
	public String DYEING_TYPE;

	@Column
	public String LOOM_TYPE;

	@Column
	public String PRINT_TYPE;

	@Column
	public Double GREIGE_EPI;

	@Column
	public Double GREIGE_PPI;

	@Column
	public Long SAMPLEDYING_NO;

	@Column
	public Double GREIGE_WIDTH;

	@Column
	public Long PROD_TECHNIQUE_NO;

	@Column
	public Double WARP_COUNT;

	@Column
	public Double WEFT_COUNT;

	@Column
	public Double BASE_GSM;

	@Column
	public String FRINGING_SIZE;

	@Column
	public Double WARP_PCT;

	@Column
	public Double WEFT_PCT;

	@Column
	public Double WARP_QTY;

	@Column
	public Double WEFT_QTY;

	@Column
	public Date DEVELOPMENT_DATE;

	@Column
	public String DESIGN;

	@Column
	public Double SIZE_LENGTH;

	@Column
	public Long SIZE_LENGTH_UOM;

	@Column
	public Double SIZE_WIDTH;

	@Column
	public Long SIZE_WIDTH_UOM;

	@Column
	public Double WARP_LENGTH;

	@Column
	public Long WARP_LENGTH_UOM;

	@Column
	public Double BEFORE_SHRINKAGE;

	@Column
	public Double AFTER_SHRINKAGE;

	@Column
	public String HEM_SIZE;

	@Column
	public String HEM_DESCRIPTION;

	@Column
	public Double FINAL_GSM;

	@Column
	public Long PRODUCT_TYPE_NO;

	@Column
	public String DYED_FLAG;

	@Column
	public String BLEACHED_FLAG;

	@Column
	public Long BACKCOATING_NO;

	@Column
	public Double CARE_LEBEL;

	@Column
	public Double OTHER_LEBEL;

	@Column
	public Double PRODUCTIVITY;

	@Column
	public String DELIVERY_MODE;

	@Column
	public Double LEAD_TIME;

	@Column
	public Double POLYPACK;

	@Column
	public Double CARTON;

	@Column
	public Double MONTHLY_EXPECTED_WAGE;

	@Column
	public Double TRANSPORT_NO;

	@Column
	public Double SHIPING_MARK;

	@Column
	public String SHRINKAGE_PCT;

	@Column
	public Long EDGE_FINISHING_TYPE;

	@Column
	public Long DELMODE_NO;

	@Transient
	public String PD_UOM_NAME;

	@Transient
	public List<InItemConsumption> IN_ITEM_CONSUMPTION;

	@Transient
	public List<InStoreitem> IN_STOREITEM;

	@Transient
	public List<InItemWiseProcess> IN_ITEM_WISE_PROCESS;

	@Transient
	public List<InItemConsumption> IN_ITEM_WISE_CHEMICAL;

}
