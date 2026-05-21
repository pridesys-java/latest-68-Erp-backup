package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_JOBLOCATION")
public class HrJoblocation extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long JOBLOC_NO;

	@Column
	public String JOBLOC_NAME;

	@Column
	public Long DEFAULT_LOC_NO;
	
	@Column
	public String ADDRESS;
	
	@Column
	public String ADDRESS_NLS;
	
	@Column
	public String JOBLOC_NAME_NLS;

}
