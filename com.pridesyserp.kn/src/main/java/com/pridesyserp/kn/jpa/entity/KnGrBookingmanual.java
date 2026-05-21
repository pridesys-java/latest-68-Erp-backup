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
@Table(name ="GR_BOOKINGMANUAL") 
public class KnGrBookingmanual extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BOOKINGMANUAL_NO;

	@Column
	public Long BOOKING_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long LOT;

	@Column
	public Long GMT_QTY;

	@Column
	public Long ITEM_NO;

	@Column
	public Double WIDTH;

	@Column
	public String ITEM_COLOR;

	@Column
	public String ITEM_SIZE;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double BOOK_QTY;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Double MARKET_RATE;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Long UOM_NO;

	@Column
	public Double BOOK_AMOUNT;

	@Column
	public String ITEM_DESC;

	@Column
	public String NOTE;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Long USEDPLACE_NO;

	//#IMPORT_SECTION#
} 
