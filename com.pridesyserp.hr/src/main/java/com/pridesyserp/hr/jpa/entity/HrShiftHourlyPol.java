package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SHIFT_HOURLY_POL")
public class HrShiftHourlyPol extends Model {

	@Id
	@Column(updatable = false)
	public Long SHIFT_HOURLY_POL_NO;

	@TableId
	@Column(updatable = false)
	public String SHIFT_HOURLY_POL_ID;

	@Column
	public String TIME_TO;

	@Column
	public Long ELEMENT_POL_DTL_NO;

	@Column
	public Long WORKING_DAY_FLG;

	@Column
	public Long WEEKEND_FLG;

	@Column
	public Long ALTERNET_DAY_FLG;

	@Column
	public Long HOLIDAY_FLG;

	@Column
	public String TIME_FROM;

	@Column
	public Long TIME_FROM_INTERVAL;

	@Column
	public Long TIME_TO_INTERVAL;

	@Column
	public Long JOB_TYPE_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long SHIFT_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public String CAL_ON;

	@Column
	public Date PRESENT_TIME;

	@Column
	public Long WORK_HOUR;

	@Column
	public Double FIXED_AMT;

	@Column
	public String FORMULA_ON;

	@Column
	public Double FORMULA_DIVISION;

	@Column
	public Double FORMULA_MULTIPLY;

	@Column
	public Double ROUND_MIN;

	@Column
	public Double HOUR_COUNT_START;

	@Transient
	public String ELEMENT_NAME;
	
	@Transient
	public String SHIFT_ID;

	@Transient
	public String DTL_NAME;

	@Transient
	public String JOBTITLE;

	@Transient
	public String BU_NAME;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String JOB_TYPE;
	
	@Transient
	public String CAL_ON_NAME;

	@Transient
	public String FORMULA_ON_NAME;

}
