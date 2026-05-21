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
@Table(name ="GR_CUTCAUSEGROUP") 
public class GrCutcausegroup extends Model{ 

	@Id
	@Column(updatable = false)
	public Long CUTCAUSEGROUP_NO;

	@Column
	public String CUTCAUSEGROUP_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

	
    //#IMPORT_SECTION#

} 
