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
@Table(name = "HR_SALARY_BANK")
public class HrSalaryBank extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long SALARY_BANK_NO;

	@TableId
	@Column
	public String SALARY_BANK_ID;

	@Column
	public Long BANK_NO;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String BANK_CASH;

	@Column
	public Long ROUND_AMT;

	@Transient
	public String BRANCH_NAME;

}
