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
@Table(name = "IN_WORKORDER")
public class InWorkorder extends Model {

	@Id
	@Column(updatable = false)
	public Long WO_NO;

	@Column
	public String WO_ID;

	@Column
	public Date WO_DATE;

	@Column
	public Long BU_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Date VALID_TILL_DATE;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long PRINT_FLAG;

	@Column
	public String WO_STATUS;

	@Column
	public Long PNSGRP_NO;

	@Column
	public Long CUR_NO;

	@Column
	public Long SIGNATORY_BY;

	@Column
	public String SIGNATORY_BY_SELLER;

	@Column
	public String SIGNATORY_BY_SELLER_DESIG;

	@Column
	public Long PREPARED_BY;

	@Column
	public Long CONTRACT_BY;

	@Column
	public String DESCRIPTION;

	@Column
	public String WO_TYPE;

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
	public Long SL_CONTRACT_NO;

	@Column
	public Long COST_NO;

	@Column
	public String CONTRACT_BY_SELLER;

	@Column
	public Long SYSTEM_GEN_FLAG;

	@Column
	public Long LC_REQUIRED;

	@Column
	public Long CS_NO;

	@Column
	public Long SETTLEMENT_FLAG;

	@Column
	public String SETTLEMENT_NOTE;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPROVE;

	@Column
	public Long PAYMODE;

	@Column
	public Long APPSET_NO;

	@Column
	public String TAX_PAYEE_FLAG;

	@Column
	public String VAT_PAYEE_FLAG;

	@Column
	public Long VAT_NOTE_NO;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Long AMENDMENT_BY;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long DELIVERY_MODE;

	@Column
	public Long WORKORDER_TYPE;

	@Column
	public Long INCOTERMS;

	@Column
	public Long METHOD_OF_PAYMENT;

	@Column
	public Long TERMS_OF_PAYMENT;

	@Column
	public String WO_ON;

	@Column
	public Long MRR_QC_FLAG;

	@Column
	public Long DEMAND_FLAG;

	@Column
	public Long SOURCE_NO;

	@Column
	public Long APRV_SUBMIT;

	@Column
	public Date APRV_SUBMIT_DATE;

	@Column
	public Long APRV_SUBMITBY;

	@Column
	public String STATUS_NAME;

	@Column
	public Long REQ_TO;

	@Column
	public Long PURGROUP_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Double DISCOUNT_AMOUNT;

	@Column
	public Double PCT;

	@Column
	public Double STATUS_NO;

	@Column
	public Double ADVANCE_AMOUNT;
	
	@Column
	public Long LOCAL_LC_FLAG;

	@Transient
	public String SUPPLIER;

	@Transient
	public String C_NAME;

	@Transient
	public String BU_NAME;

	@Transient
	public List<InWorkorderdtl> DTL_LIST;

	@Transient
	public List<InWoterm> DTL_LIST_WO_TERM;

	@Transient
	public List<InItemcost> DTL_LIST_ITEM_COST;

	@Transient
	public InWoapproval APPROVAL;

	@Transient
	public String REMARKS;

	@Transient
	public Long APP_PROCESSTYPE_NO;

	@Transient
	public Long P_COMPANY_NO;

	@Transient
	public String PREPARED_BY_NAME;

	@Transient
	public String ITEM_NAME;
	@Transient
	public String UOM_SHORT;

	@Transient
	public String UOM;

	@Transient
	public Double VALUE;

	@Transient
	public Double TOTAL_AMOUNT;

	@Transient
	public String DISCOUNT_AMOUNT_BOTTOM;

	@Transient
	public String ITEM_ID;

	@Transient
	public Long APP_LEVEL;
	@Transient
	public Long USER_LEVEL;

	@Transient
	public String SUPPLIER_NAME;
	@Transient
	public String SIGNATORY_BY_INFO;

	@Transient
	public String RECEIVE_STORE_NAME;

	@Transient
	public String PREPARED_BY_INFO;
	@Transient
	public String CONTRACT_BY_INFO;

	@Transient
	public String SIGNATORY_BY_JOBTITLE;

	@Transient
	public String COST_NAME;

	@Transient
	public Date APPROVED_DATE;

	@Transient
	public String SUPPLIER_ID;

	@Transient
	public String CUR_NAME;

	@Transient
	public String EMP_NAME;

	@Transient
	public Long EMP_NO;

	@Transient
	public Date CS_DATE;

	@Transient
	public String CS_ID;

	@Transient
	public String WO_REFERENCE;

	@Transient
	public String REFERENCE_STAT;

	@Transient
	public String PUR_REQ;
	
	@Transient
	public List<InWoterm> WO_TERMS;
	
	@Transient
	public List<InWorkorderAddCharge> IN_WORKORDER_ADD_CHARGE;

}
