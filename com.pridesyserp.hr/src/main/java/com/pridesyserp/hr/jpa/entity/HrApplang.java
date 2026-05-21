package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_APPLANG")
public class HrApplang extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long APPLANG_NO;

	@Column
	public String LANG_NAME;

	@Column
	public String READING;

	@Column
	public String WRITING;

	@Column
	public String SPEAKING;

	@Column
	public Long EMP_NO;

	@Column
	public Long APP_NO;

	@Column
	public Long CAND_LANG_NO;

}
