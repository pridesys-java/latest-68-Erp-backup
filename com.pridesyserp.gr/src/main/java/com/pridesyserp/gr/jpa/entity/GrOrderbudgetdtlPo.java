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
@Table(name ="GR_ORDERBUDGETDTL_PO") 
public class GrOrderbudgetdtlPo extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETDTL_PO_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long GMT_QTY;

	@Column
	public Long RATE;

	@Column
	public Long LOT;

	@Column
	public String PO;

	@Column
	public String PO_DESC;

	@Column
	public String COLOR;

	@Column
	public Long QTY;

	@Column
	public Date DEL_DATE;

	@Column
	public Long ORDERBUDGETVAL_NO;

	@Column
	public Long ORDERCOLOR_NO;

	
    //#IMPORT_SECTION#

} 
