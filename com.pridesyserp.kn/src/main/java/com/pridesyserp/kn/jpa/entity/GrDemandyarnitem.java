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
@Table(name ="GR_DEMANDYARNITEM") 
public class GrDemandyarnitem extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DEMANDYARNITEM_NO;

	@Column
	public Long FABYARNDEMAND_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String COLOR;

	@Column
	public String COLOR_CODE;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Long UOM_NO;

	@Column
	public Double GMT_QTY;

	@Column
	public Long REF_ITEM_NO;

	@Column
	public Date ENTRY_DATE;

	@Column
	public Double ACTUAL_REQUIRED_QTY;

	@Column
	public Double WASTAGE_PCT;

	@Column
	public Double DEMAND_QTY;

	//#IMPORT_SECTION#
} 
