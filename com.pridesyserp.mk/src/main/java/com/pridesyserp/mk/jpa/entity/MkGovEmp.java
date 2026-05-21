package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_GOV_EMP")
public class MkGovEmp extends Model {

	@Id
	@Column(updatable = false)
	public Long GOV_EMP_NO;

	@Column
	public String GOV_EMP_ID;

	@Column
	public Long GOV_NO;

	@Column
	public String EMP_NAME;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public String JOBTITLE;

	@Column
	public Long BU_NO;

	@Column
	public String BU_NAME;

	@Column
	public String OFFICE;

	@Column
	public String GENDER;

	@Column
	public String MARITAL_STATUS;

	@Column
	public Date DOB;

	@Column
	public String BLOOD_GROUP;

	@Column
	public String RELIGION;

	@Column
	public String PER_ADDRESS;

	@Column
	public String PRE_ADDRESS;

	@Column
	public String OFF_ADDRESS;

	@Column
	public String PHONE_PERSONAL;

	@Column
	public String PHONE_OFFICIAL;

	@Column
	public String MOBILE_PERSONAL;

	@Column
	public String MOBILE_OFFICIAL;

	@Column
	public String EMAIL_PERSONAL;

	@Column
	public String EMAIL_OFFICIAL;

	@Column
	public String FAX;

	@Column
	public String NID;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long ORG_NO;

	@Column
	public Long CONTACT_PERSON_NO;

}
