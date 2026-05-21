package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_SUPINQUIRYORDER") 
public class GrSupinquiryorder extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SUPINQUIRYORDER_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long ORDERCOUNTRYDTL_NO;

	@Column
	public Long SUPINQUIRYITEM_NO;

	@Column
	public String NOTE;

	@Column
	public Long ORDER_QTY;

	
    
    //#IMPORT_SECTION#


} 
