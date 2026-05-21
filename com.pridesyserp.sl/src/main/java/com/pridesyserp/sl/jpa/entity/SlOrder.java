package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_ORDER")
public class SlOrder extends Model {

	@Id
	@Column(updatable = false)
	public Long SO_NO;

	@TableId
	@Column(updatable = false)
	public String SO_ID;

	@Column
	public String CONTACT_PERSON_NAME;

	@Column
	public String CONTACT_PERSOR_MOBILE;

	@Column
	public String REF_CUSTOMER_NAME;

	@Column
	public Long PROD_COMPANY_NO;

	@Column
	public Long PROD_UNIT_NO;

	@Column
	public Long PROD_BU_NO;

	@Column
	public Long PRODORD_NO;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPSET_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public Date APPROVED_DATE;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long SUB_CONTRACT_NO;

	@Column
	public Date ORDER_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Date DELIVERY_FROM;

	@Column
	public Date DELIVERY_TO;

	@Column
	public Long BU_NO;

	@Column
	public String SIGNATORY1;

	@Column
	public String SIGNATORY1_LABEL;

	@Column
	public String SIGNATORY2;

	@Column
	public String SIGNATORY2_LABEL;

	@Column
	public String SIGNATORY3;

	@Column
	public String SIGNATORY3_LABEL;

	@Column
	public String SIGNATORY4;

	@Column
	public String SIGNATORY4_LABEL;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public String ORDER_STATUS;

	@Column
	public Long REQUIRED_BY;

	@Column
	public String SIGNATORY1_JOBTITLE_BU;

	@Column
	public String SIGNATORY2_JOBTITLE_BU;

	@Column
	public String SIGNATORY3_JOBTITLE_BU;

	@Column
	public String SIGNATORY4_JOBTITLE_BU;

	@Column
	public Long PI_NO;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long DELIVERY_BY;

	@Column
	public String DESTINATION;

	@Column
	public Long CONTRACT_NO;

	@Column
	public String REFFERENCE_NO;

	@Column
	public Long SI_NO;

	@Column
	public String RATE_SHOW_FLAG;

	@Column
	public String ORDER_FORM;

	@Column
	public Long ORDER_TYPE;

	@Column
	public Long SETTLE_FLAG;

	@Column
	public String SETTLE_REASON;

	@Column
	public Long CANCEL_FLAG;

	@Column
	public Long SYNC_FLG;

	@Column
	public Long SYNC_BY;

	@Column
	public Date SYNC_DATE;

	@Column
	public Long SYNC_AMENDMENT_NO;

	@Column
	public Long CHECK_FLAG;

	@Column
	public Long CHECK_BY;
	
	@Column
	public Long HC_ORDER_NO;

	@Transient
	public List<SlOrderdtl> DTL_LIST;

	@Transient
	public List<SlLoanDelivery> DTL_LIST_LOAN_DELIVERY;

	@Transient
	public String CUSTOMER_ID;

	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public String SI_ID;

	@Transient
	public String BU_NAME;

	@Transient
	public Double ALLOCATE_VAL;

	@Transient
	public Double SUM_TOTAL;

	@Transient
	public String INT_EMP_NAME;

	@Transient
	public Date FROM_DATE;

	@Transient
	public Date TO_DATE;

	@Transient
	public Long CANCEL_PI;
	
	@Transient
	public Long APPROVE;

	@Transient
	public Long CHK_BAL;

	@Transient
	public Long CHK_ADV;

	@Transient
	public Long ITEM_NO;

}
