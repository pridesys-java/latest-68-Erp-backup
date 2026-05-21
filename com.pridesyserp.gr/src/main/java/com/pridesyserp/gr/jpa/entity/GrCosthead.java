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
@Table(name ="GR_COSTHEAD") 
public class GrCosthead extends Model{ 

	@Id
	@Column(updatable = false)
	public Long COSTHEAD_NO;

	@Column
	public String COSTHEAD_NAME;

	@Column
	public Double ORDER_SL;

	@Column
	public Long IF_MATRIAL_COST;

	@Column
	public Long COSTHEADTYPE_NO;

	@Column
	public Long ACTIVE_STATUS;

	@Column
	public Long COSTHEADGROUP_NO;

	
    //#IMPORT_SECTION#

} 
