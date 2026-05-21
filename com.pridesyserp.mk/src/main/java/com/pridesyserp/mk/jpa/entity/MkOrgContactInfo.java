package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_CONTACT_INFO")
public class MkOrgContactInfo extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_CONTACT_INFO_NO;

	@Column
	public Long ORG_NO;

	@Column
	public Long ORG_BU_TYPE_NO;

	@Column
	public Long ORG_BU_NO;

	@Column
	public String ORG_BU_NAME;

	@Column
	public String ORG_CONTACT_PERSON;

	@Column
	public String ORG_CONTACT_PER_DTL;

	@Column
	public String ORG_CONTACT_NO_TNT;

	@Column
	public String ORG_CONTACT_OFF_MOBILE;

	@Column
	public String ORG_CONTACT_PER_MOBILE;

	@Column
	public String ORG_CONTACT_EMAIL;

	@Column
	public Long CONTACT_TYPE;

	@Column
	public Long SERVICE_AGE;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long MAN_TYPE_NO;

	@Column
	public String JOBTITLE;

}
