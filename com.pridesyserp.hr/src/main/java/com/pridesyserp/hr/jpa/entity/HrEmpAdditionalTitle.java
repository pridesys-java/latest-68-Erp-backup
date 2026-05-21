package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EMP_ADDITIONAL_TITLE")
public class HrEmpAdditionalTitle extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long EMP_ADDITIONAL_TITLE_NO;

	@Column
	public String ADDITIONAL_TITLE;

	@Column
	public String ADDITIONAL_TITLE_NLS;

	@Column
	public String GRADE;

}
