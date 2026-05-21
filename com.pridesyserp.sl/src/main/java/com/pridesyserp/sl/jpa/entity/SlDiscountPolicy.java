package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_DISCOUNTPOLICY")
public class SlDiscountPolicy extends Model {

	@Id
	@Column(updatable = false)
	public Long DISCOUNTPOLICY_NO;

	@Column
	public Long AMOUNT_FROM;

	@Column
	public Long AMOUNT_TO;

	@Column
	public Long DIS_PCT;

	@Column
	public Long SALES_TYPE_NO;

	@Transient
	public String SALES_TYPE_NAME;

}
