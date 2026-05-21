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
@Table(name ="GR_QTNOFFER") 
public class GrQtnoffer extends Model{ 

	@Id
	@Column(updatable = false)
	public Long QTNOFFER_NO;

	@Column
	public Long QTN_NO;

	@Column
	public Long OFFER_NO;

	@Column
	public Date OFFER_DATE;

	@Column
	public Long OFFER_PRICE;

	@Column
	public Long OFFER_UNIT;

	@Column
	public Long STATUS;

	@Column
	public String REMARKS;

	//#IMPORT_SECTION#
} 
