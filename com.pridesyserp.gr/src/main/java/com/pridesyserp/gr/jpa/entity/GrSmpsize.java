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
@Table(name ="GR_SMPSIZE") 
public class GrSmpsize extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SMPSIZE_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public Long QUANTITY;

	@Column
	public String REMARKS;

	@Column
	public String COLOR;

	@Column
	public Long SMPSTYLE_NO;

	
    //#IMPORT_SECTION#

} 
