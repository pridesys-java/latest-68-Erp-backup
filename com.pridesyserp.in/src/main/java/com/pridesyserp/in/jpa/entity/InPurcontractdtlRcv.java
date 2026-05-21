package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PURCONTRACTDTL_RCV")
public class InPurcontractdtlRcv extends Model {

	@Id
	@Column(updatable = false)
	public Long PURCONTRACTDTL_RCV_NO;

	@Column
	public String PURCONTRACTDTL_RCV_ID;

	@Column
	public Long PURCONTDTL_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long RCV_QTY;

	@Column
	public String DELIVERY_PLACE;

	@Column
	public Date RCV_DATE;

	@Column
	public Long NO_OF_BALE;

	@Column
	public Date ETD;

	@Column
	public String EXPECTED_DEL_PLACE;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public String SHIPPING_PORT;

	@Column
	public String BL_NO;

	@Column
	public Date BL_SHIPMENT_DATE;

	@Column
	public Date ETA;

	@Column
	public Date IGM_DATE;

	@Column
	public Date BERTHING_DATE;

	@Column
	public Long PORT_ARRIVAL_NO;

	@Column
	public Date DEL_DATE;

	@Column
	public Long NO_OF_BALE_ARR;

	@Column
	public Long NO_OF_CONTAINER;

	@Column
	public Date DOC_RCV_DATE;

	@Column
	public Date DOC_SENT_DATE_MAIL;

	@Column
	public Date DOC_SENT_DATE_ORIGINAL;

	@Column
	public String INSPECTION_CONTROLER;

	@Column
	public String DEPO_OFF_DOCK;

	@Column
	public String REMARKS;

	@Column
	public Long BILL_DTL_NO;

	@Column
	public Date PHYTOSANITARY_DATE;

}
