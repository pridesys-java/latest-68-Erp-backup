package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_PAYMENT_ADVICEDTL")
public class GrPaymentAdvicedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ADVICEDTL_NO;

	@Column
	public String ADVICEDTL_ID;

	@Column
	public Long ADVICE_NO;

	@Column
	public Long INVOICE_NO;

	@Column
	public String DESCR;

}
