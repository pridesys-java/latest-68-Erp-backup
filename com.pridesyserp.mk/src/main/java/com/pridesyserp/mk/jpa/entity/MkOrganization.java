package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "MK_ORGANIZATION")
public class MkOrganization extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_NO;

	@Column
	public String ORG_ID;

	@Column
	public String ORG_NAME;

	@Column
	public String ORG_ALIAS;

	@Column
	public Long TYPE_NO;

	@Column
	public Long ORG_TYPE_NO;

	@Column
	public Long INDUSTRY_NO;

	@Column
	public Long PARENT_ORG_NO;

	@Column
	public Long CONCERN_TYPE_NO;

	@Column
	public String ADDRESS;

	@Column
	public String ADD_DETAIL;

	@Column
	public Long ADD_UNION;

	@Column
	public Long ADD_THANA;

	@Column
	public Long ADD_DISTRICT;

	@Column
	public Long ADD_DIVISION;

	@Column
	public Long ADD_PROVINCE;

	@Column
	public Long ADD_COUNTRY;

	@Column
	public String ADD_LATITUDE;

	@Column
	public String ADD_LONGITUDE;

	@Column
	public String ORG_TEL;

	@Column
	public String ORG_MOBILE;

	@Column
	public String ORG_FAX;

	@Column
	public String ORG_EMAIL;

	@Column
	public String ORG_WEBSITE;

	@Column
	public Date ESTABLISHED;

	@Column
	public String FOUNDER_INFO;

	@Column
	public String ORG_CONTACT_PERSON;

	@Column
	public String ORG_CONTACT_PER_DTL;

	@Column
	public String ORG_CONTACT_NO;

	@Column
	public String ORG_CONTACT_EMAIL;

	@Column
	public String TIN_NO;

	@Column
	public String VAT_REG_NO;

	@Column
	public String LICENSE_NO;

	@Column
	public Long BS_REGION_NO;

	@Column
	public Long MKT_POSITION;

	@Column
	public Long REF_TYPE_NO;

	@Column
	public Long REF_EMP_NO;

	@Column
	public String REF_PER_NAME;

	@Column
	public String REF_PER_INFO;

	@Column
	public Date REF_DATE;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long BLOCKED_FLAG;

	@Column
	public Long BLOCKED_BY;

	@Column
	public Date BLOCKED_DATE;

	@Column
	public String BLOCKED_REASON;

	@Column
	public Long LEAD_GEN_BY;

	@Column
	public Date LEAD_GEN_DATE;

	@Column
	public Long FOLLOWUP_BY;

	@Column
	public Date FOLLOWUP_DATE;

	@Column
	public String KEY_CONTACT;

	@Column
	public String ORG_CAT;

	@Column
	public Long ORG_FOLLOWUP_ACTIONS_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long GROUP_FLAG;

	@Transient
	public List<MkOrgProjects> MK_ORG_PROJECTS;

	@Transient
	public List<MkGovEmp> MK_GOV_EMP;

	@Transient
	public List<MkOrgContactInfo> MK_ORG_CONTACT_INFO;

	@Transient
	public List<MkOrgAddress> MK_ORG_ADDRESS;

	@Transient
	public List<MkOrgManagement> MK_ORG_MANAGEMENT;

	@Transient
	public List<MkOrgPrideBusiness> MK_ORG_PRIDE_BUSINESS;

}
