package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_FOLLOWUP_ACTIONS")
public class MkOrgFollowupActions extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_FOLLOWUP_ACTIONS_NO;

	@Column
	public String ACTION_NAME;

	@Column
	public String ACTION_CODE;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long PROJECT_IMPACT_FLAG;

	@Column
	public Long PROJECTSTATUS_NO;

	@Column
	public Long BUSINESS_TYPE;

}
