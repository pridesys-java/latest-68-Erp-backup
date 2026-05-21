package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_GR_NOMINEE_INFO")
public class HrGrNomineeInfo extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long GR_NOMINEE_INFO_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String NOM_NAME;

	@Column
	public String NOM_RELATION;

	@Column
	public Long NOM_PER;

	@Column
	public String PE_ADDR1;

	@Column
	public String PE_ADDR2;

	@Column
	public String PE_ADDR3;

	@Column
	public Long PE_ADDR_COUNTRY;

	@Column
	public Long PE_ADDR_DIST;

	@Column
	public String PE_ADDR_POST;

	@Column
	public String PE_CARE_OF_ADDR;

	@Column
	public String PREFERED_ADDR;

	@Column
	public String PREFERRED_PHONE;

	@Column
	public String PR_ADDR1;

	@Column
	public String PR_ADDR2;

	@Column
	public String PR_ADDR3;

	@Column
	public Long PR_ADDR_COUNTRY;

	@Column
	public Long PR_ADDR_DIST;

	@Column
	public String PR_ADDR_POST;

	@Column
	public String PR_CARE_OF_ADDR;

	@Column
	public String GR_PREFERED_ADDR;

	@Column
	public String GR_PREFERRED_PHONE;

	@Column
	public String NOM_NAME_NLS;

	@Column
	public String NOM_RELATION_NLS;

	@Column
	public Long NOM_PER_NLS;

	@Column
	public String PR_ADDR1_NLS;

	@Column
	public String PR_ADDR2_NLS;

	@Column
	public String PR_ADDR3_NLS;

	@Column
	public String PR_CARE_OF_ADDR_NLS;

	@Column
	public String GR_PREFERED_ADDR_NLS;

	@Column
	public String GR_PREFERRED_PHONE_NLS;

	@Column
	public String PE_ADDR1_NLS;

	@Column
	public String PE_ADDR2_NLS;

	@Column
	public String PE_ADDR3_NLS;

	@Column
	public String PE_CARE_OF_ADDR_NLS;

	@Column
	public String PREFERED_ADDR_NLS;

	@Column
	public String PREFERRED_PHONE_NLS;

	@Column
	public String NOMINEE_NID;

	@Column
	public String PR_ADDR_POST_NLS;

	@Column
	public String NOM_PER_SPOUS_NLS;

	@Column
	public String NOM_PER_SPOUS_NID_NLS;

	@Column
	public Long NOM_AGE;

	@Column
	public String NOM_AGE_NLS;

}
