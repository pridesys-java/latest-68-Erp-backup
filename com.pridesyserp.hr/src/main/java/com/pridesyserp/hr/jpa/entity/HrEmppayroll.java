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
@Table(name = "HR_EMPPAYROLL")
public class HrEmppayroll extends Model {

	@Id
	@Column(updatable = false)
	public Long EMPPAYROLL_NO;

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
	public Double EXCHANGE_RATE;

	@Column
	public Double CASH_AMT;

	@Column
	public Double CHEQUE_AMT;

	@Column
	public Long CASH_RATIO;

	@Column
	public Long CHEQUE_RATIO;

	@Column
	public Long CASH_PAYMENT;

	@Column
	public Long CHEQUE_PAYMENT;

	@Column
	public Double GROSS;

	@Column
	public String CAL_BASIC_FROM_GROSS_FORMULA;

	@Column
	public Long POL_NO;

	@Transient
	public List<HrEmppayrolldtl> DTL_LIST;

	@Transient
	public Long SCALE_NO;
	@Transient
	public Long CHK_COPY;
	@Transient
	public Long OVERWRITE;
	@Transient
	public Date JOBTITLE_DATE;
	@Transient
	public String EMP_NAME_ID;
	@Transient
	public Double GROSS1;

	@Transient
	public Double AMT;
	@Transient
	public Double AMT1;
	@Transient
	public Double PER;

	@Transient
	public String PERON;
	@Transient
	public Double MAX_AMT;
	@Transient
	public String EARNING;

	@Transient
	public Long EFFECT_TYPE;

	@Transient
	public Long GROSS_AMT;
	@Transient
	public Long CNT;

	@Transient
	public Long ACTIVE;

	@Transient
	public Date PAYROLL_DATE;

	@Transient
	public Long CREATE_PAYROLL;

	@Transient
	public Long ELEMENT_NO;
	@Transient
	public Long PROVISION_MONTH;

	@Transient
	public Long ACTUAL_AMT;

	@Transient
	public String ELEMENT_NAME;

	@Transient
	public Double PARAM_GROSS;

	@Transient
	public String CUR_ID;

	@Transient
	public Double BASIC;

	@Transient
	public Double CASH_AMT_DTL;

	@Transient
	public Double CHEQUE_AMT_DTL;

	@Transient
	public Long CASH_RATIO_DTL;

	@Transient
	public Long CHEQUE_RATIO_DTL;

	@Transient
	public String EMP_ID;

}
