package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_INVOICEDTL")
public class SlIndInvoicedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long DOC_DTL_NO;

	@Column
	public Long DOC_NO;

	@Column
	public Long ORDER_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double GROSS_QTY;

	@Column
	public Double QTY;

	@Column
	public Double RATE;

	@Column
	public String DESTINATION;

	@Column
	public String PKTS_NO;

	@Column
	public Long INVOICEDTL_NO;

	@Column
	public Double ADJUSTMENT_QTY;

	@Column
	public Long UOM_NO;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Long IND_CONTDTL_NO;

	@Column
	public Double CONTRACT_UNIT_AMT;

	@Column
	public Double COM_UNIT_AMT;

	@Column
	public Double SP_AMOUNT;

}
