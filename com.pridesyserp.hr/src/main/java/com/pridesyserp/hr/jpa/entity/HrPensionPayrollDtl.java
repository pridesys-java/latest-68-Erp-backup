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
@Table(name ="HR_PENSION_PAYROLL_DTL") 
public class HrPensionPayrollDtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_PAYROLL_DTL_NO;

	@Column
	public Long PENSION_PAYROLL_NO;

	@Column
	public Long PENSION_ELEMENT_NO;

	@Column
	public Long AMT;

	@Column
	public Long PCT;

	@Column
	public String PCTON;

	@Column
	public Long MAX_AMT;

	@Column
	public Long MIN_AMT;

	@Column
	public Long PCT_FOR_SAL;
        
        @Column
        public Date EFFECTIVE_DATE;

	
    //#IMPORT_SECTION#

} 
