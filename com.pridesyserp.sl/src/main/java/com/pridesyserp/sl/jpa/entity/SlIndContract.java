package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_IND_CONTRACT")
public class SlIndContract extends Model {

	@Id
	@Column(updatable = false)
	public Long IND_CONTRACT_NO;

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
	public Long PURCHASE_PERCENTAGE;

	@Column
	public Long CURRENCY_NO;

	@Column
	public String CUSTOMERS_BANK;

	@Column
	public Long EXCHANGE_RATE;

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
	public Long LC_VALUE;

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
	public Long TOLERANCE_PER;

	@Column
	public Long CUSTOMER_BANKDTL_NO;

	@Column
	public Long LC_FLAG;

	@Column
	public Long BU_NO;

	@Column
	public Long OG_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long SUPPLIER_BANK_NO;

	@Column
	public Long SUP_BANKDTL_NO;

	@Column
	public String COVER_NOTE_NO;

	@Column
	public Date COVER_NOTE_DATE;

	@Column
	public String COVER_ORG;

	@Column
	public String LCAF_NO;

	@Column
	public String COVER_ORG_ADDR;

	@Column
	public Long LC_PAYMENT_TYPE;

	@Column
	public Long PSI_FLAG;

	@Column
	public String IRC_NO;

	@Column
	public String TIN_NO;

	@Column
	public String VAT_NO;

	@Column
	public Date SHIPMENT_VALIDITY_DATE;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public String ITEM_DESCRIPTION;

	@Column
	public Long VEHICAL_TYPE_NO;

	@Column
	public String PORT_DEPARTURE_NAME;

	@Column
	public String INSURANCE_SUPPLIER_NAME;

	@Column
	public Long FREIGHT_CHARGE;

	@Column
	public Long COM_PCT;

	@Column
	public Long COM_AMT;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String ADVISING_BANK;

	@Transient
	public List<SlIndContractdtl> SL_IND_CONTRACTDTL;

}
