package com.pridesyserp.kn.jpa.entity;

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
@Table(name ="GR_DYEINGJOBDTL") 
public class GrDyeingjobdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DYEINGJOBDTL_NO;

	@Column
	public Long DYEINGJOB_NO;

	@Column
	public Long KNITPLANDTL_NO;

	@Column
	public Long KNITJOB_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double DIA;

	@Column
	public String BF_NO;

	@Column
	public String DESCR;

	@Column
	public Long RATE_PER_KG;

	@Column
	public Long DYEINGJOB_QTY;

	@Column
	public Long DYEINGJOB_VALUE;

	@Column
	public Long REF_DYEJOBCOLOR_NO;

	//#IMPORT_SECTION#
} 
