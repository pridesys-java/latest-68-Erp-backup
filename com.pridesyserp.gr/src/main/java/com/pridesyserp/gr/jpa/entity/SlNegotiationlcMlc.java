package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_NEGOTIATIONLC_MLC")
public class SlNegotiationlcMlc extends Model {

	@Id
	@Column(updatable = false)
	public Long NEGOTIATIONLC_MLC_NO;

	@Column
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Long SALESCONTRACT_NO;

	@Column
	public Long RISD_AMT;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long NEG_AMT;

	@Column
	public Long NEG_CURRENCY_NO;

	@Column
	public Long NEG_EXCHANGE_RATE;

	@Column
	public Long ADVICEDTL_RISD_AMT;

	@Column
	public Long COST_NO;

	@Column
	public Long EXCHANGE_RATE_FC;

	@Transient
	public List<SlPaymentDiscountMlc> slPaymentDiscountMlc;

	@Transient
	public List<SlPayAdvicedtlMlc> slPayAdvicedtlMlc;

}
