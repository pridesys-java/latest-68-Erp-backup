package com.pridesyserp.gr.jpa.entity;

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
@Table(name ="GR_BUDGETCOMMISSIONDTL") 
public class GrBudgetcommissiondtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUDGETCOMMISSIONDTL_NO;

	@Column
	public Long ORDERBUDGET_NO;

	@Column
	public Long COMMISSION_NO;

	@Column
	public Double COMMISSION_PCT;

	
    //#IMPORT_SECTION#

} 
