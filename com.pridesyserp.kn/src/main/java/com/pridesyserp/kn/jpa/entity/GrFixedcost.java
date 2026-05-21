package com.pridesyserp.kn.jpa.entity;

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
@Table(name ="GR_FIXEDCOST") 
public class GrFixedcost extends Model{ 

	@Id
	@Column(updatable = false)
	public Long FIXEDCOST_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Double MONTHLY_EMP_COST;

	@Column
	public Double FIXED_COST;

	
    //#IMPORT_SECTION#

} 
