package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_ITEMSRL")
public class SlInItemsrl extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMSRL_NO;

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
	public Long BATCH_QTY;

	@Column
	public Long CURR_BU;

	@Column
	public Long BATCHGROUP_NO;

	@Column
	public Long PHY_BATCH_QTY;

	@Column
	public Long PHYREASON_NO;

	@Column
	public Long TRNMACHINEDTL_NO;

	@Column
	public Long PHY_ADJUSTED_RATE;

	@Column
	public Long ADJ_BATCH_DEC_RATE;

	@Column
	public Long ADJ_BATCH_INC_RATE;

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
	public Long MODEL_INFO;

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

}
