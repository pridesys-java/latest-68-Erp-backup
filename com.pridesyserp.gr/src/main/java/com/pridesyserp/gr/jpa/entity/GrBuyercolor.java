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
@Table(name ="GR_BUYERCOLOR") 
public class GrBuyercolor extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUYERCOLOR_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public String COLOR;

	@Column
	public Long COLORGROUP_NO;

	@Column
	public String COLOR_CODE;

	@Column
	public String PENTONE_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String DESCR;

	@Column
	public Long ACTIVE_FLAG;

	//#IMPORT_SECTION#
} 
