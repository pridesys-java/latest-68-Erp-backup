package com.pridesyserp.hr.jpa.entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "HR_OT_ADJUSTMENT")
public class HrOtAdjustment extends Model {
	@Id
	@Column(updatable = false)
	public Long ADJUSTMENT_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date ADJUST_DATE;

	@Column
	public Double ADJUST_HOUR;

	@Column
	public String ADJUST_TYPE;

	@Column
	public String DESCR;

	@Column
	public Long SHIFT_NO;

	@Column
	public Long APPROVED_BY;

	@Column
	public String ADJUST_SAL_OTH_FLAG;
	
	@Transient
	public String EMP_NAME_ID;
	
	@Transient
	public String APPROVED_BY_NAME;
}
