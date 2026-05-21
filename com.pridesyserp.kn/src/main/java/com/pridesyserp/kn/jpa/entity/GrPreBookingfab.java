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
@Table(name ="GR_PRE_BOOKINGFAB") 
public class GrPreBookingfab extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PRE_BOOKINGFAB_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public Long WIDTH;

	@Column
	public String ITEM_COLOR;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double BOOK_QTY;

	@Column
	public Double UNIT_RATE;

	@Column
	public Long BOOKING_NO;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Long UOM_NO;

	@Column
	public Double GMT_QTY;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long GSM;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Double WEIGHT_PER_UNIT;
	
	@Column
	public Long SIZE_LENGTH ;
	
	@Column
	public Double WEIGHT_REQ_QTY;
	
	@Column
	public Long SIZE_WIDTH ;
	
	@Column
	public Double WASTAGE_PCT;
	
	
} 
