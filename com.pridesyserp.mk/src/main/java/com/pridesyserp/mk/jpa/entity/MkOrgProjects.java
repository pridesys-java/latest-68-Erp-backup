package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_PROJECTS")
public class MkOrgProjects extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJ_NO;

	@Column
	public String PROJ_ID;

	@Column
	public Long ORG_NO;

	@Column
	public Long CAT_NO;

	@Column
	public String PROJECT_TITLE;

	@Column
	public String PROJECT_SCOPE;

	@Column
	public Long LEAD_GEN_BY;

	@Column
	public Date LEAD_GEN_DATE;

	@Column
	public Long REF_EMP_NO;

	@Column
	public Date REF_DATE;

	@Column
	public Long REF_TYPE_NO;

	@Column
	public String REF_PER_NAME;

	@Column
	public String REF_PER_INFO;

	@Column
	public Long PROJECTSTATUS_NO;

	@Column
	public Long PROSPECTIVE_FLAG;

	@Column
	public Long FOLLOWUP_BY;

	@Column
	public Date FOLLOWUP_DATE;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public String ELEGIBLE_CRITERIA;

	@Column
	public Long PROCUREMENT_METHOD_NO;

	@Column
	public Long PARTICIPATION_TYPE;

	@Column
	public Long BUDGET_AMOUNT;

	@Column
	public String FUND_SOURCE;

	@Column
	public Date PROPOSAL_DATE;

	@Column
	public Long PROPOSAL_VALIDITY;

	@Column
	public Long TENDER_SECURITY_TYPE;

	@Column
	public Long TENDER_SECURITY_AMOUNT;

	@Column
	public String TENDER_SECURITY_DETAILS;

	@Column
	public Long PERFORMANCE_SECURITY_TYPE;

	@Column
	public Long PERFORMANCE_SECURITY_AMOUNT;

	@Column
	public String PERFORMANCE_SECURITY_DETAILS;

	@Column
	public Long CLOSE_FLAG;

	@Column
	public Date PROPOSAL_EXPIRE_DATE;

	@Column
	public String MARKETING_PERSON;

	@Column
	public String DESCR;

	@Column
	public String INFLUENCER;

	@Column
	public String CAPACITY;

	@Column
	public String BUDGET;

}
