package com.pridesyserp.sl.jpa.entity;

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
@Table(name = "SL_INVOICE")
public class SlInvoice extends Model {

	@Id
	@Column(updatable = false)
	public Long SI_NO;

	@TableId
	@Column(updatable = false)
	public String SI_ID;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Date INVOICE_DATE;

	@Column
	public Long SO_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Date MATURITY_DATE;

	@Column
	public String DESCRIPTION;

	@Column
	public String SALES_TYPE;

	@Column
	public Double GRAND_TOTAL;

	@Column
	public Double SALES_TOTAL;

	@Column
	public Double VAT;

	@Column
	public Double DISCOUNT;

	@Column
	public Long EMP_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long INST_CHARGE;

	@Column
	public Double VAT_PCT;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public Long BU_NO;

	@Column
	public Long AGINGPERIOD_NO;

	@Column
	public Long CUSTTYPE_INSTPOL_NO;

	@Column
	public Long INSTPOL_NO;

	@Column
	public Long AC_VOUCHER_NO;

	@Column
	public Long DISCOUNT_COST_NO;

	@Column
	public Long VAT_COST_NO;

	@Column
	public String VOID_FLAG;

	@Column
	public Double COMMISSION;

	@Column
	public Double AIT;

	@Column
	public Double OTHER;

	@Column
	public Long AC_POST_FLAG;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Date GL_POSTDATE;

	@Column
	public Date SHIFT_ORDER_DATE;

	@Column
	public Date SUBMISSION_DATE;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Date BL_DATE;

	@Column
	public Long EXP_NO;

	@Column
	public Date EXP_DATE;

	@Column
	public Date PA_DATE;

	@Column
	public String SHIPMENT_MODE;

	@Column
	public String INVOICE_TYPE;

	@Column
	public Date INVOICE_DATE_TO;

	@Column
	public Long SLA_NO;

	@Column
	public Date INVOICE_DATE_FROM;

	@Column
	public Long SLA_AMENDMENT_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long DISCOUNT_ACC_NO;

	@Column
	public Long VAT_ACC_NO;

	@Column
	public Long SALES_ACC_NO;

	@Column
	public Long SALES_RET_ACC;

	@Column
	public Long AIT_ACC;

	@Column
	public Long OTHERS_ACC;

	@Column
	public Long COM_ACC;

	@Column
	public Long OTHERS_CLEARING_ACC;

	@Column
	public Long VAT_CLEARING_ACC;

	@Column
	public Long ROUND_DIFF_ACC_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public Long DISCOUNT_ITEM;

	@Column
	public Long DISCOUNT_INVOICE;

	@Column
	public Double ROUND_DIFF;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Double TC_CHECKED_BY;

	@Column
	public Date TC_CHECKED_DATE;

	@Column
	public Double TC_CHECKED_FLAG;

	@Column
	public Long SALES_EMP_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long LO_NO;

	@Column
	public Double LOAN_TRND_NO;

	@Column
	public String NEGOTIATOR;

	@Column
	public String REF_CUSTOMER_NAME;

	@Column
	public Long CUST_CONTACT_PERSON_DTL_NO;

	@Column
	public String NOTE;

	@Column
	public Long VAT_NOTE_NO;

	@Column
	public Long CREDIT_DURATION;

	@Column
	public Long TOTAL_CHARGE;

	@Column
	public Long ADJUSTMENT_DISCOUNT;

	@Column
	public Long COLLECTION_AMT;

	@Column
	public Long RCV_AMT;

	@Transient
	public List<SlInvoicedtl> DTL_LIST;

	@Transient
	public List<SlSiterm> SL_SITERM;

	@Transient
	public List<SlCollection> DTL_LIST_COLLECTION;

	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public String BU_NAME;

	@Transient
	public String ACC_NAME;

	@Transient
	public Long TRN_NO;

	@Transient
	public String TRN_ID;

	@Transient
	public Date TRN_DATE;

	@Transient
	public String DEL_TYPE;

	@Transient
	public Long CURR_BU;

	@Transient
	public Long ORDER_TYPE;

	@Transient
	public Long ORDER_FORM;

	@Transient
	public String NARATION;

	@Transient
	public Long POST_FLAG;

	@Transient
	public Long V_NO;

	@Transient
	public Long Approve;
	@Transient
	public Long SC_NO;
	@Transient
	public Date POST_DATE;

	@Transient
	public String PAY_TYPE;

	@Transient
	public String SETTLEMENT_TYPE;

	@Transient
	public Long VOUCHER_OPTION;

	@Transient
	public Long INV_CUSTOMER_NO;

	@Transient
	public String PI_NO;
	@Transient
	public Long PI_CUSTOMER_NO;

	@Transient
	public Double INTEREST_AMT;
	@Transient
	public Double DISC_AMT;
	@Transient
	public String VID;
	@Transient
	public String STATUS;

	@Transient
	public String C_NAME;

	@Transient
	public String SALES_TYPE_NAME;

	@Transient
	public String VOUCHER_CHK;

}
