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
@Table(name ="GR_SMPTYPE") 
public class GrSmptype extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SMPTYPE_NO;

	@Column
	public String SMPTYPE_NAME;

	@Column
	public String SHORT_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public String NOTE;

	@Column
	public String TYPE;

	
    //#IMPORT_SECTION#

} 
