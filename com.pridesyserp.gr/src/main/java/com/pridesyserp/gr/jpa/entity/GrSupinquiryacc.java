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
@Table(name ="GR_SUPINQUIRYACC") 
public class GrSupinquiryacc extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SUPINQUIRYACC_NO;

	@Column
	public Long SUPINQUIRYITEM_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_DESC;

	@Column
	public String ITEM_SIZE;

	@Column
	public String ITEM_COLOR;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double SUPINQUIRY_QTY;

	@Column
	public Double UNIT_RATE;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Double GMT_QTY;

	@Column
	public Long SUPINQUIRY_NO;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long UOM_NO;

	@Column
	public Long ORDERDTL_NO;

	
    
    //#IMPORT_SECTION#


} 
