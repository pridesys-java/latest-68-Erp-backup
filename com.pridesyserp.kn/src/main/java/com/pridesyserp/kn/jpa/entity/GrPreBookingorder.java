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
@Table(name ="GR_PRE_BOOKINGORDER") 
public class GrPreBookingorder extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PRE_BOOKINGORDER_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long STATUS;

	@Column
	public String NOTE;

	@Column
	public Long BOOKINGORDER_QTY;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Long ORDERCOUNTRYDTL_NO;

	
    
    //#IMPORT_SECTION#


} 
