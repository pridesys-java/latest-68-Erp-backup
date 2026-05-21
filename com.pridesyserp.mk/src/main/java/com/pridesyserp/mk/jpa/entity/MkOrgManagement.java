package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_MANAGEMENT")
public class MkOrgManagement extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_MANAGEMENT_NO;

	@Column
	public Long ORG_NO;

	@Column
	public Long ROLE_TYPE_NO;

	@Column
	public Long MAN_TYPE_NO;

	@Column
	public String PERSON_NAME;

	@Column
	public String DESIGNATION;

	@Column
	public String PERSON_DTL;

	@Column
	public String CONTACT_NO_TNT;

	@Column
	public String CONTACT_MOBILE_OFF;

	@Column
	public String CONTACT_MOBILE_PER;

	@Column
	public String CONTACT_EMAIL;

	@Column
	public Long ACTIVE_FLAG;

}
