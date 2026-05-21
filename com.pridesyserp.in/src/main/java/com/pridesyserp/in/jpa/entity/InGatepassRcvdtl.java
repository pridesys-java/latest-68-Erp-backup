package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_GATEPASS_RCVDTL")
public class InGatepassRcvdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long GATEPASS_RCVDTL_NO;

	@Column
	public Long GATEPASS_RCV_NO;

	@Column
	public Long GENGATEPASSDTL_NO;

	@Column
	public Long QUANTITY;

	@Column
	public String REMARKS;

	@Column
	public Long ITEM_NO;

}
