package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EXPERIENCE")
public class HrExperience extends Model {

	@Id
	@Column(updatable = false)
	public Long EXP_NO;

	@Column
	public String COMPANY_NAME;

	@Column
	public String COMPANY_TYPE;

	@Column
	public String POST;

	@Column
	public String DEPT;

	@Column
	public String RESPONSIBILITY;

	@Column
	public String ACHIEVEMENT;

	@Column
	public String PHONE;

	@Column
	public String EMAIL;

	@Column
	public String CONTACT_PERSON;

	@Column
	public Long EMP_NO;

	@Column
	public String COMPANY_ADDRESS;

	@Column
	public Long APP_NO;

	@Column
	public Date START_DATE;

	@Column
	public Date END_DATE;

	@Column
	public Long ROLL_NO;

	@Column
	public Long CAND_EXPERIENCE_NO;

	@Transient
	public Long TILL_DATE_FLA;

}
