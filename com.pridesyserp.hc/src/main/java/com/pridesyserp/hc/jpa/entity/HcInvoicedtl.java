package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_INVOICEDTL")
public class HcInvoicedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICEDTL_NO;

	@Column
	public Long INVOICE_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long INVOICE_QTY;

	@Column
	public Double RATE;

	@Column
	public Double AMOUNT;

	@Column
	public Long ORDER_SL;

}
