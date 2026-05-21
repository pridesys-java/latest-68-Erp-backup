package com.pridesyserp.fs.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_TRN")
public class InTrn extends Model {

	@Id
	@Column(updatable = false)
	public Long TRN_NO;

	@Column
	public Long GROSS_DISCOUNT;

	@Column
	public Long ADVANCE_FLAG;

	@Column
	public Date INSPECTION_DATE;

	@Column
	public Long GATE_PASS_FLAG;

	@Column
	public Date SUPPLY_DATE;

	@Column
	public String PURCHASE_ORDER_NO;

	@Column
	public String PURCHASE_AMENDMENT_NO;

	@Column
	public Date PURCHASE_ORDER_DATE;

	@Column
	public Date PURCHASE_AMENDMENT_DATE;

	@Column
	public String QC_LATER_TO;

	@Column
	public String QC_ID;

	@Column
	public Long TRNADJ_NO;

	@Column
	public Long SALARY_NO;

	@Column
	public Date SALARY_DATE;

	@Column
	public Date SALARY_POST_FLAG;

	@Column
	public Long TRN_MULCLN_NO;

	@Column
	public Long SUB_CONTRACT_NO;

	@Column
	public Long REF_RCV_TRN_NO;

	@Column
	public Long CUSTOMER_TYPE;

	@Column
	public String TRN_ID;

	@Column
	public Date TRN_DATE;

	@Column
	public Long TRNTYPE_NO;

	@Column
	public Long WO_NO;

	@Column
	public String SUPP_RCPT_NO;

	@Column
	public Long CURR_BU;

	@Column
	public Long TRN_BU;

	@Column
	public Long REQ_NO;

	@Column
	public Long REF_TRN_NO;

	@Column
	public String DESCR;

	@Column
	public Long ISSUED_FLAG;

	@Column
	public Long RCV_FLAG;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String CHALAN_NOTE;

	@Column
	public String QUALITY_NOTE;

	@Column
	public Long COST_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long SO_NO;

	@Column
	public Long REF_INTER_PAYMENT_NO;

	@Column
	public String VOID_FLAG;

	@Column
	public Long GEN_DOC_NO;

	@Column
	public Date POST_DATE;

	@Column
	public Long POST_FLAG;

	@Column
	public Long POST_BY;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Long SALESCONTRACT_NO;

	@Column
	public Long BOM_NO;

	@Column
	public Long SHIFTDTL_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long V_NO;

	@Column
	public Date GL_POST_DATE;

	@Column
	public Long BILL_NO;

	@Column
	public Long SI_NO;

	@Column
	public Long PRD_TGT_FG_QTY;

	@Column
	public Long PRD_END_TIME;

	@Column
	public Long PRD_START_TIME;

	@Column
	public Double PRD_TFG_REJ_QTY;

	@Column
	public Long POS_FLAG;

	@Column
	public Double DISCOUNT_TOTAL;

	@Column
	public Double SALES_TOTAL;

	@Column
	public Double GRAND_TOTAL;

	@Column
	public String SALES_TYPE;

	@Column
	public String DISCOUNT_TYPE;

	@Column
	public Long REF_COMPANY_NO;

	@Column
	public Long REF_COMPANY_TRN_NO;

	@Column
	public Long TRN_BY;

	@Column
	public Long MC_TRN_NO;

	@Column
	public String ITEM_TYPE;

	@Column
	public Long REF_INVOICE_NO;

	@Column
	public Double DISCOUNT_ITEM;

	@Column
	public Double DISCOUNT_INVOICE;

	@Column
	public Double ROUND_DIFF;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long PRINT_COMPANY_NO;

	@Column
	public Date CHALLAN_DATE;

	@Column
	public Long INTERNAL_SLNO;

	@Column
	public Long SECURITY_SLNO;

	@Column
	public String RCV_ASSIGN_TO;

	@Column
	public Long BOOKING_NO;

	@Column
	public Long ITEM_TYPE_TMP;

	@Column
	public String NOTE;

	@Column
	public String BILL_ID;

	@Column
	public Long CHALAN_SUPPLIER_NO;

	@Column
	public String ITEM_LIST_TYPE;

	@Column
	public String VEHICLE_NO;

	@Column
	public String DRIVER_NAME;

	@Column
	public String DRIVER_TEL;

	@Column
	public String STORE_USER_TEL;

	@Column
	public String PLACE_OF_LOADING;

	@Column
	public String PLACE_OF_DESTINATION;

	@Column
	public String DESTINATION_CONTRACT;

	@Column
	public String POS_TYPE;

	@Column
	public Long QA_BY;

	@Column
	public Date DEPARTURE_TIME;

	@Column
	public String TRANSPORT_AGENCY;

	@Column
	public String VEHICLE_LICENSE_NO;

	@Column
	public Long GATE_ENTRY_NO;

	@Column
	public Long ITEMRETURN_NO;

	@Column
	public Long LO_NO;

	@Column
	public Long LREQ_NO;

	@Column
	public String CUST_WO_NO;

	@Column
	public String REF_NO;

	@Column
	public Long OFFER_NO;

	@Column
	public Long WASHJOB_NO;

	@Column
	public String PR_TYPE;

	@Column
	public Long WASHPROCESS_NO;

	@Column
	public Double REQ_FOR_QTY;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long CONE_NO;

	@Column
	public String PROD_BATCH_NO;

	@Column
	public Double VAT_AMOUNT;

	@Column
	public Double VAT_PCT;

	@Column
	public Long SPECIAL_FLAG;

	@Column
	public Long SUBCON_NO;

	@Column
	public Long RCV_CONFIRM;

	@Column
	public Long AC_VOUCHER_NO;

	@Column
	public Date GL_POSTDATE;

	@Column
	public Long ACC_NO;

	@Column
	public Long PROGRAM_NO;

	@Column
	public String BEARER;

	@Column
	public Long EMP_NO;

	@Column
	public Long LIMIT_CHK;

	@Column
	public Long TRANSPORT_AGENCY_NO;

	@Column
	public Long CREDIT_DURATION;

	@Column
	public String SR_ID;

	@Column
	public Date SR_DATE;

	@Column
	public Long LINE_NO;

	@Column
	public Double FLOOR_NO;

	@Column
	public Long ITEM_GRPCONV_NO;

	@Column
	public Long QC_BY;

	@Column
	public Date QC_DATE;

	@Column
	public Long QC_ACKNOWLEDGE_BY;

	@Column
	public Long DEMAND_NO;

	@Column
	public Long GENGATEPASSIN_NO;

	@Column
	public Long GREYFABSEND_NO;

	@Column
	public Long LEFTOVERGMT_SENT_NO;

	@Column
	public Long DYEBATCH_NO;

	@Column
	public Long DYEPROCESS_NO;

	@Column
	public Long FINISHFABSEND_NO;

	@Column
	public Double TOTAL_CHARGE;

	@Column
	public Double ADJUSTMENT_DISCOUNT;

	@Column
	public Double COLLECTION_AMT;

	@Column
	public Double RCV_AMT;

	@Column
	public Long ALLOCATION_NO;

	@Column
	public Long PACKINGSEND_NO;

	@Column
	public Long FABYARNDEMAND_NO;

	@Column
	public Long DYEINGJOB_NO;

	@Column
	public Long DYINGJOBDTL_NO;

	@Column
	public Long FG_TRANSFER_NO;

	@Column
	public Long QCMRR_RCV_NO;

	@Column
	public Long WASTAGETRANSFER_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public Long PRODBATCH_NO;

	@Column
	public Double TARGET_QTY;

	@Column
	public Long ORDER_NO;

	@Column
	public Long ORDERSIZE_NO;

	@Column
	public Long SWEATER_PROCESS_NO;

	@Column
	public Long FINISHING_NO;

	@Column
	public Long DYEINGORDER_NO;

	@Column
	public Long CARTON_NO;

	@Column
	public Long CARTONDTL_NO;

	@Column
	public Long EXFACT_NO;

	@Column
	public Long KN_BOOKING_NO;

	@Column
	public Long KN_CONTRACT_NO;

	@Column
	public Long PRODORDER_NO;

	@Column
	public String RECIPE_NAME;

	@Column
	public String RECEIVER_MOBILE;

	@Column
	public Long REQ_BY;

	@Column
	public String SECURITY_LOCK_NO;

	@Column
	public String RECEIVER_NAME;

	@Column
	public Long PRODORD_NO;

	@Column
	public Long SOURCE_NO;

	@Column
	public String COMPLAIN_ID;

	@Column
	public String RECEIVE_BY_NAME;

	@Column
	public Long PRODSUBCONTRACT_NO;

	@Column
	public Long SECURITY_OUT_BY;

	@Column
	public Date SECURITY_OUT_DATE;

	@Column
	public String SECURITY_OUT_ID;

	@Column
	public Long SECURITY_GATE_NO;

	@Column
	public Long SECURITY_OUT_FLAG;

	@Column
	public Long MKT_OFFICER_NO;

	@Column
	public Long BILL_RCV_FLAG;

	@Column
	public Date BILL_RCV_TIME;

	@Column
	public Long BILL_SEND_BY;

	@Column
	public Long ITEM_RETURN_NO;

	@Column
	public Long PID_24;

	@Column
	public Long SALES_EMP_NO;

	@Column
	public Long SCHEDULE_FLAG;

	@Column
	public Long SPECIAL_CONVERSION_FLAG;

	@Column
	public Long VAT_EXAMPTED_FLAG;

	@Column
	public Long WASH_JOB_NO;

	@Column
	public Long WASH_PROCESS_NO;

	@Column
	public String ENTRY_SOURCE;

	@Column
	public Double DISCOUNT;

	@Transient
	public String BU_NAME;

	@Transient
	public String COST_NAME;

	@Transient
	public String COST_PP_FLAG;

	@Transient
	public String CURRENCY;

	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public Long CUSTTYPE_NO;

	@Transient
	public String CUSTOMER_CREDIT_FLAG;

	@Transient
	public String POST_BY_NAME_ID;

	@Transient
	public String OFFER_ID;

	@Transient
	public String MARKETING_OFFICER;

	@Transient
	public String SALE_BY;

	@Transient
	public String ADDR;

	@Transient
	public String COMPANY_NAME;

	@Transient
	public List<InTrndtl> IN_TRNDTL;

}