package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EMP_DUAL_CHARGE")
public class HrAppDualCharge extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long EMP_DUAL_CHARGE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Date ST_DATE;

	@Column
	public Date END_DATE;

	@Column
	public Long BU_NO;

	@Transient
	public String BU_NAME;

	@Transient
	public String JOBTITLE;

}
