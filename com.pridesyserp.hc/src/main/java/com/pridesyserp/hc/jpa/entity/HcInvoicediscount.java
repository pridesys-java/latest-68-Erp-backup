package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_INVOICEDISCOUNT")
public class HcInvoicediscount extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICEDISCOUNT_NO;

	@Column
	public Long INVOICE_NO;

	@Column
	public String INVOICEDISCOUNTHEAD_NO;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public Double DISCOUNT_VAL;

}
