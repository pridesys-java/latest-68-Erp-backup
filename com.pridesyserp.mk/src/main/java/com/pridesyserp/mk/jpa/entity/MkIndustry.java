package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_INDUSTRY")
public class MkIndustry extends Model {

	@Id
	@Column(updatable = false)
	public Long INDUSTRY_NO;

	@Column
	public String INDUSTRY_NAME;

	@Column
	public Long BUSINESS_TYPE;

}
