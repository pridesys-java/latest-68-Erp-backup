package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_INVOICEDTL")
public class SlInvoicedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long SI_DTL_NO;

	@Column
	public Long SI_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Long TRND_NO;

	@Column
	public Long COST_NO;

	@Column
	public String REMARKS;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public String COLOR_NAME;

	@Column
	public String ITEM_QUALITY;

	@Column
	public String ITEM_REF_CODE;

	@Column
	public String ORDER_REF;

	@Column
	public Long DISCOUNT_QTY;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long PACK_QTY;

	@Column
	public Long CONTRACTDTL_NO;

	@Column
	public Long PROCESSTYPE_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Long MOISTURE_PCT;

	@Column
	public Long TARE_QTY;

	@Column
	public String GMT_STYLE;

	@Column
	public Long CONTRACT_FINISHITEM_NO;

	@Column
	public Long PER_UNIT_COST;

	@Column
	public Long VAT_NOTE_NO;

	@Column
	public Long SD;

	@Column
	public Double QNTY;

	@Column
	public Double RATE;

	@Column
	public Double DISCOUNT;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public Double RATE_WITH_DISC;

	@Column
	public Double DISCOUNT_AMT;

	@Column
	public Double COM_PCT;

	@Column
	public Double COM_AMT;

	@Column
	public Double VAT_PCT;

	@Column
	public Double VAT_AMT;

	@Column
	public Double OTHER_PCT;

	@Column
	public Double OTHER_AMT;

	@Column
	public Double AIT_PCT;

	@Column
	public Double AIT_AMT;

	@Column
	public Double COM_RATE;

	@Column
	public Double AIT_RATE;

	@Column
	public Double OTHER_RATE;

	@Column
	public Double VAT_RATE;

	@Column
	public Double PER_PACK_UOC_QNTY;

	@Column
	public Double PACK_RATE;

	@Column
	public Long ALTERNET_UOM;

	@Column
	public Double ALTERNET_QTY;

	@Column
	public Double SD_PCT;
	@Column
	public Double SD_AMT;

	@Transient
	public String ITEM_NAME;

	@Transient
	public String COST_NAME;

	@Transient
	public String UOM_NAME;

	@Transient
	public Double BASE_RELATION;

	@Transient
	public String UOM;

	@Transient
	public String DESCR;

	@Transient
	public String DELET_MSG;

}
