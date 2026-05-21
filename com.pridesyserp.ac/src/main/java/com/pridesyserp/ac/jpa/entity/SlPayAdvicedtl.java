package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_PAY_ADVICEDTL")
public class SlPayAdvicedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ADVICEDTL_NO;

	@Column
	public String ADVICEDTL_ID;

	@Column
	public Long NEGOTIATION_NO;

	@Column
	public Long ADVICE_NO;

	@Column
	public Long INVOICE_NO;

	@Column
	public String DESCR;

	@Column
	public Long LOAN_AMOUNT;

	@Column
	public Long V_NO;

	@Column
	public Date GL_POST_DATE;

	@Column
	public Double REALIZED_VALUE;

	@Column
	public Long NEGOTIATION_MLC_NO;

}
