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
@Table(name ="GR_BUYERSTYLE") 
public class GrBuyerstyle extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUYERSTYLE_NO;

	@Column
	public String BUYERSTYLE_ID;

	@Column
	public Long BUYER_NO;

	@Column
	public String STYLE;

	@Column
	public Long OG_NO;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long GMT_ITEM_NO;

	@Column
	public Long BUYERDEPT_NO;

	@Column
	public Long STYLE_WEIGHT;

	@Column
	public Long WEIGHT_UOM_NO;

	@Column
	public Long YARN_RATE;

	@Column
	public Long KNITTING_RATE;

	@Column
	public Long DYEING_RATE;

	@Column
	public Long CMT_RATE;

	@Column
	public Long WASTAGE_PCT;

	@Column
	public Long MISC_PCT;

	@Column
	public Long ALLOWANCE;

	@Column
	public Date SPEC_UPDATE_DATE;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long AMENDMENT_BY;

	@Column
	public Long RATE_UOM_NO;

	@Column
	public Long RATE_UOM_CONVERSION;

	@Column
	public Long LYCRA_ITEM_NO;

	@Column
	public Long NECK_RIB_GSM;

	@Column
	public Long CM_COST;

	@Column
	public Long TRIMS_COST;

	@Column
	public Long FAB_CATEGORY_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long PAYMODE_NO;

	@Column
	public Long GSM_MIN;

	@Column
	public Long GSM_MAX;

	@Column
	public String YARN_COUNT;

	@Column
	public Long PRODUCT_TYPE;

	@Column
	public Long NECK_RIB_GSM_MIN_TOLARANCE;

	@Column
	public Long NECK_RIB_GSM_MAX_TOLARANCE;

	
    
    //#IMPORT_SECTION#


} 
