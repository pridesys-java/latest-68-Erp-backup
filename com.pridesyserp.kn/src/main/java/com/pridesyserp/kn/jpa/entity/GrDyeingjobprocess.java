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
@Table(name ="GR_DYEINGJOBPROCESS") 
public class GrDyeingjobprocess extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DYEINGJOBPROCESS_NO;

	@Column
	public Long DYEPROCESS_NO;

	@Column
	public Long DYEINGJOB_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public String DESCR;

	//#IMPORT_SECTION#
} 
