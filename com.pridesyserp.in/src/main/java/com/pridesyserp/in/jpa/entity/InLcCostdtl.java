package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_LC_COSTDTL")
public class InLcCostdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long LC_COSTDTL_NO;

	@Column
	public Long LC_COST_NO;

	@Column
	public Long PURCONTDTL_NO;

	@Column
	public Long TAX_LOAD;

	@Column
	public Long GRAVITY;

	@Column
	public Long ACTUAL;

	@Column
	public Long CONTRACT_PRICE;

	@Column
	public Long ORDER_RATE;

	@Column
	public Long BILL_DTL_NO;

}
