package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EMPPAYROLLDTL")
public class HrEmppayrolldtl extends Model {

	@Id
	@Column(updatable = false)
	public Long EMPPAYROLLDTL_NO;

	@Column
	public Long EMPPAYROLL_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Double AMT;

	@Column
	public Double PER;

	@Column
	public String PERON;

	@Column
	public Double PROVISION_MONTH;

	@Column
	public Long ACTIVE;

	@Column
	public Double MAX_AMT;

	@Column
	public Double CASH_AMT;

	@Column
	public Double CHEQUE_AMT;

	@Column
	public Long CASH_RATIO;

	@Column
	public Long CHEQUE_RATIO;

	@Column
	public Long IS_GROSS;

	@Column
	public Long JTPAYROLL_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long FLAG_FOR_AREAR;

	@Column
	public Double PERCENT;

	@Column
	public Date END_DATE;

	@Column
	public Long MIN_AMT;

	@Transient
	public Double ACTUAL_AMT;

	@Transient
	public String LAB;
	@Transient
	public String EARNING;
	@Transient
	public String ELEMENT_NAME;
	@Transient
	public String IS_BASIC;
	@Transient
	public Long EFFECT_TYPE;
	@Transient
	public Long PARAM_GROSS;
	@Transient
	public Long GROSS1;
	@Transient
	public Long AMT1;

}
