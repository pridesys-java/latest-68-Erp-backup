package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_ADDITIONAL_INFO")
public class AdditionalInfoBangla extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long ADDITIONAL_INFO_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String HOUSE_OWNER_NAME_NLS;

	@Column
	public String CLOSE_RELATIVE_NAME_NLS;

	@Column
	public String FRIEND_NAME_NLS;

	@Column
	public String FRIEND_MOBILE_NLS;

	@Column
	public String HOUSER_OWNER_MOBILE_NLS;

	@Column
	public String RELATION_WITH_CLOSE_RELATIVE;

	@Column
	public String CLOSE_RELATIVE_MOBILE_NLS;

	@Column
	public String COMMISSIONER_NAME_NLS;

	@Column
	public String HAIR_OF_CHIN;

	@Column
	public Long INFO_RECEIVER_EMP_NO;

}
