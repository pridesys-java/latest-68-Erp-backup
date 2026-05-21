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
@Table(name ="GR_PI_HS_CODE") 
public class GrPiHsCode extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PI_HS_CODE_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long HS_CODE_NO;

	//#IMPORT_SECTION#
} 
