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
@Table(name = "SL_IND_INDENT")
public class SlIndIndent extends Model {

	@Id
	@Column(updatable = false)
	public Long IND_NO;

	@Column
	public String IND_ID;

	@Column
	public Date IND_DATE;

	@Column
	public Long BU_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Date VALID_TILL_DATE;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long PRINT_FLAG;

	@Column
	public String IND_STATUS;

	@Column
	public Long PNSGRP_NO;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long SIGNATORY_BY;

	@Column
	public String SIGNATORY_BY_BUYER;

	@Column
	public String SIGNATORY_BY_BUYER_DESIG;

	@Column
	public Long PREPARED_BY;

	@Column
	public Long CONTRACT_BY;

	@Column
	public String DESCRIPTION;

	@Column
	public Long DISCOUNT_AMOUNT;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long RECEIVE_STORE_NO;

	@Column
	public Long IND_CONTRACT_NO;

	@Column
	public Long COST_NO;

	@Column
	public String CONTRACT_BY_SELLER;

	@Column
	public Long SYSTEM_GEN_FLAG;

	@Column
	public Long LC_REQUIRED;

	@Column
	public Long IND_TYPE_NO;

	@Column
	public Date EXPIRE_DATE;

	@Column
	public Long CANCEL_FLAG;

	@Column
	public Long OWN_BANKDTL_NO_01;

	@Column
	public Long OWN_BANKDTL_NO_02;

	@Column
	public String IND_TYPE;

	@Column
	public Long INCO_TERMS_NO;

	@Column
	public Long VEHICAL_TYPE_NO;

	@Column
	public Long PORT_ARRIVAL_NO;

	@Column
	public Long FREIGHT_CHARGE;

	@Column
	public Long INACTIVE_STAT;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long REVISED_FLAG;

	@Column
	public Long COM_PCT;

	@Column
	public Long COM_AMT;

	@Column
	public String OWN_BANK_NAME_01;

	@Column
	public String OWN_BANK_NAME_02;

	@Transient
	public List<SlIndIndentdtl> SL_IND_INDENTDTL;

}
