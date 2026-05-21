package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_PAYMENT_ADVICE")
public class GrPaymentAdvice extends Model {

	@Id
	@Column(updatable = false)
	public Long ADVICE_NO;

	@Column
	public String ADVICE_ID;

	@Column
	public Date DOC_DATE;

	@Column
	public Double CUSTOMER_NO;

	@Column
	public String BANK_REF_NO;

	@Column
	public String BANK_REF_TYPE;

	@Column
	public String DESCR;

	@Column
	public Long BANKDTL_NO;

	@Column
	public Double REALIZED_VALUE;

	@Column
	public Date REALIZED_DATE;

	@Column
	public Double ADVICE_TYPE;

	@Column
	public Double DUE_DAY;

	@Column
	public Date MATURITY_DATE;

	@Column
	public Double BANK_SUBMISSION_FLAG;

	@Column
	public Double PAYMENT_ADVICE_FLAG;

	@Column
	public Date DOCUMENT_SUBMIT_DATE;

	@Column
	public String PROCESS_TYPE;

	@Transient
	List<GrPaymentAdvicedtl> SL_PAYMENT_ADVICEDTL;
	
	@Transient
	List<SlPaymentDiscount> SL_PAYMENT_DISCOUNT;
}
