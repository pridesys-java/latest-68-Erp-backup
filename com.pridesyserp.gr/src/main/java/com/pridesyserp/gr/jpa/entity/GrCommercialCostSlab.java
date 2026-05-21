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
@Table(name ="GR_COMMERCIAL_COST_SLAB") 
public class GrCommercialCostSlab extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SLAB_NO;

	@Column
	public Long MINIMUM_VALUE;

	@Column
	public Long MAXIMUM_VALUE;

	@Column
	public Double PCT;

	@Column
	public String REMARKS;

	@Column
	public Date SLAB_DATE;

	@Column
	public String SUPPLIER_TYPE;

	
    //#IMPORT_SECTION#

} 
