package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_INDENTDTL")
public class SlIndIndentdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long INDDTL_NO;

	@Column
	public Long IND_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Double UNIT_PRICE;

	@Column
	public Double ORDER_QTY;

	@Column
	public Long SUPPOFFER_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Double PER_PACK_UOC_QNTY;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public String HS_CODE;

	@Column
	public Long SL;

	@Column
	public Double CONTACT_UNIT_AMT;

	@Column
	public Double COM_UNIT_AMT;

	@Column
	public Double SP_AMOUNT;

}
