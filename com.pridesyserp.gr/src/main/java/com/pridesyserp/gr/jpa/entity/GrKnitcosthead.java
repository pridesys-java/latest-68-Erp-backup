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
@Table(name ="GR_KNITCOSTHEAD") 
public class GrKnitcosthead extends Model{ 

	@Id
	@Column(updatable = false)
	public Long KNITCOSTHEAD_NO;

	@Column
	public String KNIT_COSTHEAD_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public String DESCR;

	@Column
	public Long CALCULATION_TYPE;

	@Column
	public String RATE_ABBR;

	@Column
	public String COST_ABBR;

	@Column
	public Long GROUP_FLAG;

	@Column
	public Long SUB_COSTHEAD_NO;

	@Column
	public String COSTHEAD_SORT_NAME;

	@Column
	public Long INSTRUCTION_FLAG;

	
    //#IMPORT_SECTION#

} 
