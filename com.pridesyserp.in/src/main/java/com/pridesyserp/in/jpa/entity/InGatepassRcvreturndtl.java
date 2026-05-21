package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_GATEPASS_RCVRETURNDTL")
public class InGatepassRcvreturndtl extends Model {

	@Id
	@Column(updatable = false)
	public Long GATEPASS_RCVRETURNDTL_NO;

	@Column
	public Long GATEPASS_RCVRETURN_NO;

	@Column
	public Long GATEPASS_RCVDTL_NO;

	@Column
	public Long QUANTITY;

	@Column
	public String REMARKS;

}
