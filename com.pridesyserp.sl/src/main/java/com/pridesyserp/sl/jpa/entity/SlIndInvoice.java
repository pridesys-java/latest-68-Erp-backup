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
@Table(name = "SL_IND_INVOICE")
public class SlIndInvoice extends Model {

	@Id
	@Column(updatable = false)
	public Long DOC_NO;

	@Column
	public Long IND_CONTRACT_NO;

	@Column
	public String DOC_REF_ID;

	@Column
	public String DOC_ID;

	@Column
	public Date DOC_DATE;

	@Column
	public String DELIVERY_PLACE;

	@Column
	public String CO_POST_SCRIPT;

	@Column
	public String BC_POST_SCRIPT;

	@Column
	public String IN_POST_SCRIPT;

	@Column
	public String HEADER1;

	@Column
	public String HEADER2;

	@Column
	public String HEADER3;

	@Column
	public String CARRIER;

	@Column
	public String CARRIER_NO;

	@Column
	public Date BNK_SUBMISSION_DT;

	@Column
	public Date PARTY_ACCEPT_DT;

	@Column
	public Date BNK_ACCEPT_DT;

	@Column
	public Long REALIZED_RATE;

	@Column
	public String EX_STATUS;

	@Column
	public String BANK_REF_NO;

	@Column
	public Date PARTY_SUBMISSION_DT;

	@Column
	public Date BANK_MATURITY_DT;

	@Column
	public Long GROSS_ADJUSTMENT;

	@Column
	public Long GL_POSTFLG;

	@Column
	public Long V_NO;

	@Column
	public Date PAYMENT_RCVD_DATE;

	@Column
	public Long FINALLY_SETTLED_FLAG;

	@Column
	public String SHIPMENT_NO;

	@Column
	public String POSSIBLE_ETA;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public String SHIPMENT_STATUS;

	@Column
	public String VESSEL;

	@Column
	public String ETA;

	@Column
	public String INSURANCE_COMPANY;

	@Column
	public String BILL_NO;

	@Column
	public Date BILL_DATE;

	@Column
	public String BL_NO;

	@Column
	public Date BL_DATE;

	@Column
	public Date ETD_DATE;

	@Column
	public String LOAN_BILL_NO;

	@Column
	public Long TRN_NO;

	@Column
	public Long BU_NO;

	@Transient
	public List<SlIndInvoicedtl> SL_IND_INVOICEDTL;

}
