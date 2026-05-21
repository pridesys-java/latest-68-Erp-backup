package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_FOLLOWUP_SCH")
public class MkOrgFollowupSch extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_FOLLOWUP_SCH_NO;

	@Column
	public Long ORG_NO;

	@Column
	public String CONTACT_PERSON;

	@Column
	public Long ORG_FOLLOWUP_ACTIONS_NO;

	@Column
	public String ACTION_DETAILS;

	@Column
	public Date FOLLOWUP_DATE;

	@Column
	public Long FOLLOWUP_EMP_NO;

	@Column
	public String ADDITIONAL_EMP;

	@Column
	public Date ACTION_DATE;

	@Column
	public Long ACTION_EMP_NO;

	@Column
	public String ACTION_DETAIL_MSG;

	@Column
	public Long GOAL_ACHIEVE;

	@Column
	public String COMMUNICATION_MEDIUM;

	@Column
	public String COMMUNICATION_OTHER_DESCR;

	@Column
	public Long PROJ_NO;

	@Column
	public Long BUSINESS_TYPE;

	@Column
	public Long CONTACT_PERSON_NO;

	@Column
	public Long REF_ORG_FOLLOWUP_SCH_NO;

}
