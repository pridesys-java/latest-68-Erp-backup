package com.pridesyserp.ap.jpa.entity;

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
@Table(name ="AC_BUDGETDTL") 
public class AcBudgetdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUDGETDLT_NO;

	@Column
	public Long BUDGET_NO;

	@Column
	public Long INSTALLMENT_NO;

	@Column
	public Double RCV_AMT;

	@Column
	public String DESCR;

	@Column
	public Long QUARTER_NO;

	@Column
	public Long QTY;

	@Column
	public String TITLE;

	@Column
	public Long B_SL_NO;

	@Column
	public Long APPROVE_AMT;

//#IMPORT_SECTION#
} 
