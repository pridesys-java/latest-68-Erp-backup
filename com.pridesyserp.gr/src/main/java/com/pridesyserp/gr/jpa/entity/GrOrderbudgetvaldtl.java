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
@Table(name ="GR_ORDERBUDGETVALDTL") 
public class GrOrderbudgetvaldtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETVALDTL_NO;

	@Column
	public Long ORDERBUDGETVAL_NO;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public String ITEM_DESC;

	@Column
	public String USED_PLACE;

	@Column
	public String ITEM_COLOR;

	@Column
	public String COLOR_CODE;

	@Column
	public String NOMINEE_STATUS;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long EFFECTED_QTY;

	@Column
	public Double UNIT_CONSUM;

	@Column
	public Double WASTAGE_PC;

	@Column
	public Double RATE;

	@Column
	public Double AMOUNT;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double ADJUST_QTY;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Double UNIT_CONVERSION;

	//#IMPORT_SECTION#
} 
