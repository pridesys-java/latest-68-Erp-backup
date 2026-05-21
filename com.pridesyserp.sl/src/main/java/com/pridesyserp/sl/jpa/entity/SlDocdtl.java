package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DOCDTL")
public class SlDocdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long DOC_DTL_NO;

	@Column
	public Long DOC_NO;

	@Column
	public String ORDER_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long GROSS_QTY;

	@Column
	public Long QTY;

	@Column
	public Long RATE;

	@Column
	public String DESTINATION;

	@Column
	public String PKTS_NO;

	@Column
	public Long INVOICEDTL_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long SI_NO;

	@Column
	public Long ADJUSTMENT_QTY;

	@Column
	public Long PIDTL_NO;

	@Column
	public Long INVOICE_NO;

}
