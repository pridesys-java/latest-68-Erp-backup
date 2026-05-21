package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_INVOICEDISCOUNTHEAD")
public class HcInvoicediscounthead extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICEDISCOUNTHEAD_NO;

	@Column
	public String DISCOUNTHEAD_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public String DISCOUNT_TYPE;

	@Column
	public Long ACC_NO;

}
