package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_SUPPOFFER")
public class InSuppoffer extends Model {

	@Id
	@Column(updatable = false)
	public Long SUPPOFFER_NO;

	@Column(updatable = false)
	public String SUPPOFFER_ID;

	@Column
	public String SUPP_REF_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long PQRY_NO;

	@Column
	public Date OFFER_DATE;

	@Column
	public String SUPP_CONDITION;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long CUR_NO;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public String SUPPLIER_BANK_ADDR;

	@Column
	public String STATUS;

	@Column
	public String DESCRIPTION;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Double ADJUSTMENT_AMOUNT;

	@Column
	public Date EXPIRY_DATE;

	@Column
	public Long REPLACED_BY;

	@Column
	public Long REP_APP_BY;

	@Column
	public Date REP_APP_DATE;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Long CANCEL_FLAG;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long OWN_BANKDTL_NO;

	@Column
	public Long OFFERTYPE_NO;

	@Column
	public Long SALESCONTRACT_NO;

	@Column
	public Long SALESCONS_BUDGET_NO;

	@Column
	public Long WO_NO;

	@Column
	public Long PREQ_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long PORT_ARRIVAL_NO;

	@Column
	public String DESTINATION;

	@Column
	public String LC_PAYMENT_TYPE;

	@Column
	public Long ADV_BANKDTL_NO;

	@Column
	public Long FREIGHT_CHARGE;

	@Column
	public String SUP_ADV_BANKDTL;

	@Column
	public Long CS_NO;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPSET_NO;

	@Column
	public String SUPPOFFER_STAT;

	@Column
	public Long BU_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long DELIVERY_MODE;

	@Column
	public Long INCOTERMS;

	@Column
	public Long METHOD_OF_PAYMENT;

	@Column
	public Long TERMS_OF_PAYMENT;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public Long NEGOTIATION_ON;

	@Column
	public Long REF_SUPPOFFER_NO;

	@Column
	public Long LOCAL_AGENT_NO;
	
	@Column
	public String LC_TYPE;

	@Transient
	public List<InSuppofferdtl> IN_SUPPOFFERDTL;

	@Transient
	public List<InSuppofferAddCharge> IN_SUPPOFFER_ADD_CHARGE;

	@Transient
	public List<InPiterm> IN_PITERM;

}
