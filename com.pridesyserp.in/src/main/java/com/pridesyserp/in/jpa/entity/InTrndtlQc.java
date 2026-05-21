package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_TRNDTL_QC")
public class InTrndtlQc extends Model {

	@Id
	@Column(updatable = false)
	public Long TRND_NO;

	@Column
	public Long TRN_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long RCV_QTY;

	@Column
	public Long ISU_QTY;

	@Column
	public Long UNIT_PRICE;

	@Column
	public Date EXP_DATE;

	@Column
	public Long UOM_NO;

	@Column
	public Long QC_FLAG;

	@Column
	public Long PHY_STOCK_QTY;

	@Column
	public String ITEM_QUALITY;

	@Column
	public String DESCR;

	@Column
	public Long SALE_PRICE;

	@Column
	public Long TRN_POST;

	@Column
	public Long BILL_DTL_NO;

	@Column
	public Long BILLRETDTL_NO;

	@Column
	public Long ACT_UNIT_PRICE;

	@Column
	public Long OTHER_UNIT_PRICE;

	@Column
	public Long PHYREASON_NO;

	@Column
	public Long PER_PACK_UOC_QNTY;

	@Column
	public Long ASSET_ACC_NO;

	@Column
	public Long OFFSET_ACC_NO;

	@Column
	public Long PHY_ADJUSTED_RATE;

	@Column
	public Long ADJ_INC_RATE;

	@Column
	public Long ADJ_DEC_RATE;

	@Column
	public Long DISCOUNT;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long DISCOUNT_AMOUNT;

	@Column
	public String DISCOUNT_ON;

	@Column
	public Long DISCOUNT_PCT;

	@Column
	public Long DISCOUNT_POLICY;

	@Column
	public Long QA_QTY;

	@Column
	public Long REJECT_QTY;

	@Column
	public String ITEM_DESCRIPTION;

	@Column
	public String ITEM_COLOR;

	@Column
	public String ITEM_SIZE;

	@Column
	public Long BOOK_QTY;

	@Column
	public Long BOOK_UOM_NO;

	@Column
	public Long BOOK_UNIT_PRICE;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long LOT;

	@Column
	public Long BOOKING_NO;

	@Column
	public Long BOOKINGACC_NO;

	@Column
	public Long BOOKINGFAB_NO;

	@Column
	public Long BOOKINGMANUAL_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long WIDTH;

	@Column
	public Long REQDTL_NO;

	@Column
	public Long SO_DTL_NO;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public String QC_NOTES;

	@Column
	public Long REF_OUR_REF_NO;

	@Column
	public Long ACTUAL_DC_QTY;

	@Column
	public Long PACK_QTY_MANUAL;

	@Column
	public Long PACK_UNIT_MANUAL;

	@Column
	public String ITEM_ID_DISPLAY;

	@Column
	public Long WODTL_NO;

	@Column
	public Long TEMP_UNIT_RATE;

	@Column
	public String ISSUE_AS;

	@Column
	public Long ITEMRETURNDTL_NO;

	@Column
	public Long VAT_PCT;

	@Column
	public Long TAX_PCT;

	@Column
	public Long LO_DTL_NO;

	@Column
	public Long REF_TRND_NO;

	@Column
	public Long REJECT_CAUSE_NO;

	@Column
	public Long GMTGRADE_NO;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Long PACK_QTY;

	@Column
	public Long SOURCE_NO;

	@Column
	public Long CONDTL_NO;

	@Column
	public Long CONEDTL_NO;

	@Column
	public String BL_NO;

	@Column
	public String BRAND_MFG;

	@Column
	public Long TRACK_NO;

	@Column
	public String PR_TYPE;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long SUBPROCESS_NO;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public Long KNITJOB_NO;

	@Column
	public Long GREYFABSEND_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long REF_ORDERDTL_NO;

	@Column
	public Long ORDERFABYARN_NO;

	@Column
	public Long BOOKINGFABYARN_NO;

	@Column
	public Long VAT_INCLUDED_FLAG;

	@Column
	public Long TAX_INCLUDED_FLAG;

	@Column
	public String TAX_PAYEE_FLAG;

	@Column
	public String VAT_PAYEE_FLAG;

	@Column
	public Long WO_ACT_UNIT_PRICE;

	@Column
	public Long DEMAND_NO;

	@Column
	public Long DEMANDACC_NO;

	@Column
	public Long DEMANDFAB_NO;

	@Column
	public Long PER_UNIT_LCM;

	@Column
	public Long GREYBATCH_NO;

	@Column
	public Long LEFTOVERGMT_SENTDTL_NO;

	@Column
	public Long LEFTOVERGMT_SENTSIZE_NO;

	@Column
	public Long ASSET_NO;

	@Column
	public String PENTON_NO;

	@Column
	public Long ALLOCATION_NO;

	@Column
	public String COL1;

	@Column
	public String COL2;

	@Column
	public String COL3;

	@Column
	public String COL4;

	@Column
	public String COL5;

	@Column
	public String COL6;

	@Column
	public String COL7;

	@Column
	public String COL8;

	@Column
	public String COL9;

	@Column
	public String COL10;

	@Column
	public String MODEL_INFO;

	@Column
	public Long BRAND_NO;

	@Column
	public Long ORIGIN_NO;

	@Column
	public Long PACKINGDTL_NO;

	@Column
	public Long PACKINGSENDDTL_NO;

	@Column
	public Long COMM_PO_NO;

	@Column
	public Long REF_COMM_PO_NO;

	@Column
	public Long DEMANDYARNALLOT_NO;

	@Column
	public Long DYEINGJOBDTL_NO;

	@Transient
	public List<InItemsrlQc> IN_ITEMSRL_QC;

}
