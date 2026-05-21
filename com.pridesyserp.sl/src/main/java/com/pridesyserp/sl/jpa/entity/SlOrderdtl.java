package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_ORDERDTL")
public class SlOrderdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long SO_DTL_NO;

	@Column
	public String COLOR_NAME;

	@Column
	public String DISPO_NO;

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
	public String ITEM_COLOR;

	@Column
	public String MODEL_INFO;

	@Column
	public Long BRAND_NO;

	@Column
	public Long ORIGIN_NO;

	@Column
	public String REMARKS;

	@Column
	public String ITEM_ID_DISPLAY;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Long TARE_QTY;

	@Column
	public Long MOISTURE_PCT;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long PROD_COMPANY_NO;

	@Column
	public Long PROD_UNIT_NO;

	@Column
	public Long PROD_LOCATION_NO;

	@Column
	public Long REF_SO_DTL_NO;

	@Column
	public Long PRODORDDTL_NO;

	@Column
	public Long REF_PIDTL_NO;

	@Column
	public Long REF_SI_DTL_NO;

	@Column
	public String ALT_ID_DISPLAY;

	@Column
	public String ALT_NAME_DISPLAY;

	@Column
	public Long REF_QNTY;

	@Column
	public Long PENDING_DO_VAL;

	@Column
	public Long CONTRACTDTL_NO;

	@Column
	public Long SUB_CONTRACTDTL_NO;

	@Column
	public Long SO_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double QNTY;

	@Column
	public Double RATE;

	@Column
	public Double REQ_QNTY;

	@Column
	public Long UOM_NO;

	@Column
	public String DESCR;

	@Column
	public Long PIDTL_NO;

	@Column
	public Long SI_DTL_NO;
	
	@Column
	public Long HC_ORDERDTL_NO;

}
