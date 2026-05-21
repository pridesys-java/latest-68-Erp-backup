package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="SL_PI") 
public class SlPi extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PI_NO;

	@Column
	public String PI_ID;

	@Column
	public Date PI_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String DESCR;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long SALES_EMP_NO;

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
	public Long DOCUMENT_FLAG;

	@Column
	public Long PITYPE_NO;

	@Column
	public Long OWN_BANKDTL_NO;

	@Column
	public Date EXPIRY_DATE;

	@Column
	public String CUST_ADDRESS;

	@Column
	public String PINOTE;

	@Column
	public Long PI_PAYMENT;

	@Column
	public Long BU_NO;

	@Column
	public Long PI_COMPANY_NO;

	@Column
	public String REF_CUSTOMER_NAME;

	@Column
	public String PI_ID_DESC;

	@Column
	public String HS_CODE;

	@Column
	public String PI_ID_OLD;

	@Column
	public String CASH_TYPE;

	@Column
	public Long INTERNAL_SALES_FLAG;

	@Column
	public Long ADDITIONAL_COMMISSION;

	@Column
	public Date LAST_SHIP_DATE;

	@Column
	public String PI_COMPANY_ADDR;

	@Column
	public Long SETTLE_FLAG;

	@Column
	public Long SETTLE_BY;

	@Column
	public String SETTLE_NOTE;

	@Column
	public Date SETTLE_DATE;

	@Column
	public Date APPROVED_DATE;

	@Column
	public Long CHECK_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public Long CHECK_FLAG;

	@Column
	public String TENURE_ON;

	@Column
	public Long TENURE_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long VAT_NOTE_NO;

	@Column
	public Long REGION;

	@Column
	public Long BUSINESS_TYPE;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public String CONFIRM_TYPE;

	
    //#IMPORT_SECTION#

} 
