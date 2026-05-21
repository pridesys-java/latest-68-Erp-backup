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
@Table(name ="GR_PROJECTIONFAB") 
public class GrProjectionfab extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PROJECTIONFAB_NO;

	@Column
	public Long PROJECTION_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_DESC;

	@Column
	public String NOTE;

	@Column
	public Double WIDTH;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String NOMINEE_STATUS;

	@Column
	public Double ACT_CONSUMP;

	@Column
	public Double WASTAGE_PC;

	@Column
	public Double TOTAL_CONSUMP;

	@Column
	public Long UOM_NO;

	@Column
	public Double UNIT_RATE;

	@Column
	public Long USEDPLACE_NO;

	
    //#IMPORT_SECTION#

} 
