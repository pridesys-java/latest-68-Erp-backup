package com.pridesyserp.hc.jpa.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.pridesyserp.core.model.Model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_COSTHEAD")
public class HcCosthead extends Model {

	@Id
	@Column(updatable = false)
	public Long COSTHEAD_NO;

	@Column
	public String COSTHEAD_NAME;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long COSTHEADCAT_NO;

	@OneToMany(mappedBy = "hcCosthead", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<HcCostrate> HC_COSTRATE = new ArrayList<>();

	@Transient
	public List<HcCostratedtl> HC_COSTRATEDTL;

}
