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
@Table(name ="GR_PIDTL") 
public class GrPidtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PIDTL_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public String SEASON;

	@Column
	public Long QUANTITY;

	@Column
	public Double VALUE;

	@Column
	public Long ITEM_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Double ITEM_QTY;

	@Column
	public Long UOM_NO;

	@Column
	public Double UNIT_CONSUM;

	@Column
	public Double UNIT_RATE;

	@Column
	public Long GMT_ORDER_QTY;

	@Column
	public Long PIBOOKING_NO;

	@Column
	public Long ACTIVE_STATUS;

	@Column
	public Long OUR_REF_NO;

	@Column
	public String FILE_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public String HS_CODE;

	@Column
	public Long ORDERFABYARN_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public Long SERVICEGROUP_NO;

	
    
    
    //#IMPORT_SECTION#



} 
