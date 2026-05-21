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
@Table(name ="GR_BOOKINGFABYARN") 
public class GrBookingfabyarn extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BOOKINGFABYARN_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long ORDERFABYARN_NO;

	@Column
	public Long ITEM_NO;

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

	
    
    //#IMPORT_SECTION#


} 
