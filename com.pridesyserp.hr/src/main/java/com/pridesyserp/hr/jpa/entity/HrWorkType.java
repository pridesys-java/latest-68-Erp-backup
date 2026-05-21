package com.pridesyserp.hr.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "HR_WORK_TYPE")
public class HrWorkType extends Model {
	@Id
	@Column(updatable = false)
	public Long WORK_TYPE_NO;

	@Column
	public String WORK_TYPE_ID;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String WORK_TYPE;

	@Column
	public String NLS_WORK_TYPE;

}
