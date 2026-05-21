package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_ORDERACCSIZEDTL") 
public class GrOrderaccsizedtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERACCSIZEDTL_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public String ITEM_SIZE;

	@Column
	public Double RATE;

	@Column
	public Double UNIT_CONSUM;

	
    //#IMPORT_SECTION#

} 
