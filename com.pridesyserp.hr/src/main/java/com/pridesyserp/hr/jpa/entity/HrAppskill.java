package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_APPSKILL")
public class HrAppskill extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long APPSKILL_NO;

	@Column
	public String SKILL_NAME;

	@Column
	public Long APP_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String DESCR;

	@Column
	public String SKILL_LEVEL;

	@Column
	public String EXP_YEARS;

	@Column
	public String LAST_USED;

	@Column
	public Long CAND_SKILL_NO;

}
