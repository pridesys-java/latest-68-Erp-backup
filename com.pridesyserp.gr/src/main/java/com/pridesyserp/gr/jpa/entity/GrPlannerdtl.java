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
@Table(name ="GR_PLANNERDTL") 
public class GrPlannerdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PLANNERDTL_NO;

	@Column
	public Long PLANNER_NO;

	@Column
	public Long LINE_NO;

	//#IMPORT_SECTION#
} 
