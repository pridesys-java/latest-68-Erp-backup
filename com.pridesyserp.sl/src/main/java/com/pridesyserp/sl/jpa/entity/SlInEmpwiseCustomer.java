package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_EMPWISE_CUSTOMER")
public class SlInEmpwiseCustomer extends Model {

	@Id
	@Column(updatable = false)
	public Long EMPWISECUST_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long PER;

	@Column
	public String CUSTOMER;

}
