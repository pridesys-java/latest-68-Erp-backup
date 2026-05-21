package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_PAYMENT_DISCOUNT")
public class SlPaymentDiscount extends Model {

	@Id
	@Column
	public Long DISCOUNT_NO;

	@Column
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Long ADVICE_NO;

	@Column
	public Long DISCOUNT_HEAD_NO;

	@Column
	public Long DISCOUNT_VALUE;

	@Column
	public String DESCR;

	@Column
	public Long NEGOTIATION_NO;

	@Transient
	public String DISCOUNT_NAME;

}
