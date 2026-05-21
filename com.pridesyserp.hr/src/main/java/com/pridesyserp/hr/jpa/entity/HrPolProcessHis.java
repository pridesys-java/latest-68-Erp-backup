package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_POL_PROCESS_HIS")
public class HrPolProcessHis extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long POL_PROCESS_HIS_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long POLEMPMASTER_NO;

	@Column
	public String DESCR;

	@Column
	public Date START_DATE;

	@Column
	public Date END_DATE;

	@Column
	public String PROCESS_TYPE;

}
