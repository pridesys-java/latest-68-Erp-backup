package com.pridesyserp.hr.jpa.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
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
@Table(name = "HR_SHIFTDTL")
public class HrShiftdtl extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long SHIFTDTL_NO;

	@Column
	public Long SHIFT_NO;

	@Column
	public String DESCR;

	@Column
	public Long SHIFT_INSEC;

	@Column
	public Long SHIFT_OUTSEC;

	@Column
	public Double INSEC_BEFOREGRACE;

	@Column
	public Double INSEC_AFTERGRACE;

	@Column
	public Date APPLIED_DATE;

	@Column
	public Long OT_START_MIN;

	@Column
	public Long INTERVAL_DAY;

	@Column
	public Long MAX_INSEC_BEFOREOUTTIME;

	@Column
	public Long DEDUCT_MIN;

	@Column
	public Long BREAK_TIME_START;

	@Column
	public Long BREAK_TIME_END;

	@Column
	public Long EARLY_OT_START;

	@Column
	public String SECOND_ROUNDING_TYPE;

	@Column
	public Long BREAK_TIME_START2;

	@Column
	public Long BREAK_TIME_END2;

	@Column
	public Date END_DATE;

	@Column
	public Long LATE_EXCEPTION;

	@Column
	public Long EARLY_EXCEPTION;

	@Column
	public Long INSEC_OUT_TIME_GRACE;

	@Transient
	public String IN_TIME;

	@Transient
	public String OUT_TIME;

	@Transient
	public String BREAK_TIME_END2_SS;

	@Transient
	public String BREAK_TIME_END_SS;

	@Transient
	public String BREAK_TIME_START2_SS;

	@Transient
	public String BREAK_TIME_START_SS;

	@Transient
	public String EARLY_OT_START_SS;

	@Transient
	public String ALLOW_ENTRY_TIME;

	@Transient
	public String INMIN_AFTER_GRACE;

	@Transient
	public String INMIN_BEFORE_GRACE;

	@Transient
	public String DEFAULT_SHIFT;

}
