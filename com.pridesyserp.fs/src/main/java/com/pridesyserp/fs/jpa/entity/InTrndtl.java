package com.pridesyserp.fs.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "IN_TRNDTL")
public class InTrndtl extends Model {

	@Id
	@Column(updatable = false)
	public Long TRND_NO;

	@Column
	public String LEDGER_NO;

	@Column
	public String PAGE_NO;

	@Column
	public String QC_STATUS;

	@Column
	public String QC_REMARKS;

	@Column
	public Long TRNADJ_NO;

	@Column
	public Long TRNDTLADJ_NO;

	@Column
	public Long KNITTINGPLAN_NO;

	@Column
	public Long SALARYDTL_NO;

	@Column
	public Long TRN_MULCLN_NO;

	@Column
	public Long SUB_CONTRACTDTL_NO;

	@Column
	public Long TRN_MULCLNDTL_NO;

	@Column
	public Long BARCODEPRINT_FLAG;

	@Column
	public Long TRN_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double RCV_QTY;

	@Column
	public Double ISU_QTY;

	@Column
	public Double UNIT_PRICE;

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
	public Double SALE_PRICE;

	@Column
	public Long TRN_POST;

	@Column
	public Long BILL_DTL_NO;

	@Column
	public Long BILLRETDTL_NO;

	@Column
	public Double ACT_UNIT_PRICE;

	@Column
	public Double OTHER_UNIT_PRICE;

	@Column
	public Long PHYREASON_NO;

	@Column
	public Double PER_PACK_UOC_QNTY;

	@Column
	public Long ASSET_ACC_NO;

	@Column
	public Long OFFSET_ACC_NO;

	@Column
	public Double PHY_ADJUSTED_RATE;

	@Column
	public Double ADJ_INC_RATE;

	@Column
	public Double ADJ_DEC_RATE;

	@Column
	public Double DISCOUNT;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Double DISCOUNT_AMOUNT;

	@Column
	public String DISCOUNT_ON;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public Double DISCOUNT_POLICY;

	@Column
	public Double QA_QTY;

	@Column
	public Double REJECT_QTY;

	@Column
	public String ITEM_DESCRIPTION;

	@Column
	public String ITEM_COLOR;

	@Column
	public String ITEM_SIZE;

	@Column
	public Double BOOK_QTY;

	@Column
	public Long BOOK_UOM_NO;

	@Column
	public Double BOOK_UNIT_PRICE;

	@Column
	public Double UNIT_CONVERSION;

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
	public Double WIDTH;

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
	public Double ACTUAL_DC_QTY;

	@Column
	public Double PACK_QTY_MANUAL;

	@Column
	public Double PACK_UNIT_MANUAL;

	@Column
	public String ITEM_ID_DISPLAY;

	@Column
	public Long WODTL_NO;

	@Column
	public Double TEMP_UNIT_RATE;

	@Column
	public String ISSUE_AS;

	@Column
	public Long ITEMRETURNDTL_NO;

	@Column
	public Double VAT_PCT;

	@Column
	public Double TAX_PCT;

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
	public Double PACK_QTY;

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
	public Double WO_ACT_UNIT_PRICE;

	@Column
	public Long DEMAND_NO;

	@Column
	public Long DEMANDACC_NO;

	@Column
	public Long DEMANDFAB_NO;

	@Column
	public Double PER_UNIT_LCM;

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

	@Column
	public Long ORDERPI_NO;

	@Column
	public Long QCMRR_RCVDTL_NO;

	@Column
	public Long REF_ORDERPI_NO;

	@Column
	public Long GENERALPRODDTL_NO;

	@Column
	public Long DYEINGORDERDTL_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Long EXFACTDTL_NO;

	@Column
	public Long KN_CONTRACT_NO;

	@Column
	public Long ROLL_COUNT;

	@Column
	public Long PCS_QTY;

	@Column
	public Long FORMATION_TYPE;

	@Column
	public String LABDIP_NO;

	@Column
	public Long KN_BOOKING_NO;

	@Column
	public Long PID_24;

	@Column
	public Long PID_28;

	@Column
	public Long PID_29;

	@Column
	public Long PID_49;

	@Column
	public Long PID_04;

	@Column
	public Long PID_05;

	@Column
	public Double DISCOUNT_PCT_ORIGIN;

	@Column
	public Double DISCOUNT_PER;

	@Column
	public Long OUR_REF_ID;

	@Column
	public Long GMT_GRADE_NO;

	@Column
	public Long ITEM_RETURNDTL_NO;

	@Column
	public Long TR_OUR_REF_ID;

	@Transient
	public String ITEM_NAME;

	@Transient
	public String BRAND;

	@Transient
	public String ORIGIN;

	@Transient
	public String MANUFACTURER_NAME;

	@Transient
	public String SUPPLIER_NAME;

	@Transient
	public String PER_PACK_UNIT;

	@Transient
	public String SRL_FLAG;

	@Transient
	public String BATCH_ISSUE_TYPE;

	@Transient
	public String STOCK_QTY;

	@Transient
	public Double PACK_COUNT;

	@Transient
	public Double SALES_TOTAL;

	@Transient
	public String INTACT_DIS_ITEM_WISE;

	@Transient
	public Double TOTAL_DISCOUNT;

	@Transient
	public Double GRAND_TOTAL;

	@Transient
	public String DISCOUNT_POLICY_WISE;

	@Transient
	public String SALES_TOTAL_BASE;

	@Transient
	public Double DISCOUNT_BASE;

	@Transient
	public Double GRAND_TOTAL_BASE;

	@Transient
	public Long ORIG_SQL_STATE;

}
