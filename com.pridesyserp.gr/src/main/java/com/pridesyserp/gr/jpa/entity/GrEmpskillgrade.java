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
@Table(name ="GR_EMPSKILLGRADE") 
public class GrEmpskillgrade extends Model{ 

	@Id
	@Column(updatable = false)
	public Long EMPSKILLGRADE_NO;

	@Column
	public String EMPSKILLGRADE_ID;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public String GRADE;

	
    //#IMPORT_SECTION#

} 
