package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_PENSION_ELEMENT_POL_DTL") 
public class HrPensionElementPolDtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ELEMENT_POL_DTL_NO;

	@Column
	public String ELEMENT_POL_DTL_ID;

	@Column
	public Long ELEMENT_POL_MST_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long POL_COMPANY_NO;

	@Column
	public Long POL_PEN_PAYROLL_CATEGORY_NO;

	@Column
	public Long POL_GENDER_NO;

	@Column
	public Long POL_RELIGION_NO;

	@Column
	public Long POL_PPO_NO;

	//#IMPORT_SECTION#
} 
