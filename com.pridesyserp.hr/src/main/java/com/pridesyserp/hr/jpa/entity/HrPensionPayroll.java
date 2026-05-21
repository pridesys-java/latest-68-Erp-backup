package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_PENSION_PAYROLL") 
public class HrPensionPayroll extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_PAYROLL_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long PPO_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long BASIC;

	@Column
	public Long GROSS;

	@Column
	public Long PEN_PAYROLL_CATEGORY_NO;

	@Column
	public Long PENSION_INCREMENT_NO;

	@Transient
        public List<HrPensionPayrollDtl> HrPensionPayrollDtl;

    //#IMPORT_SECTION#

} 
