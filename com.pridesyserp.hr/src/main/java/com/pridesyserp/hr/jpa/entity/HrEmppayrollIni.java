package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EMPPAYROLL_INI")
public class HrEmppayrollIni extends Model {

	@Id
	@Column(updatable = false)
	public Long EMPPAYROLL_INI_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long EMP_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long INCREMENT_NO;

	@Column
	public Long TRANSFER_NO;

	@Column
	public Long GRADE_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long STEP_NO;

	@Column
	public Long CURR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long CASH_AMT;

	@Column
	public Long CHEQUE_AMT;

	@Column
	public Long CASH_RATIO;

	@Column
	public Long CHEQUE_RATIO;

	@Column
	public Long CASH_PAYMENT;

	@Column
	public Long CHEQUE_PAYMENT;

	@Column
	public Long GROSS;

	@Column
	public String CAL_BASIC_FROM_GROSS_FORMULA;

	@Column
	public Long POL_NO;

	@Column
	public Long APPROVED_BY;

	@Column
	public String PAYROLL_STATUS;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPROVE;

	@Column
	public Long APPSET_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long APPROVED_GROSS;

	@Column
	public Long EMPPAYROLL_NO;

	@Transient
	public List<HrEmppayrolldtlIni> HR_EMPPAYROLLDTL_INI;

}
