package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_BILL")
public class InBill extends Model {

	@Id
	@Column(updatable = false)
	public Long BILL_NO;

	@TableId
	@Column(updatable = false)
	public String BILL_ID;

	@Column
	public Long STATUS_NO;

	@Column
	public Long APPROVE;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long TREASURY_CHALLAN_NO;

	@Column
	public Date IB_DATE;

	@Column
	public String REGISTER_PAGE_NO;

	@Column
	public Long CUSTOMS_DUTY_BDT;

	@Column
	public Long APPSET_NO;

	@Column
	public Long LCM_LC_VALUE;

	@Column
	public Long ADDITIONAL_CHARGE;

	@Column
	public Long DISCOUNT_IN_CURR_CUR;

	@Column
	public String LOAN_SETTLEMENT_REMARKS;

	@Column
	public Long SETTLE_FLAG;

	@Column
	public String MUSHOK_NO;

	@Column
	public Date MUSHOK_DATE;

	@Column
	public Long EFT_FLAG;

	@Column
	public Date EFT_FLAG_DATE;

	@Column
	public Long BILL_TYPE;

	@Column
	public Long MRR_QC_FLAG;

	@Column
	public String CARIER;

	@Column
	public Date CI_DATE;

	@Column
	public String CI_NO;

	@Column
	public Long CI_VALUE;

	@Column
	public Long IMPORT_NO;

	@Column
	public Date INVOICE_DATE;

	@Column
	public Long INVOICE_NO;

	@Column
	public Long INVOICE_VAL;

	@Column
	public String JOB_NO;

	@Column
	public String SHIPPING_BILL_NO;

	@Column
	public Long AUDIT_DISCOUNT_BASE;

	@Column
	public Date BILL_DATE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String DESCR;

	@Column
	public Double DISCOUNT;

	@Column
	public Double GRAND_TOTAL;

	@Column
	public Long WO_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long CUR_NO;

	@Column
	public Long V_NO;

	@Column
	public Date GL_POSTING_DATE;

	@Column
	public Long BUDGET_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String BILL_STATUS;

	@Column
	public Long PREPARED_BY;

	@Column
	public Double ADVANCE_AMOUNT;

	@Column
	public String SUPPLIER_BILL_NO;

	@Column
	public Date BANK_ACCEPTANCE_DATE;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Long SUPPOFFER_NO;

	@Column
	public Date BL_DATE;

	@Column
	public Date ETA_DATE;

	@Column
	public Date DOC_TO_CNF_DATE;

	@Column
	public Date ARRIVAL_TO_PORT_DATE;

	@Column
	public Date BANK_MATURITY_DT;

	@Column
	public String BANK_REF_NO;

	@Column
	public Long PREQ_NO;

	@Column
	public Long PAYMENT_ACC_NO;

	@Column
	public Long PAYMENT_CLEARING_ACC_NO;

	@Column
	public Long VAT_ACC_NO;

	@Column
	public Long DISCOUNT_ACC_NO;

	@Column
	public Long LBL_CLEARING_ACC_NO;

	@Column
	public Long ROUND_DIFF_ACC_NO;

	@Column
	public Long LBL_ACC_NO;

	@Column
	public Long BU_NO;

	@Column
	public String BL_NO;

	@Column
	public Date ETD_DATE;

	@Column
	public Date DUTY_PAID_DATE;

	@Column
	public String BILL_ON;

	@Column
	public String ITEM_LIST_TYPE;

	@Column
	public Double FREIGHT_CHARGE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long LO_NO;

	@Column
	public Long LREQ_NO;

	@Column
	public Long ADJUSTED_VAL;

	@Column
	public Long ACCEPTANCE_VALUE;

	@Column
	public Date PAYMENT_DATE;

	@Column
	public Double AUDITED_VALUE;

	@Column
	public Long CNF_NO;

	@Column
	public Long TRANSPORT_COM_NO;

	@Column
	public Date TRANSPORT_DATE;

	@Column
	public Long TOLARANCE_PER;

	@Column
	public String NARRATION;

	@Column
	public Date AUDITED_DATE;

	@Column
	public String TRACK_NO;

	@Column
	public String MAINTENANCE_TYPE;

	@Column
	public String AUDIT_STATUS;

	@Column
	public Long AUDIT_BY;

	@Column
	public Long TRANSPORT_USER_NO;

	@Column
	public Date MATURITY_DATE;

	@Column
	public String HAWB_NO;

	@Column
	public String GATE_ENTRY_NO;

	@Column
	public String CAR_NO;

	@Column
	public Date ACCEPTANCE_DATE;

	@Column
	public String CHALLAN_NO;

	@Column
	public Long CLEARING_ACC_NO;

	@Column
	public String BILL_ENTRY_NO;

	@Column
	public Date BILL_ENTRY_DATE;

	@Column
	public String TEST_REPORT_NO;

	@Column
	public Long SERVICE_TYPE;

	@Column
	public String REF_BILL_NO;

	@Column
	public Double FRACTION_GAIN_LOSS;
	
	@Column
	public String LC_TYPE;
	
	@Column
	public String PI_NO;

	@Transient
	public Long SOURCE_DEDUCTION;

	@Transient
	public List<InBilldtl> DTL_LIST;

	@Transient
	public List<InBillCharge> DTL_LIST_CHARGE;

	@Transient
	public List<InPaymentAdjBillDist> DTL_LIST_ADJ_BILL;

	@Transient
	public List<InPurcondocument> DTL_LIST_PURCON;

	@Transient
	public List<InLoanBill> DTL_LIST_LOAN;
	
	@Transient
	public List<AcMoneyAdjust> AC_MONEYADJUST;

	@Transient
	public Long APPROVE_CHECK;

	@Transient
	public Double GRAND_TTL_ADD_VALUE;

	@Transient
	public Long AUDIT_CHECK;

	@Transient
	public Long GL_POSTING;

	@Transient
	public Double GR_TOTAL;

	@Transient
	public Date POSTDATE;

	@Transient
	public String STATUS;

	@Transient
	public Long ORIG_SQL_STATE;

	@Transient
	public String COLL;

	@Transient
	public Double LC_VALUE;

	@Transient
	public String MRR_ID;

	@Transient
	public String WO_ID;

	@Transient
	public String V_ID;

	@Transient
	public String VAT_ACC_NAME;

	@Transient
	public String SUPPOFFER_ID;

	@Transient
	public String SUPPLIER_NAME;

	@Transient
	public String SUPPLIER_ID;

	@Transient
	public String SUPPLIER;
	@Transient
	public Long SL_CONTRACT_NO;

	@Transient
	public String SERVICE_TYPE_NAME;

	@Transient
	public String SALESDOC_AMENDMENT;

	@Transient
	public String SALESDOCUMENT_ID;

	@Transient
	public Long SALESCONTRACT_NO;

	@Transient
	public String ROUND_DIFF_ACC_NAME;

	@Transient
	public String REGISTRATION_NO;

	@Transient
	public String PURDOC_AMENDMENT;

	@Transient
	public String PURDOCUMENT_ID;

	@Transient
	public String PREPARED_BY_NAME_ID;

	@Transient
	public String PREPARED_BY_NAME;

	@Transient
	public String PAYMENT_CLEARING_ACC_NAME;

	@Transient
	public String PAYMENT_ACC_NAME;

	@Transient
	public String SC_ID;

	@Transient
	public Long LC_FILE_NO;

	@Transient
	public String LBL_CLEARING_ACC_NAME;

	@Transient
	public String LBL_ACC_NANE;

	@Transient
	public Double INVOICE_VALUE;

	@Transient
	public Double GRAND_TOTAL_CURRENCY;

	@Transient
	public String EMP_NAME;

	@Transient
	public String DIRECT_INVOICE;

	@Transient
	public String CUR_ID;

	@Transient
	public String CURRENCY;

	@Transient
	public String COST_NAME;

	@Transient
	public String CLEARING_ACC_NAME;

	@Transient
	public String BU_NAME;

	@Transient
	public String BUDGET_ID;

	@Transient
	public String PREQ_ID;

	@Transient
	public String PRDATE;

	@Transient
	public Date PAY_DATE;

	@Transient
	public Double Balance;

	@Transient
	public Double LEBLE30;

	@Transient
	public Double GR_TOTAL_2;

	@Transient
	public Double GR_TOTAL_1;

	@Transient
	public Double PER_PACK_UOC_QNTY;

	@Transient
	public Double DISCOUNT_PER;

	@Transient
	public Date GL_POST_DATE;

	@Transient
	public Long AUDIT_FLAG;

	@Transient
	public Long GL_POST_FLAG;

	@Transient
	public Double INVENTORY_ADJUSTED_VALUE;

	@Transient
	public String DOC_AMENDMENT;

	@Transient
	public Double ADJUSTED_VALUE;

	@Transient
	public String LO_ID;

	@Transient
	public String ITEM_NO;

	@Transient
	public String C_NAME;

	@Transient
	public String LREQ_ID;

	@Transient
	public String APPROVE_BY_NAME;

	@Transient
	public Long APPROVE_FLAG;

	@Transient
	public String ACC_NAME;

}
