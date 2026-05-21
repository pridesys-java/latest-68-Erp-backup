package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_COSTDTL")
public class HcCostdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long COSTDTL_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public Double QUANTITY;

	@Column
	public Double RATE;

	@Column
	public String REMARKS;

}
