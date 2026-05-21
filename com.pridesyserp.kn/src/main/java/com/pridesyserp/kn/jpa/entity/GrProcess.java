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
@Table(name ="GR_PROCESS") 
public class GrProcess extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PROCESS_NO;

	@Column
	public String PROCESS_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_STATUS;

	@Column
	public Long PROCESS_WISE_USED;

	@Column
	public Long PARTS_FLAG;

	@Column
	public Long WOVEN_FLAG;

	@Column
	public Long KNIT_FLAG;

	@Column
	public Long SWEATER_FLAG;

	@Column
	public Long JACKET_FLAG;

	
    //#IMPORT_SECTION#

} 
