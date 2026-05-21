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
@Table(name ="HR_LOANADVPAY_APPROVAL") 
public class HrLoanadvpayApproval extends Model{ 

	@Id
	@Column(updatable = false)
	public Long APPROVAL_NO;

	@Column
	public Long LOANADVPAY_ORDER_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String APRV_FLAG;

	@Column
	public String DESCR;

	@Column
	public Double STATUS_NO;

	@Column
	public String STATUS_NAME;

	@Column
	public Long APPSET_TEMPLATE_NO;

	@Column
	public Long MENDATORY_FLAG;

	
    
    //#IMPORT_SECTION#


} 
