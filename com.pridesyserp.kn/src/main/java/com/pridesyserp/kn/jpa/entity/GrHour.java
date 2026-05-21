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
@Table(name ="GR_HOUR") 
public class GrHour extends Model{ 

	@Id
	@Column(updatable = false)
	public Long HOUR_NO;

	@Column
	public Long PRODHOUR_NO;

	@Column
	public Double FLOOR_NO;

	@Column
	public String HOUR_NAME;

	@Column
	public Long SL_NO;

	@Column
	public Long ACTIVE_STATUS;

	@Column
	public String START_HOUR;

	@Column
	public String END_HOUR;

	@Column
	public Long END_HOUR_GRACE_SEC;

	
    
    //#IMPORT_SECTION#


} 
