package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_NEGOTIATION_MLC")
public class SlNegotiationMlc extends Model {

	@Id
	@Column(updatable = false)
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Date NEGOTIATION_DATE;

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
	public String BANK_REF_NO;

	@Column
	public Long GR_FLAG;

	@Column
	public String NEGOTIATION_ID;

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

	@Column
	public Long CANCEL_FLG;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long OWN_BANKDTL_NO;

	@Column
	public Long POST_FLAG;

	@Transient
	public List<SlNegotiationlcMlc> slNegotiationlcMlc;

	@Transient
	public List<SlRealizationMlc> slRealizationMlc;

}
