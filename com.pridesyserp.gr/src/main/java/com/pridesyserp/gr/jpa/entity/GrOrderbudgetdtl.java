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
@Table(name ="GR_ORDERBUDGETDTL") 
public class GrOrderbudgetdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETDTL_NO;

	@Column
	public Long ORDERBUDGET_NO;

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

	@Column
	public Double QTN_RATE;

	@Column
	public Double QTN_UNIT_CONSUM;

	@Column
	public Double QTN_WASTAGE_PC;

	@Column
	public Long ORDER_SL;

	@Column
	public Double PROCESS_LOSS_PCT;
        
        @Column
	public Double MATERIAL_RATE;

	@Column
	public Double GSM;

	//#IMPORT_SECTION#
} 
