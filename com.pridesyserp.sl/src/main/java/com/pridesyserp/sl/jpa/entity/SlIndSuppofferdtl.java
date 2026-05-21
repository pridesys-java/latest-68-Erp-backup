package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_SUPPOFFERDTL")
public class SlIndSuppofferdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long INDOFFERDTL_NO;

	@Column
	public String INDOFFERDTL_ID;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public String DESCR;

	@Column
	public Long QTY;

	@Column
	public Double APPROX_RATE;

	@Column
	public Double OFFER_RATE;

	@Column
	public Double NEGOTIATED_RATE;

	@Column
	public Long UOM_NO;

	@Column
	public String REMARKS;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long INDOFFER_NO;

	@Column
	public Long INDENT_FLAG;

	@Column
	public Long OG_NO;

	@Column
	public String HS_CODE;

	@Column
	public Long SL;

	@Column
	public Long INDREQDTL_NO;

}
