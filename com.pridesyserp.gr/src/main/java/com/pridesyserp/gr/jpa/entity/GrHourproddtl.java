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
@Table(name ="GR_HOURPRODDTL") 
public class GrHourproddtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long HOURPRODDTL_NO;

	@Column
	public Long HOURPROD_NO;

	@Column
	public Long HOUR_NO;

	@Column
	public String FROM_HOUR;

	@Column
	public String END_HOUR;

	@Column
	public Double RATE;

	//#IMPORT_SECTION#
} 
