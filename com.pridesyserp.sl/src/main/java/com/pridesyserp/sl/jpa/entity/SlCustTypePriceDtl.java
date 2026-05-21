package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_CUSTTYPEPRICEDTL")
public class SlCustTypePriceDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long CUSTYPEPRICEDTL_NO;

	@Column
	public Long CUSTYPEPRICE_NO;

	@Column
	public Long QTY_FROM;

	@Column
	public Long QTY_TO;

	@Column
	public Long DISCOUNT_PCT;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long VALUE_FROM;

	@Column
	public Long VALUE_TO;

}
