package com.pridesyserp.in.jpa.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEMSRL")
public class InItemsrl extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMSRL_NO;

	@Column
	public String LOT_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String SERIAL_NO;

	@Column
	public Long TRND_NO;

	@Column
	public String TRNTYPE_FLAG;

	@Column
	public String BATCH_NO;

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
	public String PHONE_NO;

	@Column
	public String CATEGORY;

	@Column
	public Long SERIES_NO;

	@Column
	public Long PROD_NO;

	@Column
	public String BOX_NO;

	@Column
	public Long PKG_COUNT;

	@Column
	public String TRN_TYPE;

	@Column
	public Long CURR_BU;

	@Column
	public Long BATCHGROUP_NO;

	@Column
	public Long PHYREASON_NO;

	@Column
	public Long TRNMACHINEDTL_NO;

	@Column
	public Date BATCH_EXPIRY_DATE;

	@Column
	public Date BATCH_RCV_DATE;

	@Column
	public String SERIAL_TO;

	@Column
	public String SERIAL_RANGE;

	@Column
	public String LOCATION_DESCRIPTION;

	@Column
	public Long LOCATION_NO;

	@Column
	public String ROLE;

	@Column
	public String FALL_POINT;

	@Column
	public Long WIDTH;

	@Column
	public String SHADE;

	@Column
	public Long PACK_QTY_MANUAL;

	@Column
	public Long PACK_UNIT_MANUAL;

	@Column
	public String SHRINKAGE;

	@Column
	public String P_SHADE;

	@Column
	public Long PROGRAM_NO;

	@Column
	public Long TO_LOCATION_NO;

	@Column
	public String TO_LOCATION_DESCRIPTION;

	@Column
	public Long PATTERN;

	@Column
	public String NOTE;

	@Column
	public String REF_ROLL_NO;

	@Column
	public Long REQD_SRL_NO;

	@Column
	public String SUPPLIER_BATCH_NO;

	@Column
	public Long REF_ITEMSRL_NO;

	@Column
	public String SUPPLIER_ROLL_NO;

	@Column
	public String REF_SHADE;

	@Column
	public String REF_SHRINKAGE;

	@Column
	public Long REF_PATTERN;

	@Column
	public Long REF_WIDTH;

	@Column
	public Long GSM_AFTER_WASH;

	@Column
	public Long GSM;

	@Column
	public Date MFG_DATE;

	@Column
	public String LC_NO;

	@Column
	public String BRAND;

	@Column
	public Long ASSET_NO;

	@Column
	public Long UNIT_RATE;

	@Column
	public Long BALE_QTY;

	@Column
	public Long AVG_WEIGHT;

	@Column
	public String STAPLE_LENGTH;

	@Column
	public Long NO_OF_BALE;

	@Column
	public Long ALLOCATION_NO;

	@Column
	public Long PCS_QTY;

	@Column
	public Long GREYFABSENDDTL_NO;

	@Column
	public Long FINISHFABSENDDTL_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long MANUFACTURER_NO;

	@Column
	public String MODEL_INFO;

	@Column
	public Long BRAND_NO;

	@Column
	public Long ORIGIN_NO;

	@Column
	public String BATCH_COLOR;

	@Column
	public Long YARNPACKPROD_NO;

	@Column
	public Long ITEMRETURNSRL_NO;

	@Column
	public Long KNITTINGPLAN_YARN_NO;

	@Column
	public Long PACK_QTY_MANUAL1;

	@Column
	public Long PACK_UNIT_MANUAL1;

	@Column
	public Long GROSS_QTY;

	@Column
	public Long DYEBATCH_NO;

	@Column
	public Long KNITTINGPLAN_NO;

	@Column
	public Long LENGTH;

	@Column
	public Long WEIGHT_PER_UNIT;

	@Column
	public Long CREATE_BATCH_NO;

	@Column
	public Long OLD_BATCH_NO;

	@Column
	public Long PROD_QUALITY_NO;

	@Column
	public Long ITEMBATCH_NO;

	@Column
	public Double BATCH_QTY;

	@Column
	public Double PHY_BATCH_QTY;

	@Column
	public Double PHY_ADJUSTED_RATE;

	@Column
	public Double ADJ_BATCH_DEC_RATE;

	@Column
	public Double ADJ_BATCH_INC_RATE;

	@Transient
	public Long SRL_RANGE_FLAG;

	@Transient
	public Double ISU_QTY;

	@Transient
	public Long TRNDTL_NO;

	@Transient
	public Long TRN_BU;

	@Transient
	public Long POST_ITEMSRL_NO;

	@Transient
	public Long ORIG_SQL_STATE;

	@Transient
	public Long ISU_START_NO;

	@Transient
	public Long ISU_END_NO;

	@Transient
	public Long TRN_NO;

	@Transient
	public Double QTY;

	@Transient
	public Date TRN_DATE;

	@Transient
	public Long P_NO;

	@Transient
	public Long LOC_NO;

	@Transient
	public Long SOURCE_NO;

	@Transient
	public Long V_SRL_NO;

	@Transient
	public String MSG_ITM_SRL;

	@Transient
	public Long SO_DTL_NO;

	@Transient
	public Long SRL_CURR_BU;

	@Transient
	public Long SRL_ITEM_NO;

	@Transient
	public String SRL_BATCH_NO;

	@Transient
	public String SRL_ROLE;

	@Transient
	public Long TRNTYPE_NO;

	@Transient
	public Long TEMP_REF_NO;

	@Transient
	public Long REF_TRND_NO;

	@Transient
	public Long SRL_FLAG;

	@JsonIgnore
	@Column(insertable = false)
	public String SS_UPLOADED_ON;

	@JsonIgnore
	@Column(insertable = false)
	public Long SS_IS_DELETED;

	@JsonIgnore
	@Column(insertable = false)
	public Long SS_IS_UPLOADED;

}
