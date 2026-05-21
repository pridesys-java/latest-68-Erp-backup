package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_MANUAL_EMPPAYROLL")
public class HrManualEmppayroll {

	@Id
	@Column
	public Long EMP_NO;

	@Column
	public String EMP_ID;

	@Column
	public Double GROSS;

	@Column
	public Long CASH;

	@Column
	public Long CHEQUE;

	@Column
	public Long EMPPAYROLL_NO;

	@Column
	public Long COMPANY_NO;

}
