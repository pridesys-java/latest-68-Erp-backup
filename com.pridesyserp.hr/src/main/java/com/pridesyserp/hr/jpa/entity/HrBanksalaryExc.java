package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_BANKSALARY_EXC")
public class HrBanksalaryExc extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long BANKSALARY_EXC_NO;

	@TableId
	@Column(updatable = false)
	public String BANKSALARY_EXC_ID;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Double MAX_BANK_AMT;

	@Column
	public Long BANKSALARY_EXC_MST_NO;

	@Column
	public String GENDER;

	@Column
	public Double MAX_BANK_AMT_FROM;

	@Column
	public Double MAX_BANK_AMT_TO;

	@Transient
	public String BU_NAME_ORG;

	@Transient
	public String JOBTITLE;

	@Transient
	public String EMP_NAME_ID;

}
