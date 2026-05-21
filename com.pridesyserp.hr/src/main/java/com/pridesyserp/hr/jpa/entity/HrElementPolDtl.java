package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ELEMENT_POL_DTL")
public class HrElementPolDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ELEMENT_POL_DTL_NO;

	@TableId
	@Column(updatable = false)
	public String ELEMENT_POL_DTL_ID;

	@Column
	public Long POL_RELIGION_NO;

	@Column
	public Long ELEMENT_POL_MST_NO;

	@Column
	public Long POL_COMPANY_NO;

	@Column
	public Long POL_JOB_LOC_NO;

	@Column
	public Long POL_HR_TYPE_NO;

	@Column
	public Long POL_JOB_TYPE_NO;

	@Column
	public Long POL_EMP_TYPE_NO;

	@Column
	public Long POL_BU_NO;

	@Column
	public Long POL_JOBTITLE_NO;

	@Column
	public Long POL_EMP_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long POL_GENDER_NO;

	@Column
	public Long POL_SCALE_NO;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String BU_NAME;

	@Transient
	public String JOBTITLE;

	@Transient
	public String JOB_TYPE;

	@Transient
	public String COMPANY_NAME;

	@Transient
	public String JOBLOC_NAME;

	@Transient
	public List<HrAitPol> DTL_LIST_AIT; // For HR1180

	@Transient
	public List<HrElementPolPayroll> DTL_LIST_PAYROLL; // For HR1177

	@Transient
	public List<HrBillAllowDedPol> DTL_LIST_DED_POLICY; // For HR1203

	@Transient
	public List<HrShiftHourlyPol> HR_SHIFT_HOURLY_POL; // For HR1145

}
