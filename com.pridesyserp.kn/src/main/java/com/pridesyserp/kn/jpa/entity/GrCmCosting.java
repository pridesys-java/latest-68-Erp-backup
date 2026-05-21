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
@Table(name ="GR_CM_COSTING") 
public class GrCmCosting extends Model{ 

	@Id
	@Column(updatable = false)
	public Long CM_COSTING_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long SAM;

	@Column
	public Double PER_COST;

	@Column
	public Long BUYERSTYLE_NO;

	
    //#IMPORT_SECTION#

} 
