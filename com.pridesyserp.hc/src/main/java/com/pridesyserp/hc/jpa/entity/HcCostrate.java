package com.pridesyserp.hc.jpa.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_COSTRATE")
public class HcCostrate extends Model {

	@Id
	@Column(updatable = false)
	public Long COSTRATE_NO;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public Long PROD_TECHNIQUE_NO;

	@Column
	public Long PRODUCT_TYPE_NO;

	@Column
	public String DYED_FLAG;

	@Column
	public String BLEACHED_FLAG;

	@Column
	public Long BACKCOATING_NO;

	@Column
	public String QTY_FORMULA;

	@Column
	public String RATE_FORMULA;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "COSTHEAD_NO", insertable = false, updatable = false)
	@JsonBackReference
	private HcCosthead hcCosthead;

	@Transient
	List<HcCostratedtl> HC_COSTRATEDTL;

}
