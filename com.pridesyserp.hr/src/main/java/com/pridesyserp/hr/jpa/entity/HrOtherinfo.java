package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_OTHERINFO")
public class HrOtherinfo extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long INFO_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String GRA_NOM_NAME;

	@Column
	public String GRA_NOM_RELATION;

	@Column
	public Long GRA_NOM_PER;

	@Column
	public String PF_NOM_NAME;

	@Column
	public String PF_NOM_RELATION;

	@Column
	public Long PF_NOM_PER;

	@Column
	public String GR_PE_ADDR1;

	@Column
	public String GR_PE_ADDR2;

	@Column
	public String GR_PE_ADDR3;

	@Column
	public Long GR_PE_ADDR_COUNTRY;

	@Column
	public Long GR_PE_ADDR_DIST;

	@Column
	public String GR_PE_ADDR_POST;

	@Column
	public String GR_PE_CARE_OF_ADDR;

	@Column
	public String GR_PREFERED_ADDR;

	@Column
	public String GR_PREFERRED_PHONE;

	@Column
	public String GR_PR_ADDR1;

	@Column
	public String GR_PR_ADDR2;

	@Column
	public String GR_PR_ADDR3;

	@Column
	public Long GR_PR_ADDR_COUNTRY;

	@Column
	public Long GR_PR_ADDR_DIST;

	@Column
	public String GR_PR_ADDR_POST;

	@Column
	public String GR_PR_CARE_OF_ADDR;

	@Column
	public String GR_PF_PREFERED_ADDR;

	@Column
	public String GR_PF_PREFERRED_PHONE;

	@Column
	public String PF_PE_ADDR1;

	@Column
	public String PF_PE_ADDR2;

	@Column
	public String PF_PE_ADDR3;

	@Column
	public Long PF_PE_ADDR_COUNTRY;

	@Column
	public Long PF_PE_ADDR_DIST;

	@Column
	public String PF_PE_ADDR_POST;

	@Column
	public String PF_PE_CARE_OF_ADDR;

	@Column
	public String PF_PREFERED_ADDR;

	@Column
	public String PF_PREFERRED_PHONE;

	@Column
	public String PF_PR_ADDR1;

	@Column
	public String PF_PR_ADDR2;

	@Column
	public String PF_PR_ADDR3;

	@Column
	public Long PF_PR_ADDR_COUNTRY;

	@Column
	public Long PF_PR_ADDR_DIST;

	@Column
	public String PF_PR_ADDR_POST;

	@Column
	public String PF_PR_CARE_OF_ADDR;

	@Column
	public String PF_PF_PREFERED_ADDR;

	@Column
	public String PF_PF_PREFERRED_PHONE;

	@Column
	public String GRA_NOM_NAME_NLS;

	@Column
	public String GRA_NOM_RELATION_NLS;

	@Column
	public Long GRA_NOM_PER_NLS;

	@Column
	public String PF_NOM_NAME_NLS;

	@Column
	public String PF_NOM_RELATION_NLS;

	@Column
	public Long PF_NOM_PER_NLS;

	@Column
	public String GR_PR_ADDR1_NLS;

	@Column
	public String GR_PR_ADDR2_NLS;

	@Column
	public String GR_PR_ADDR3_NLS;

	@Column
	public String GR_PR_CARE_OF_ADDR_NLS;

	@Column
	public String GR_PF_PREFERED_ADDR_NLS;

	@Column
	public String GR_PF_PREFERRED_PHONE_NLS;

	@Column
	public String GR_PE_ADDR1_NLS;

	@Column
	public String GR_PE_ADDR2_NLS;

	@Column
	public String GR_PE_ADDR3_NLS;

	@Column
	public String GR_PE_CARE_OF_ADDR_NLS;

	@Column
	public String GR_PREFERED_ADDR_NLS;

	@Column
	public String GR_PREFERRED_PHONE_NLS;

	@Column
	public String PF_PR_ADDR1_NLS;

	@Column
	public String PF_PR_ADDR2_NLS;

	@Column
	public String PF_PR_ADDR3_NLS;

	@Column
	public String PF_PR_CARE_OF_ADDR_NLS;

	@Column
	public String PF_PF_PREFERED_ADDR_NLS;

	@Column
	public String PF_PF_PREFERRED_PHONE_NLS;

	@Column
	public String PF_PE_ADDR1_NLS;

	@Column
	public String PF_PE_ADDR2_NLS;

	@Column
	public String PF_PE_ADDR3_NLS;

	@Column
	public String PF_PE_CARE_OF_ADDR_NLS;

	@Column
	public String PF_PREFERED_ADDR_NLS;

	@Column
	public String PF_PREFERRED_PHONE_NLS;

	@Column
	public String GRA_NOMINEE_NID;

	@Column
	public String PF_NOMINEE_NID;

	@Column
	public String PF_PR_ADDR_POST_NLS;

	@Column
	public String GRA_NOM_PER_SPOUS_NLS;

	@Column
	public String GRA_NOM_PER_SPOUS_NID_NLS;

	@Column
	public String PF_NOM_PER_SPOUS_NLS;

	@Column
	public String PF_NOM_PER_SPOUS_NID_NLS;

	@Column
	public String COMMISSIONER_NAME_NLS;

	@Column
	public String HOUSE_OWNER_NAME_NLS;

	@Column
	public String INFO_RECEIVER_NAME_NLS;

	@Column
	public String INFO_RECEIVER_DESIGN_NLS;

	@Column
	public String FRIEND_NAME_NLS;

	@Column
	public String CLOSE_RELATIVE_NAME_NLS;

	@Column
	public String FRIEND_MOBILE_NLS;

	@Column
	public String HOUSE_OWNER_MOBILE_NLS;

	@Column
	public String RELATION_WITH_CLOSE_RELATIVE;

	@Column
	public String CLOSE_RELATIVE_MOBILE_NLS;

	@Column
	public String SECOND_INFO_RECEIVER_DESIG_NLS;

	@Column
	public String SECOND_INFO_RECEIVER_NAME_NLS;

	@Column
	public String EMP_BEARD_AND_MUSTACHE;

	@Column
	public Long GRA_NOM_AGE;

	@Column
	public Long PF_NOM_AGE;

	@Column
	public String GRA_NOM_AGE_NLS;

	@Column
	public String PF_NOM_AGE_NLS;

	@Column
	public String HAIR_OF_CHIN;

	@Column
	public Long INFO_RECEIVER_EMP_NO;

}
