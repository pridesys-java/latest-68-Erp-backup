package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_DOC")
public class SlDoc extends Model {

	@Id
	@Column(updatable = false)
	public Long DOC_NO;

	@Column
	@TableId
	public Long SL_CONTRACT_NO;

	@Column
	public Long DOC_SUBMESSION_BANKDTL_NO;

	@Column
	public String LC_AM_NO;

	@Column
	public String LC_AM_DATE;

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
	public Long HIDE_DOC_DATE;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Long INTERNAL_SALES_FLAG;

	@Column
	public Long GR_FLAG;

	@Column
	public Long BTMA;

	@Column
	public String GROSS_WEIGHT;

	@Column
	public String NET_WEIGHT;

	@Column
	public String FREIGHT_CHARGE_TYPE;

	@Column
	public String EXP_NO;

	@Column
	public Date FDD_DATE;

	@Column
	public String FDD_NO;

	@Column
	public Long ADVANCE_FLAG;

	@Column
	public String GATE_PASS_NO;

	@Column
	public Date GATE_PASS_DATE;

	@Column
	public String TTL_QTY_ITEM_EXP_LC;

	@Column
	public String ANNUAL_PRODUCTION;

	@Column
	public Date EXP_DATE;

	@Column
	public Long FREIGHT_CHARGE;

	@Column
	public Long ADDITIONAL_CHARGE;

	@Column
	public Long CLAIM_VALUE;

	@Column
	public Long ADJUST_VALUE;

	@Column
	public Long AUTHORITY_SIGN_NO;

	@Transient
	public String DOC_TYPE;

	@Transient
	public Long CUSTOMER_NO;

	@Transient
	public List<SlDocdtl> slDocdtlList;

}
