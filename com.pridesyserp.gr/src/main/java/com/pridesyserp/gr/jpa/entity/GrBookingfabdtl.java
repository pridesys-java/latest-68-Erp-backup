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
@Table(name ="GR_BOOKINGFABDTL") 
public class GrBookingfabdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BOOKINGFABDTL_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long GMT_QTY;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double WIDTH;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long UOM_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public Long REQUIRED_QTY;

	@Column
	public Long MARKET_RATE;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public Long GSM;

	@Column
	public Long BOOKINGFABDTL_QTY;

	
    //#IMPORT_SECTION#

} 
