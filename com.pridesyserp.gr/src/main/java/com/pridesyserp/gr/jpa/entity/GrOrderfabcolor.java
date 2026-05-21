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
@Table(name ="GR_ORDERFABCOLOR") 
public class GrOrderfabcolor extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERFABCOLOR_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public Double RATE;

	@Column
	public Long UNIT_CONSUM;

	@Column
	public Long GSM;

	//#IMPORT_SECTION#
} 
