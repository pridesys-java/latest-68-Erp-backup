package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_BUDGET_PAYMENTDTL")
public class AcBudgetPaymentDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long BUDGET_PAYMENTDTL_NO;

	@Column
	public Long BUDGET_PAYMENT_NO;

	@Column
	public Long SL_NO;

	@Column
	public Long ACC_NO;

	@Column
	public String SERVICE_TYPE;

	@Column
	public Double PROPOSED_PAY_AMT;

	@Column
	public String REMARKS;

	@Column
	public Double CLOSING_AMT;

	@Column
	public Double BILL_INHAND_AMT;

	@Column
	public Double PAYMENT_AMT;

	@Column
	public Double APPROVED_AMT;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

}
