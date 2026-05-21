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
@Table(name ="GR_COMMISSION") 
public class GrCommission extends Model{ 

	@Id
	@Column(updatable = false)
	public Long COMMISSION_NO;

	@Column
	public String COMMISSION_NAME;

	@Column
	public String COMMISSION_SHORT;

	@Column
	public Long ACTIVE_FLAG;

	
    //#IMPORT_SECTION#

} 
