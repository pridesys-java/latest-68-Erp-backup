package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_TNAACTIVITYSUBGROUP") 
public class GrTnaactivitysubgroup extends Model{ 

	@Id
	@Column(updatable = false)
	public Long TNAACTIVITYSUBGROUP_NO;

	@Column
	public String ACTIVITYSUBGROUP_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public String DESCR;

	@Column
	public Long ACTIVE_FLAG;


    //#IMPORT_SECTION#

} 
