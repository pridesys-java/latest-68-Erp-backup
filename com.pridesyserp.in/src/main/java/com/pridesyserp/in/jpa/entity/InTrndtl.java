package com.pridesyserp.in.jpa.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_TRNDTL")
public class InTrndtl extends Model {

	@Id
	@Column(updatable = false)
	public Long TRND_NO;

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
	public Long DISCOUNT_PCT_ORIGIN;

	@Column
	public Long DISCOUNT_PER;

	@Column
	public Long OUR_REF_ID;

	@Column
	public Long GMT_GRADE_NO;

	@Column
	public Long ITEM_RETURNDTL_NO;

	@Column
	public Long TR_OUR_REF_ID;

	@Column
	public Long TRNADJ_NO;

	@Column
	public Long TRNDTLADJ_NO;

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
	public Double PHY_STOCK_QTY;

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
	public Long DISCOUNT_PCT;

	@Column
	public Long DISCOUNT_POLICY;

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
	public Double TEMP_UNIT_RATE;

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
	public Long USEDPLACE_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long SUBPROCESS_NO;

	@Column
	public Double PER_UNIT_LCM;

	@Column
	public String LEDGER_NO;

	@Column
	public String PAGE_NO;

	@Column
	public String QC_STATUS;

	@Column
	public String QC_REMARKS;

	@JsonIgnore
	@Column(insertable = false)
	public String SS_UPLOADED_ON;

	@JsonIgnore
	@Column(insertable = false)
	public Long SS_IS_DELETED;

	@JsonIgnore
	@Column(insertable = false)
	public Long SS_IS_UPLOADED;

	@Transient
	public List<InLocation> DTL_LIST_LOCATION;

	@Transient
	public List<InItemsrl> DTL_LIST_ITEM_SRL;

	@Transient
	public String USER_GROUP_NAME;

	@Transient
	public String ITEM_NAME;

	@Transient
	public Double BASE_RELATION;

	@Transient
	public Long SRL_FLAG;

	@Transient
	public Double SOURCE_REQUIRED;

	@Transient
	public String EXPIREABLE;

	@Transient
	public Double INITIAL_PRICE;

	@Transient
	public Date TRN_DATE;

	@Transient
	public Double DISCOUNT_TOTAL;

	@Transient
	public Double GRAND_TOTAL;

	@Transient
	public Double SALES_TOTAL;

	@Transient
	public Long DISCOUNT_ITEM;

	@Transient
	public Long DISCOUNT_INVOICE;

	@Transient
	public Long ROUND_DIFF;

	@Transient
	public Long P_NO;

	@Transient
	public Long CURR_BU;

	@Transient
	public Double QTY;

	@Transient
	public String BATCH_ISSUE_TYPE;

	@Transient
	public String OUT_MESSEGE;

	@Transient
	public Long ORIG_SQL_STATE;

	@Transient
	public Long FLAG;

	@Transient
	public String MESSEGE;

	@Transient
	public Long OBI_DELETE_FLAG;

	@Transient
	public Long PP_FLAG;

	@Transient
	public Long COST_NO;

	@Transient
	public String BATCH;

	@Transient
	public Long START_NO;

	@Transient
	public Long END_NO;

	@Transient
	public Long ITEMSRL_NO;

	@Transient
	public Long SL_NO;

	@Transient
	public Long ISU_ITEMSRL_NO;

	@Transient
	public String DML_TYPE;

	@Transient
	public Long REF_TRN_NO;

	@Transient
	public String ITEM_ID;

	@Transient
	public Double PENDING_QTY;

	@Transient
	public String ITEM_DESC;
	@Transient
	public String BRAND;
	@Transient
	public String MODEL_INFO;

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
	public Double I_QTY;
	@Transient
	public Double PER_PACK_UNIT;

	@Transient
	public String SOURCE_TYPE;

	@Transient
	public Double STOCK_QTY;

	@Transient
	public String COLOR;

	@Transient
	public Double STOCK_LIMIT;

	@Transient
	public String STOCK_LIMIT_COLOR;

	@Transient
	public Long POST_TRN_NO;

	@Transient
	public Long TRN_BU;

	@Transient
	public Long TRNDTL_NO;

	@Transient
	public Long PACK_COUNT;

	@Transient
	public Long V_SRL_NO;

	@Transient
	public Long TRNTYPE_NO;
	@Transient
	public Long REQ_NO;

	@Transient
	public Long TEMP_REF_NO;
	@Transient
	public Long PROGRAM_NO;
	@Transient
	public Long NEW_TRN_NO;

	@Transient
	public String UOM_SHORT;

	@Transient
	public Double REQ_APPROVED_QTY;

	@Transient
	public Double REQ_LIMIT;

	@Transient
	public Double PER_UNIT_LCM_FORMULA;

	@Transient
	public Double ACT_UNIT_PRICE_FORMULA;

	@Transient
	public Double TOTAL_TAKA;

	@Transient
	public Double TOTAL;

	@Transient
	public Double REF_ISU_QTY;

	@Transient
	public Double VALUE;
	@Transient
	public Double TOTAL_IN_TK;

	@Transient
	public String REGISTRATION_NO;
	@Transient
	public Double ORDER_QTY;
	@Transient
	public Double WO_QTY_PENDING;
	@Transient
	public String BATCH_NO;

	@Transient
	public Long OUT_ITEM_NO;

	@Transient
	public Long SERIAL_NO;

	@Transient
	public String SERIAL_TO;

	@Transient
	public Double BATCH_QTY;

	@Transient
	public Long CTRL_ISU_QTY;

	@Transient
	public Long MRR_QTY;

	@Transient
	public Double SOURCE_STOCK_QTY;

	@Transient
	public Long GROUP_STOCK_QTY;

	@Transient
	public Long FA;

	@Transient
	public String PB_ADD_SRL;

	@Transient
	public String DUM_QTY;

	@Transient
	public Long PER_PACK_COUNT_QNTY;

	@Transient
	public Long PRM_FROM_COMPANY_NO;

	@Transient
	public Long REF_COMPANY_NO;

	@Transient
	public String IR_FLAG;

	@Transient
	public String PARENT_ITEM;

	@Transient
	public Long MRR_LIMIT;
	
	@Transient
	public Double AMOUNT;

	@Transient
	public List<InTrndtl> IN_TRNDTL_RCV;
	
	@Transient
	public List<InTrndtl> IN_TRNDTL_ISU;

}
