package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ATTENDANCE")
public class HrAttendance extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long ATND_NO;

	@Column
	public Long IN_LONGITUDE;

	@Column
	public Long OUT_LATITUDE;

	@Column
	public Long OUT_LONGITUDE;

	@Column
	public Long IN_LATITUDE;

	@Column
	public Long EARLYEXIT_PENALTY_FLG;

	@Column
	public Long MANUAL_CORRECTION_FLG;

	@Column
	public Long C_DATE;

	@Column
	public Long EMP_NO;

	@Column
	public Long SHIFT_NO;

//	@Column
//	public Date IN_TIME;

	@Column(name = "IN_TIME")
	public Timestamp IN_TIME;

//	@Column
//	public Date OUT_TIME;

	@Column(name = "OUT_TIME")
	public Timestamp OUT_TIME;

	@Column
	public Date ATTN_DATE;

	@Column
	public Long LATE_STAT;

	@Column
	public String DAY_STAT;

	@Column
	public Date SHIFT_IN_TIME;

	@Column
	public Date SHIFT_OUT_TIME;

	@Column
	public Date BEFORE_GRACE_INTIME;

	@Column
	public Date AFTER_GRACE_INTIME;

	@Column
	public Long LATEENTRY_APPROVED;

	@Column
	public Long EARLYEXIT_APPROVED;

	@Column
	public Long APPROVED_BY;
	@Column
	public String LATEENTRY_REASON;

	@Column
	public String EARLYEXIT_REASON;

	@Column
	public String SS_CHECKED_ON;

	@Column
	public Double OT;

	@Column
	public Double OT_RATE_PER_HR;

	@Column
	public Double OT_AMT;

	@Column
	public Long HR_DATA;

	@Column
	public Long HR_DATA_PHR;

	@Column
	public Double HR_DATA_AMT;

	@Column
	public Long PAID_FLG;

	@Column
	public Date PAID_DATE;

	@Column
	public Long EL_AVAIL;

	@Column
	public String REMARKS_MANUAL_ATTEN;

	@Column
	public Long LATE_MIN;

	@Column
	public Double GATEPASS_APPROVED;

	@Column
	public String GATEPASS_REASON;

	@Column
	public Long EARLY_EXIT_MIN;

	@Column
	public Long APPROVED_BY_EARLY;

	@Column
	public Long APPROVED_BY_GATEPASS;

	@Column
	public Long SESSION_NO;

	@Column
	public Long MANUAL_SHIFT_ADJ_FLAG;

	@Transient
	public Long JOBTITLE_NO;

	@Transient
	public String STATUS;

	@Transient
	public Long SHOW_OT;

	@Transient
	public Long SHOW_OTH_OT;

	@Transient
	public Long SHOW_OTHER_OT;

	@Transient
	public String RET_TYPE;

	@Transient
	public Long ATTND_NO;

	@Transient
	public Date START_DT;

	@Transient
	public Date START_DATE;

	@Transient
	public Date END_DATE;

	@Transient
	public Date END_DT;

	@Transient
	public Date JOIN_DATE;

	@Transient
	public Date JOIN_TO_DATE;

	@Transient
	public Long JOBTYPE_NO;

	@Transient
	public Long EMP_TYPE;

	@Transient
	public Long LINE_NO;

	@Transient
	public Long JOB_TYPE_NO;

	@Transient
	public Long REMOVE_MISSING;

	@Transient
	public Long FLOOR_NO;

	@Transient
	public Long JOBLOC_NO;

	@Transient
	public Long HR_TYPE_NO;

	@Transient
	public Long HR_TYPE;

	@Transient
	public Long BU_NO;

	@Transient
	public Long CHK_BU_ALL;

	@Transient
	public String BU_NO_ALL;

	@Transient
	public Long SHIFT_MISMATCH;

	@Transient
	public Long HP;

	@Transient
	public Long WP;

	@Transient
	public Long LV;

	@Transient
	public Long PR;

	@Transient
	public Long INTIME_MISS;

	@Transient
	public Long OUTTIME_MISS;

	@Transient
	public Long MORE_OT_HR;

	@Transient
	public Long LESS_OT_HR;

	@Transient
	public String INTIME_BETWEEN_MIN_START;

	@Transient
	public String INTIME_BETWEEN_MIN_END;

	@Transient
	public String OUTTIME_BETWEEN_MIN_START;

	@Transient
	public String OUTTIME_BETWEEN_MIN_END;

	@Transient
	public Long ADJUSTED_HR;

	@Transient
	public String ADJUSTED_WITH;

	@Transient
	public String ADJUSTED_TYPE;

	@Transient
	public String ABSENT_ENTRY;

	@Transient
	public String OUT_STATUS;

	@Transient
	public String OUT_MSG;

	@Transient
	public Long JOBLOCATION_NO;

	@Transient
	public String EMP_NAME;

	@Transient
	public Long COMPANY_NO;

	@Transient
	public Long SUBORDINATE;

	@Transient
	public Long ACTIVE_STAT;

	@Transient
	public String TOKEN_NO;

	@Transient
	public String SHIFT_ID;

	@Transient
	public String APPROVED_BY_NAME;

	@Transient
	public String DURATION;

	@Transient
	public String DAY_FILTER_TYPE;

	@Transient
	public Map result;

	@Transient
	public Long EARLY_EXIT;

	@Transient
	public Long SCH_SHIFT_NO;

	@Transient
	public String SCH_SHIFT;

	@Transient
	public String JOBTITLE;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String BU_NAME;

	@Transient
	public String DAY;

	@Transient
	public Long GRANTSEARCHPRIV;

	@Transient
	public Date JOIN_ST_DATE;

	@Transient
	public Date JOIN_END_DATE;

	@Transient
	public Long JOB_TYPE;

	@Transient
	public String FILTER_TYPE;

	@Transient
	public Long P_COMPANY_NO;

	@Transient
	public String ATTN_STATUS;

	@Transient
	public Long APPROVE_STATUS;

	@Transient
	public String ADJUST_IN_TIME;

	@Transient
	public String ADJUST_OUT_TIME;

	@Transient
	public Long CHK_SELECT;

	@Transient
	public String SHIFT_IN_TIME_ST;

	@Transient
	public String SHIFT_OUT_TIME_ST;

	@Transient
	public String IN_TIME_ST;

	@Transient
	public String OUT_TIME_ST;

	@Transient
	public Date SCH_DATE;

	@Transient
	public String ATTN_DAY;

	@Transient
	public String SCH_SHIFT_ID;

	@Transient
	public Long P_SESSION_NO;

	@Transient
	public String MESSAGE;

	@Transient
	public String REASON_FOR_ABSENT;

	@Transient
	public String IN_TIME_FROM;

	@Transient
	public String IN_TIME_TO;

	@Transient
	public String OUTTIME_FORM;

	@Transient
	public String OUTTIME_TO;

	@Transient
	public String MULTI_EMP;

	@Transient
	public Date SCH_IN_TIME;

	@Transient
	public Date SCH_OUT_TIME;
	
	@Transient
	public String MULTI_SHIFT;
	
	@Transient
	public String MULTI_LOC;

	@Transient
	public List<HrMovement> DTL_LIST;

}
