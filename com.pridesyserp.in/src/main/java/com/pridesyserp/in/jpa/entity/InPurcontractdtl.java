package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURCONTRACTDTL")
public class InPurcontractdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PURCONTDTL_NO;

	@Column
	public Long ITEM_DISCOUNT;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long PORT_ARRIVAL_NO;

	@Column
	public Long RCV_QTY;

	@Column
	public String BL_NO;

	@Column
	public Long NO_OF_BALE;

	@Column
	public Long NO_OF_CONTAINER;

	@Column
	public Date BL_SHIPMENT_DATE;

	@Column
	public Date IGM_DATE;

	@Column
	public Date BERTHING_DATE;

	@Column
	public Date DOC_RCV_DATE;

	@Column
	public Date DOC_SENT_DATE_MAIL;

	@Column
	public Date DOC_SENT_DATE_ORIGINAL;

	@Column
	public Date DEL_DATE;

	@Column
	public String INSPECTION_CONTROLER;

	@Column
	public String DEPO_OFF_DOCK;

	@Column
	public String REMARKS;

	@Column
	public String DEL_PLACE;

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
	public Long BRAND_NO;

	@Column
	public Long ORIGIN_NO;

	@Column
	public String HS_CODE;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Double QTY;

	@Column
	public Double RATE;

	@Column
	public String ORDER_NO;

	@Column
	public String DESTINATION;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public Long UOM_NO;

	@Column
	public Double PER_PACK_UOC_QNTY;

	@Column
	public Long SUPPOFFERDTL_NO;

	@Column
	public Date SHIPMENT_VALIDITY_DATE;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Date ETA_DATE;

	@Column
	public Date ETD_DATE;

	@Transient
	public String ITEM_ID;

	@Transient
	public String UOM_SHORT;
	@Transient
	public String UOC_SHORT;

	@Transient
	public String ITEM_NAME;

	@Transient
	public String DESCR;

	@Transient
	public String Brand;
	@Transient
	public String Model;

	@Transient
	public String MODEL_INFO;

	@Transient
	public String MANUFACTURER_NAME;

	@Transient
	public String ORIGIN;

	@Transient
	public Double TOTAL_IN_BASIC;
	@Transient
	public Double TOTAL;
	@Transient
	public Double ADJUSTMENT_AMOUNT;
	@Transient
	public String SHORT_NAME;
	@Transient
	public Double GRAND_TOTAL_AMOUNT_BASE;
	@Transient
	public Double GRAND_TOTAL_AMOUNT;
	@Transient
	public Double TOTAL_AMOUNT_BASE;

	@Transient
	public Double TOTAL_AMOUNT;

	@Transient
	public List<InPurcontractdtlRcv> IN_PURCONTRACTDTL_RCV;

}
