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
@Table(name ="GR_BOOKINGITEM") 
public class GrBookingitem extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BOOKINGITEM_NO;

	@Column
	public Long BOOKING_NO;

	@Column
	public String BOOK_ID;

	@Column
	public Double BOOK_AMOUNT;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long LOTS_ID;

	@Column
	public String GRP_TYPE;

	@Column
	public Long WASTAGE_PCT;

	@Column
	public Double UNIT_CONSUM;

	@Column
	public Long ORDERFABYARN_NO;

	@Column
	public Long DYED_YARN_FLAG;
        
	@Column
	public Long FABRIC_DESIGN_APP_FLAG;        

	//#IMPORT_SECTION#
} 
