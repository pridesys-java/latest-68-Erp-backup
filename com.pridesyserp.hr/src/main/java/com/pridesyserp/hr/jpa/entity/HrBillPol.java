package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_BILL_POL")
public class HrBillPol extends Model {

	@Id
	@Column(updatable = false)
	public Long BILL_POL_NO;

	@Column
	public Long EXCLUDE_BREAK_TIME_FLAG;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public String BILL_POL_ID;

	@Column
	public Long EX_TRANSPORT_USER;

	@Column
	public Long CALCULATE_AS_CAL_MON;

	@Column
	public Long EX_LV_OSD;

	@Column
	public Long FLOOR_HOUR_FLAG;

	@Column
	public Long ROUND_HOUR_FLAG;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date PRESENT_TIME;

	@Column
	public Long ALLOW_AMT;

	@Column
	public Double PCT;

	@Column
	public String PCTON;

	@Column
	public Long DAYS;

	@Column
	public String DAYS_OF;

	@Column
	public String POLICY_ON;

	@Column
	public Long MONTHLY_COUNT;

	@Column
	public Long WORKING_DAY_FLG;

	@Column
	public Long WEEKEND_FLG;

	@Column
	public Long ALTERNET_DAY_FLG;

	@Column
	public Long HOLIDAY_FLG;

	@Column
	public Long DEFAULT_SHIFT;

	@Column
	public String CALC_ON;

	@Column
	public Double WORK_HOUR_FROM;

	@Column
	public Long JOB_TYPE_NO;

	@Column
	public Double WORK_HOUR_TO;

	@Column
	public Double WORK_HOUR;

	@Column
	public Double MAX_WORK_HOUR;

	@Column
	public Long AMT_SLAB;

	@Column
	public Long ELEMENT_POL_DTL_NO;

	@Column
	public Double WORK_HOUR_TO_2;

	@Column
	public Double WORK_HOUR_FROM_2;

	@Transient
	public String ELEMENT_NAME;

	@Transient
	public String JOBTITLE;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String BU_NAME;

	@Transient
	public String JOBTYPE;

}
