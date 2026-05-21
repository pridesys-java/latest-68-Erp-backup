package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_BILLDTL")
public class InBilldtl extends Model {

	@Id
	@Column(updatable = false)
	public Long BILL_DTL_NO;

	@Column
	public Long BILL_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double QTY;

	@Column
	public String DESCR;

	@Column
	public Long UOM_NO;

	@Column
	public Double UNIT_PRICE;

	@Column
	public Long TRND_NO;

	@Column
	public Double BILL_UNIT_PRICE;

	@Column
	public Double BILL_QTY;

	@Column
	public Double PER_PACK_UOC_QNTY;

	@Column
	public Long ALTER_ITEM_NO;

	@Column
	public Long PURCONTDTL_NO;

	@Column
	public Long VAT_PCT;

	@Column
	public Long TAX_PCT;

	@Column
	public Long SUPPOFFERDTL_NO;

	@Column
	public Long SOURCE_NO;

	@Column
	public Long KILOMETER;

	@Column
	public String TYRE_NO;

	@Column
	public String BRAND;

	@Column
	public Long SUBRCV_DTL_NO;

	@Column
	public String TAX_PAYEE_FLAG;

	@Column
	public String VAT_PAYEE_FLAG;

	@Column
	public Double ITEM_DISCOUNT;

	@Column
	public Long VAT_INCLUDED_FLAG;

	@Column
	public Long TAX_INCLUDED_FLAG;

	@Column
	public Double WO_ACT_UNIT_PRICE;

	@Column
	public Double PER_UNIT_LCM;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public String ITEM_COLOR;

	@Column
	public String MODEL_INFO;

	@Column
	public Long BRAND_NO;

	@Column
	public Long ORIGIN_NO;

	@Column
	public Long WODTL_NO;

	@Column
	public Long REF_BILLDTL_NO;

	@Column
	public Double LCM_COST_VALUE;

	@Transient
	public String SUPPOFFER_ID;

	@Transient
	public Double MRR_QTY;
	
	@Transient
	public String ITEM_NAME;

	@Transient
	public String ITEM_NM;

//    @Transient
//    public String MODEL_INFO;

	@Transient
	public String ORIGIN;

	@Transient
	public String MANUFACTURER_NAME;

	@Transient
	public String UOM;

	@Transient
	public String UOC;
	
	@Transient
	public String PACKING_SHORT;

	@Transient
	public Long BASE_RELATION;

	@Transient
	public String POST_FLAG;

	@Transient
	public Long PURCONTRACT_NO;

	@Transient
	public Double PENDING_QTY;

	@Transient
	public Double TOTAL_VAL;

	@Transient
	public Double GRAND_VAL;

	@Transient
	public Long COMPANY_NO;
	
	@Transient
	public String CALC1;

	@Transient
	public String CALC2;
	
	@Transient
	public String MRR_COLOR;

	@Transient
	public Long BUDGET_NO;
	
	@Transient
	public Double NET_TOTAL;

	@Transient
	public Double AMOUNT;

	@Transient
	public Long SUPPOFFER_NO;

}
