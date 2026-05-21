package com.pridesyserp.fs.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_FAIRSHOPCUSTOMERTYPE")
public class SlFairshoopCustomertype extends Model {

	@Id
	@Column(updatable = false)
	public Long FAIRSHOPCUSTOMERTYPE_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long CUSTOMER_TYPE;

	@Column
	public Long ACTIVE_FLAG;

}
