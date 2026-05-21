package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_PAYMENT_DISCOUNT_MLC")
public class SlPaymentDiscountMlc extends Model {

	@Id
	@Column(updatable = false)
	public Long DISCOUNT_MLC_NO;

	@Column
	public Long ADVICE_NO;

	@Column
	public Long DISCOUNT_HEAD_NO;

	@Column
	public Long DISCOUNT_VALUE;

	@Column
	public String DESCR;

	@Column
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Long NEGOTIATIONLC_MLC_NO;

}
