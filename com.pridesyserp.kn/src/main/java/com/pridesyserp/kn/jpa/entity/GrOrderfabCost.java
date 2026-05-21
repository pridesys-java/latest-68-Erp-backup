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
@Table(name ="GR_ORDERFAB_COST") 
public class GrOrderfabCost extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERFAB_COST_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ORDERFAB_COSTHEAD_NO;

	@Column
	public Double COST_RATE;

	
    //#IMPORT_SECTION#

} 
