package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_CONFIG")
public class SlConfig extends Model {

	@Id
	@Column(updatable = false)
	public Long SL_CONFIG_NO;

	@Column
	public Long BARCODE_REPORT_SHOW_PRICE_FLAG;

	@Column
	public Long FAIRSHOP_DISCOUNT_PCT_SHOW;

	@Column
	public Long OG_NO;

	@Column
	public Long CONFIG_NO;

	@Column
	public Long SALES_TRNTYPE_NO;

	@Column
	public Long RETURN_TRNTYPE_NO;

	@Column
	public Long SALES_VTYPE_NO;

	@Column
	public Long COLL_VTYPE_NO;

	@Column
	public Long REFUND_VTYPE_NO;

	@Column
	public Long SALES_ACC_NO;

	@Column
	public Long VAT_ACC_NO;

	@Column
	public Long DISC_ACC_NO;

	@Column
	public Long REFUND_ACC_NO;

	@Column
	public Long INST_EXTRA_CHARGE_ACC_NO;

	@Column
	public Long INST_INT_ACC_NO;

	@Column
	public Long INST_DISC_ACC_NO;

	@Column
	public String COM_TAX_ROUND_TYPE;

	@Column
	public String ROUND_FMT;

	@Column
	public String AIT_APPLIES;

	@Column
	public Long P_INVOICE_FLG;

	@Column
	public Long NEGO_VTYPE_NO;

	@Column
	public Long REALIZE_VTYPE_NO;

	@Column
	public Long P_SO_PI_FLG;

	@Column
	public String BANK_DOCSETUP;

	@Column
	public Long PI_ADDR_FLAG;

	@Column
	public Long BANK_DOC_VTYPE_NO;

	@Column
	public String SALESCONTRACT_COL1_NAME;

	@Column
	public String SALESCONTRACT_COL2_NAME;

	@Column
	public String SALESCONTRACT_COL3_NAME;

	@Column
	public String SALESCONTRACT_COL4_NAME;

	@Column
	public String SALESCONTRACT_COL5_NAME;

	@Column
	public String SALESCONTRACT_COL6_NAME;

	@Column
	public String SLA_COL1_NAME;

	@Column
	public String SLA_COL2_NAME;

	@Column
	public String SLA_COL3_NAME;

	@Column
	public String SLA_COL4_NAME;

	@Column
	public String SLA_COL5_NAME;

	@Column
	public String SLA_COL6_NAME;

	@Column
	public Long AUTO_GENERATE_INDENT_ID;

	@Column
	public Long POS_ID_AUTO_GENERATE;

	@Column
	public Long AUTO_GENERATE_IND_INVOICE_ID;

	@Column
	public Long AUTO_GENERATE_INDENT_PI_ID;

	@Column
	public String DOC_VOUCHER_DATE_FLG;

	@Column
	public Long DEFAULT_CHECK_RCV_ACC_NO;

	@Column
	public Long AUTO_ACCOUNT_RECEIVABLE_FLAG;

	@Column
	public Long DEFAULT_CASH_RCV_ACC_NO;

	@Column
	public Long CASH_JOURNAL_FLAG;

	@Column
	public Long COMPANY_POLICY_WISE_POS;

	@Column
	public Long CUSTOMER_BU_FLAG;

	@Column
	public Long DEFAULT_COLL_COMPANY;

	@Column
	public Long BU_WISE_CUSTOMER_FLG;

	@Column
	public Long ITEM_WISE_SALES_JOURNAL_FLG;

	@Column
	public Long AIT_CALC_FROM_COMM_FLG;

	@Column
	public Long CONCAT_FILE_NO_EXP_LC_FLG;

	@Column
	public Long INVOICE_CHECK_FOR_DELIVERY;

	@Column
	public Long DELIVERY_CHECK;

	@Column
	public Long SALES_CONTRACT_CHECK;

	@Column
	public Long VAT_PCT;

	@Column
	public Long LOAN_VTYPE_NO;

	@Column
	public Long PI_WISE_ASCENDING_FLAG;

	@Column
	public Long RECEIVE_VTYPE_NO;

	@Column
	public Long DEFAULT_CUST_ACC_NO;

	@Column
	public Long SALE_INVOICE_POSTING_ON_DC;

	@Column
	public Long NOT_EDITABLE_CUSTOMER;

	@Column
	public Double DC_TOLARANCE_VAL;

	@Column
	public Long IS_GMT_STYLE_REQUIRED;

	@Column
	public Long COLLECTION_ADJ_ACC_NO;

	@Column
	public Long PI_IDCONFIG_FLAG;

	@Column
	public Long ORDER_IDCONFIG_FLAG;

	@Column
	public Long SI_IDCONFIG_FLAG;

	@Column
	public String CHARGE_1_LABEL;

	@Column
	public String CHARGE_2_LABEL;

	@Column
	public String CHARGE_3_LABEL;

	@Column
	public String CHARGE_4_LABEL;

	@Column
	public String CHARGE_5_LABEL;

	@Column
	public Date PARTY_ACCEPTANCE_MAIL_ST_DATE;

	@Column
	public Date BANK_MATURITY_MAIL_ST_DATE;

	@Column
	public Long KINTTING_COMMISSION_FLAG;

	@Column
	public Long PI_APPROVAL_LAYERWISE;

	@Column
	public Long DO_APPROVAL_LAYERWISE;

	@Column
	public Long EXPORT_LC_APPROVAL_LAYERWISE;

	@Column
	public Long PARALLEL_DO_FLAG;

	@Column
	public Long SALES_INV_APPROVAL_LAYERWISE;

	@Column
	public Long SKIP_PI_LC_TENOR;

	@Column
	public Long OVERWRITE_SALES_DISCOUNT;

	@Column
	public Long TRADING_DISCOUNT_POLICY;

	@Transient
	public String ITEM_NAME;

	@Transient
	public String TRN_NAME;

	@Transient
	public String SALES_ACC_NAME;

	@Transient
	public String VAT_ACC_NAME;

	@Transient
	public String DISC_ACC_NAME;

	@Transient
	public String REFUND_ACC_NAME;

	@Transient
	public String DEFAULT_CHECK_RCV_ACC_NO_NAME;

	@Transient
	public String DEFAULT_CASH_RCV_ACC_NO_NAME;

	@Transient
	public String COLLECTION_VOUCHER;

	@Transient
	public String REFUND_VOUCHER;

	@Transient
	public String SALES_VOUCHER;

	@Transient
	public String BANK_DOC_VOUCHER;

	@Transient
	public String NEGOTIATION_VOUCHER;

	@Transient
	public String REFUND_ACC;

	@Transient
	public String DISCOUNT_ACCOUNT;

	@Transient
	public String VAT_ACCOUNT;

	@Transient
	public String REALIZATION_VOUCHER;

	@Transient
	public String PI_ADDRESS;

	@Transient
	public String BANK_DOCUMENT;

	@Transient
	public String SALES_TRANCTION_NAME;

	@Transient
	public String RETURN_TRANCTION_NAME;

	@Transient
	public String DEFAULT_CASH_RCV_ACC_NAME;

	@Transient
	public String DEFAULT_CHECK_RCV_ACC_NAME;

}
