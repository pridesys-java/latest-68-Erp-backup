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
@Table(name ="GR_ORDERACCPO") 
public class GrOrderaccpo extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERACCPO_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public String ITEM_CODE_SPEC;

	//#IMPORT_SECTION#
} 
