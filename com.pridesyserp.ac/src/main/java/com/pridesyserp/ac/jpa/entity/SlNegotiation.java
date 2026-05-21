package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_NEGOTIATION")
public class SlNegotiation extends Model {

	@Id
	@Column(updatable = false)
	public Long NEGOTIATION_NO;

	@Column(updatable = false)
	public String NEGOTIATION_ID;

	@Column
	public Long CANCEL_FLG;

	@Column
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Long LOAN_BASED_ON;

	@Column
	public Date NEGOTIATION_DATE;

	@Column
	public Long SALESCONTRACT_NO;

	@Column
	public Date REALIZATION_DATE;

	@Column
	public String REALIZATION_DESCR;

	@Column
	public Date GL_POST_NEGODATE;

	@Column
	public Date GL_POST_REALDATE;

	@Column
	public Long NEGO_VNO;

	@Column
	public Long REAL_VNO;

	@Column
	public Long COST_NO;

	@Column
	public String NEGOTIATION_DESCR;

	@Column
	public String COURIER_NO;

	@Column
	public Date DOC_SEND_DATE;

	@Column
	public Double RISD_AMT;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long NEG_AMT;

	@Column
	public Long NEG_CURRENCY_NO;

	@Column
	public Long NEG_EXCHANGE_RATE;

	@Column
	public String BANK_REF_NO;

	@Column
	public Long GR_FLAG;

	@Column
	public Long NEGOTIATION_BY;

	@Column
	public Long REALIZATION_BY;

	@Column
	public String TRN_TYPE;

	@Column
	public String LOAN_TYPE;

	@Column
	public Date APPLICATION_DATE;

	@Column
	public Long NEGOTIATIONMST_NO;

	@Column
	public Long PAYMENT_ADVICE_NO;

	@Transient
	public List<SlRealization> SL_REALIZATION_LIST;

	@Transient
	public List<SlPaymentDiscount> SL_PAYMENT_DISCOUNT_LIST;

	@Transient
	public List<SlPayAdvicedtl> SL_PAY_ADVICEDTL_LIST;

	@Transient
	public Double LC_EXCHANGE_RATE;

	@Transient
	public String DOC_AMENDMENT;

	@Transient
	public String OWN_BANKDTL;

	@Transient
	public String LC_CURRENCY;

	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public String BANKREF_LIST;

	@Transient
	public String ADVICE_ID;

	@Transient
	public String C_NAME;

	@Transient
	public Double NEG_BASE_AMT;

	@Transient
	public Date POST_DATE;

	// #IMPORT_SECTION#
}
