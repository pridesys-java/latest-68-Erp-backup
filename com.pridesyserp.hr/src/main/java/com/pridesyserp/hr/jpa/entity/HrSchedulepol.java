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
@Table(name = "HR_SCHEDULEPOL")
public class HrSchedulepol extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long SCHDPOL_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long SHIFT_NO;

	@Column
	public Date SCHEDULE_DATE;

	@Column
	public String DESCR;

	@Column
	public Long ACTIVE_STATE;

	@Column
	public Date START_PERIOD;

	@Column
	public Date END_PERIOD;

	@Column
	public Long JOBLOC_NO;

	@Column
	public Long JOBGROUP_NO;

	@Column
	public Long DURATION_MASTER_POL_NO;

	@Column
	public Long DAY_MASTER_POL_NO;

	@Column
	public Long DD_STATUS_ALTERNET;

	@Column
	public Long CHK_RP;

	@Column
	public String REMARKS;
	
	@Column
	public Long FESTIV_HOLI_FLAG;
	
	@Column
	public Long HOME_OFFICE_FLAG;

	@Transient
	public String EMP_NAME;

	@Transient
	public String BU_NAME;

	@Transient
	public String JOBGROUP_NAME;

	@Transient
	public String SHIFT_NAME;

	@Transient
	public String JOBLOC_NAME;

	@Transient
	public Date ST_DATE;

	@Transient
	public Date V_DATE;

	@Transient
	public Date END_DATE;

	@Transient
	public Date SCHEDULE_FROM_DATE;

	@Transient
	public Date SCHEDULE_TO_DATE;

	@Transient
	public Date SCHEDULE_START_DATE;

	@Transient
	public String STATUS;

	@Transient
	public String DD_STATUS;

	@Transient
	public String SHIFT_ID;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String JOBTITLE;

	@Transient
	public Long Count;

	@Transient
	public Long IS_HOLIDAY;

	@Transient
	public String DAYSTATUS;

	@Transient
	public String DAY;

	@Transient
	public Long ROSTER_SHIFT_NO;

	@Transient
	public Long SYNC_OFF_DAY;

	@Transient
	public Long OFF_DAY;

	@Transient
	public String OFF_DAY_ID;

	@Transient
	public Long INCLUDING_HOLIDAY;

	@Transient
	public Long INCLUDING_WEEKEND;

	@Transient
	public Date CAL_DT;

	@Transient
	public Long SCH_ALTER_FLAG;

}
