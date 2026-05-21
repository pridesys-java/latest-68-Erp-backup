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
@Table(name ="GR_FABYARNDEMANDITEM") 
public class GrFabyarndemanditem extends Model{ 

	@Id
	@Column(updatable = false)
	public Long FABYARNDEMANDITEM_NO;

	@Column
	public Long FABYARNDEMAND_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Double WASTAGE_PCT;

	@Column
	public Double UNIT_CONSUM;

	//#IMPORT_SECTION#
} 
