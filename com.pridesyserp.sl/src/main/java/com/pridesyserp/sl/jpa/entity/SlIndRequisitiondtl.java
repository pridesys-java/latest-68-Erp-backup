package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_REQUISITIONDTL")
public class SlIndRequisitiondtl extends Model {

	@Id
	@Column(updatable = false)
	public Long INDREQDTL_NO;

	@Column
	public Long INDREQ_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public String DESCR;

	@Column
	public Long QTY;

	@Column
	public Double RATE;

	@Column
	public Long UOM_NO;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long OG_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String HS_CODE;

	@Column
	public Long ORDER_NO;

}
