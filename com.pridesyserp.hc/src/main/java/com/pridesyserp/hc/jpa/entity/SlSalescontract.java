package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_SALESCONTRACT")
public class SlSalescontract extends Model {

	@Id
	@Column(updatable = false)
	public Long CONTRACT_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Date OPENING_DATE;

	@Column
	public Long PARENTCONTRACT_NO;

	@Column
	public String DOCUMENT_ID;

	@Column
	public Date EXPIRY_DATE;

	@Column
	public Long DOCTYPE_NO;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long TENURE_NO;

	@Column
	public String SALES_TERM;

	@Column
	public Long OWN_BANKDTL_NO;

	@Column
	public String RECEIVE_THROUGH;

	@Column
	public Double PURCHASE_PERCENTAGE;

	@Column
	public Long CURRENCY_NO;

	@Column
	public String CUSTOMERS_BANK;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long AGENCY_NO;

	@Column
	public Long INACTIVE_STAT;

	@Column
	public Long COST_NO;

	@Column
	public Long PARENT_COST_NO;

	@Column
	public Long SALES_ACC_NO;

	@Column
	public Long LACOMM_ACC_NO;

	@Column
	public Long LACOMM_OFFSET_ACC_NO;

	@Column
	public String BUYER_DOC_REF;

	@Column
	public String BUYER_DOC_QUANTITY;

	@Column
	public String BUYER_DOC_DESCRIPTION;

	@Column
	public String BUYER_DOC_DATE;

	@Column
	public String BUYER_DOC_REGNO;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long FACOMM_ACC_NO;

	@Column
	public Long FACOMM_OFFSET_ACC_NO;

	@Column
	public Long AUTO_FLAG;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public String LC_FILE_NO;

	@Column
	public Double LC_VALUE;

	@Column
	public String TENURE_ON;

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
	public Double TOLERANCE_PER;

	@Column
	public Long CUSTOMER_BANKDTL_NO;

	@Column
	public Long LC_FLAG;

	@Column
	public Long BU_NO;

	@Column
	public String REF_CUSTOMER_NAME;

	@Column
	public String VAT_REG_NO;

	@Column
	public String IRC_ERC_NO;

	@Column
	public String BOND_LICENCE_NO;

	@Column
	public String MASTER_LC_DESC;

	@Column
	public String INCOTERMS;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Date INSPECTION_DATE;

	@Column
	public String EXPORT_LC;

	@Column
	public Date EXP_DATE;

	@Column
	public Double SETTLEMENT_FLAG;

	@Column
	public String SETTLE_NOTE;

	@Column
	public String SETTLEMENT_BY;

	@Column
	public Long INTERNAL_SALES_FLAG;

	@Column
	public String NOTIFY_PARTY1;

	@Column
	public String NOTIFY_PARTY2;

	@Column
	public String NOTIFY_PARTY3;

	@Column
	public Long GR_FLAG;

	@Column
	public Long LC_OPENER_NO;

	@Column
	public String C_BANK_NAME;

	@Column
	public String C_BRANCH_NAME;

	@Column
	public String C_BANK_ADD;

	@Column
	public String MST_LC_ITEM_QTY;

	@Column
	public String UD_NO;

	@Column
	public String C_NAGO_BANK;

	@Column
	public String C_NAGO_BRANCH_NAME;

	@Column
	public String C_NAGO_BANK_ADD;

	@Column
	public Long DUMMY_LC_FLAG;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public String INSURANCE_COVER_NO;

	@Column
	public Long UD_RCV;

	@Column
	public Date LC_RECEIVING_DATE;

	@Column
	public Long SPECIAL_LC;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Double CHARGE_1_PCT;

	@Column
	public Double CHARGE_2_PCT;

	@Column
	public Double CHARGE_3_PCT;

	@Column
	public Double CHARGE_4_PCT;

	@Column
	public Double CHARGE_5_PCT;

	@Column
	public String APPLICANT_TIN_NO;

	@Column
	public String BANK_AREA_CODE;

	@Column
	public String BANK_REPORTING_NO;

	@Column
	public String BD_BANK_DC_NO;

	@Column
	public String BD_BANK_CIRCULAR_NO;

	@Column
	public String BTMA_STATUS;

	@Column
	public String WHETHER_ISSUED_AS_UCP;

	@Column
	public Date BBLC_SHIPMENT_DATE;

	@Column
	public Double AMENDMENT_AMOUNT;

	@Column
	public String WHETHER_NEGOTIATION;

	@Column
	public String NEGOTITION_PERIOD;

	@Column
	public String OVERDUE_CLAUSE;

	@Column
	public Double DISCREPANCY_CHARGES;

	@Column
	public String WHETHER_BTB_LC_GENUINE;

	@Column
	public String LC_STATUS;

	@Column
	public String HS_CODE;

	@Column
	public Double STATUS_NO;

	@Column
	public Double SEND_BACK_STATUS_NO;

	@Column
	public String TIN_NO;

	@Column
	public String BIN_NO;

	@Column
	public String BENEFICIARY_BIN_NO;

	@Column
	public String TRADE_TERMS;

	@Column
	public String BEPZA_PERMISSION_NO;

	@Transient
	public List<SlSalescontractdtl> SL_SALESCONTRACTDTL;

	@Transient
	public List<SlSalescontractdtl> DTL_LIST;

}
