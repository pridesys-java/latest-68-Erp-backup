package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_SALESCONTRACTDTL")
public class SlSalescontractdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long CONTDTL_NO;

	@Column
	public Long CONTRACT_NO;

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
	public String AGENCY_COM_TYPE;

	@Column
	public Double AGENCY_COMMISSION;

	@Column
	public Double FAGENCY_COMMISSION;

	@Column
	public String DESTINATION;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public Double CNF_COMMISSION;

	@Column
	public Double AGENCY_AMT_PCT;

	@Column
	public Double FAGENCY_AMT_PCT;

	@Column
	public Double PIDTL_NO;

	@Column
	public Double PER_PACK_UOC_QNTY;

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
	public Long ORDERTYPE_NO;

	@Column
	public Long DESIGN_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Double DISCOUNT_PC;

	@Column
	public Long INACTIVE_STAT;

	@Column
	public Long REF_CONTDTL_NO;

	@Column
	public String NEW_REPLACE;

	@Column
	public Long PI_NO;

	@Column
	public Double RATE_CONVERSION;

	@Column
	public Long COMM_PO_NO;

	@Column
	public String ITEM_COLOR;

}
