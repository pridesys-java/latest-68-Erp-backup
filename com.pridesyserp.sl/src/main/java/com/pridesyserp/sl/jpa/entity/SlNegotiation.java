package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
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
	@TableId
	@Column(updatable = false)
	public String NEGOTIATION_ID;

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
	public Double NEG_AMT;

	@Column
	public Long NEG_CURRENCY_NO;

	@Column
	public Double NEG_EXCHANGE_RATE;

	@Column
	public String BANK_REF_NO;

	@Column
	public Double GR_FLAG;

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

	@Transient
	public List<SlNegodocdtl> DTL_LIST;
	@Transient
	public List<SlRealization> DTL_LIST_REEALIZATION;

	@Transient
	public Long CUSTOMER_NO;
	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public Long CONTRACT_NO;
	@Transient
	public String DOC_AMENDMENT;

	@Transient
	public Long CUR_NO;

	@Transient
	public String MODULE;

	@Transient
	public Date POST_DATE;

	@Transient
	public Long GL_CHECK;

	@Transient
	public Long VOUCHER_OPTION;

	@Transient
	public Long CUST_ACC_NO;
	@Transient
	public Double NEGO_IN_AMT;

	@Transient
	public String PCT_OF;
	@Transient
	public String TYPE;
	@Transient
	public String NEGO_ATTACHMENT;
	@Transient
	public String AMOUNT_IN_TK;
	@Transient
	public String VOUCHER_POST_FLAG;
	@Transient
	public Long ACC_NO;
	@Transient
	public Double NEG_RISD_AMT;

	@Transient
	public String NEG_CURRENC;

	@Transient
	public Long ORIG_SQL_STATE;

	@Transient
	public String OWN_BANKDTL;

	@Transient
	public String COST_NAME;
	@Transient
	public String BANKREF_LIST;
	@Transient
	public String REAL_CURRENCY;
	@Transient
	public String VTYPE_NO;
	@Transient
	public String V_ID;
	@Transient
	public String VOUCHER_ID;
	@Transient
	public String V_NO;
	@Transient
	public String FILE_NAME;
	@Transient
	public String NEGO_V_ID_MODULE;

	@Transient
	public String NEG_CURRENCY;
	@Transient
	public Long CUST_NO;
	@Transient
	public Long BANK_NO;

	@Transient
	public Long OWN_BANKDTL_NO;

}
