package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_SUPINQUIRYFAB") 
public class GrSupinquiryfab extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SUPINQUIRYFAB_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String FAB_DESC;

	@Column
	public Long WIDTH;

	@Column
	public String ITEM_COLOR;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double SUPINQUIRY_QTY;

	@Column
	public Double UNIT_RATE;

	@Column
	public Long SUPINQUIRY_NO;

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
	public Long SUPINQUIRYITEM_NO;

	
    
    //#IMPORT_SECTION#


} 
