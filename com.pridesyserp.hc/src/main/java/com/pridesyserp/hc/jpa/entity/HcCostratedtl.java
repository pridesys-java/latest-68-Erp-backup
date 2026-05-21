package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_COSTRATEDTL")
public class HcCostratedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long COSTRATEDTL_NO;

	@Column
	public Long COSTRATE_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public String FORMULA_TYPE;

	@Column
	public String ATTR_NAME;

	@Column
	public String ATTR_VALUE;

}
