package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_PROJECTSTATUS")
public class MkOrgProjectStatus extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJECTSTATUS_NO;

	@Column
	public String PROJECTSTATUS_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long BUSINESS_TYPE;

}
