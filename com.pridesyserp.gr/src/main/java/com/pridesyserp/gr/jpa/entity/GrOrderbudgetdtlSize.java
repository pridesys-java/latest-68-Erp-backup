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
@Table(name ="GR_ORDERBUDGETDTL_SIZE") 
public class GrOrderbudgetdtlSize extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETDTL_SIZE_NO;

	@Column
	public Long RATE;

	@Column
	public Long QTY;

	@Column
	public String GMT_SIZE;

	@Column
	public Long ORDERBUDGETVAL_NO;

	@Column
	public Long ORDERSIZE_NO;

	
    
    //#IMPORT_SECTION#


} 
