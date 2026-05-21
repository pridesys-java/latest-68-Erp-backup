package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_FSGRATUITYRULE_DURA_SLAB")
public class HrFsgratutyruleDuraSlab extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long GRATUITYRULE_DURA_SLAB_NO;

	@Column
	public Long GRATUITYRULE_NO;

	@Column
	public Long DURATION_FROM;

	@Column
	public Long DURATION_TO;

	@Column
	public Long DAY_YEAR_ADD;

}
