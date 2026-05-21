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
@Table(name ="GR_PISUGGBUDGET") 
public class GrPisuggbudget extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PISUGGBUDGET_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long ORDERBUDGET_NO;

	@Column
	public Long SUGGESTED_VAL;

	@Column
	public String DESCR;

	//#IMPORT_SECTION#
} 
