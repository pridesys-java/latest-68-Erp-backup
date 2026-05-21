package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EARLYPOL")
public class HrEarlypol extends Model {

	@Id
	@Column(updatable = false)
	public Long EARLYPOL_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long JOB_LOC_NO;

	@Column
	public Long HR_TYPE_NO;

	@Column
	public Long JOB_TYPE_NO;

	@Column
	public Long EMP_TYPE_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String EARLY_DAY_TYPE;

	@Column
	public Double EARLY_DAY;

	@Column
	public Double EARLY_FROM;

	@Column
	public Double EARLY_TO;

	@Column
	public Double AMT;

	@Column
	public Double PER;

	@Column
	public String PERON;

	@Column
	public Double MAX_ALLOW_MIN;

	@Column
	public Double MAX_AMT;

	@Column
	public Long WORKING_DAY_ONLY;

	@Column
	public Long IS_DAY_SEQ;

	@Column
	public Long EFFECT_ON_ATTNBONUS;

	@Column
	public Double CASH_RATIO;

	@Column
	public Double CHEQUE_RATIO;

	@Column
	public Double PROVISION_MONTH;

	@Column
	public Date RULE_DATE;

	@Column
	public Double MAX_EARLY_APPROVE;

	@Column
	public Long EARLYEXIT_PENALTY_FLG;

	@Column
	public Long BREAK_TIME_EXCLUDE_FLAG;

	@Transient
	public String ELEMENT_NAME;

	@Transient
	public String DTL_NAME;

	@Transient
	public String BU_NAME_ORG;

	@Transient
	public String JOBTITLE;

	@Transient
	public String JOBLOC_NAME;
	@Transient
	public String HR_TYPE;

	@Transient
	public String EMP_NAME_ID;
	@Transient
	public String BU_NAME;
	@Transient
	public String EMP_TYPE;

	@Transient
	public String JOBTYPE;

}
