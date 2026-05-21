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
@Table(name ="GR_ALLOW_BOOKCOMPANY") 
public class GrAllowBookcompany extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ALLOW_NO;

	@Column
	public String ALLOW_ID;

	@Column
	public Long USER_NO;

	@Column
	public Long ALLOW_COMPANY_NO;

	@Column
	public Long ACTIVE_STAT;

	
    
    //#IMPORT_SECTION#


} 
