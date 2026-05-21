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
@Table(name ="GR_BBLCDUEDAYS") 
public class GrBblcduedays extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BBLCDUEDAYS_NO;

	@Column
	public Date EFECTIVE_FROM_DATE;

	@Column
	public Date EFECTIVE_TO_DATE;

	@Column
	public Long EFECTIVE_DAYS;

	@Column
	public String MATURITY_TYPE;

	
    //#IMPORT_SECTION#

} 
