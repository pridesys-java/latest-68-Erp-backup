package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_JOBTITLE_GRADE")
public class HrJobtitleGrade extends Model {

	@Id
	@Column(updatable = false)
	public Long JOBTITLE_GRADE_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public String SALARY_GRADE;

	@Column
	public Long JOB_CONFIRM_MONTH;

	@Column
	public Long PF_OWN_CONT_PER;

	@Column
	public Double MIN_SALARY;
}
