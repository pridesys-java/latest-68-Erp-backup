package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_DURATIONPOL_MASTER")
public class HrDurationpolMaster extends Model {

	@Id
	@Column(updatable = false)
	public Long MASTER_POL_NO;

	@Column
	public String POL_NAME;

	@Column
	public String DESCR;

	@Column
	public Long WEEK_HOLY_DAY_TYPE;

	@Column
	public String WEEK_HOLY_DAY;

	@Column
	public Long POL_HOUR;

	@Transient
	public List<HrDurationpol> DTL_LIST;

	@Transient
	public String SHIFT_ID;

}
