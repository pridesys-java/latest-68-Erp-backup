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
@Table(name ="HR_LOAN_DISBURSE_MST") 
public class HrLoanDisburseMst extends Model{ 

	@Id
	@Column(updatable = false)
	public Long LOAN_DISBURSE_MST_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String BANK_ADVISE_NO;

	@Column
	public Date DISBURSE_DATE;

	
    //#IMPORT_SECTION#

} 
