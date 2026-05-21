package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_DEFAULT_SETUP")
public class HrDefaultSetup extends Model {

	@Id
	@NotNull
	@Column
	public Long DEFAULT_SETUP_NO;

	@Column
	public Long HR_TYPE_NO;

	@Column
	public Long EMP_TYPE_NO;

	@Column
	public Long JOB_TYPE_NO;

	@Column
	public Long EMP_STATUS_NO;

	@Column
	public Long IS_MOVEMENT_NULL;

	@Column
	public Long ROSTER_GROUP_FLAG;

	@Transient
	public String HR_TYPE;

	@Transient
	public String EMP_TYPE;

}
