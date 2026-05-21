package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ITEMRETURNSRL")
public class GrItemreturnsrl extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMRETURNSRL_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String SERIAL_NO;

	@Column
	public Long ITEMRETURNDTL_NO;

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
	public Double PROD_NO;

	@Column
	public String BOX_NO;

	@Column
	public Long PKG_COUNT;

	@Column
	public String TRN_TYPE;

	@Column
	public Double BATCH_QTY;

	@Column
	public Long CURR_BU;

	@Column
	public Long BATCHGROUP_NO;

	@Column
	public Double PHY_BATCH_QTY;

	@Column
	public Long PHYREASON_NO;

	@Column
	public Long TRNMACHINEDTL_NO;

	@Column
	public Double PHY_ADJUSTED_RATE;

	@Column
	public Double ADJ_BATCH_DEC_RATE;

	@Column
	public Double ADJ_BATCH_INC_RATE;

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
	public Double WIDTH;

	@Column
	public String SHADE;

	@Column
	public Double PACK_QTY_MANUAL;

	@Column
	public Double PACK_UNIT_MANUAL;

	@Column
	public String SHRINKAGE;

	@Column
	public String P_SHADE;

	@Column
	public Double PROGRAM_NO;

	@Column
	public Double TO_LOCATION_NO;

	@Column
	public String TO_LOCATION_DESCRIPTION;

	@Column
	public Double PATTERN;

	@Column
	public String NOTE;

	@Column
	public String REF_ROLL_NO;

	@Column
	public Double REQD_SRL_NO;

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
	public Double REF_PATTERN;

	@Column
	public Double REF_WIDTH;

	@Column
	public Date MFG_DATE;

	@Column
	public Double GSM;

	@Column
	public Double GSM_AFTER_WASH;

	@Column
	public String BRAND;

	@Column
	public Long ORIGIN_NO;

	@Column
	public String LC_NO;

}
