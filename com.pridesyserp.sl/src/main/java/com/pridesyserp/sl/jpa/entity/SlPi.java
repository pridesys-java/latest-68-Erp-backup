package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_PI")
public class SlPi extends Model {

	@Id
	@Column(updatable = false)
	public Long PI_NO;

	@TableId
	@Column(updatable = false)
	public String PI_ID;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	@Column
	public Date PI_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String DESCR;

	@Column
	public Long CUR_NO;

	@Column
	public Double EXCHANGE_RATE;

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
	public Double ADDITIONAL_COMMISSION;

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

	@Column
	public String CUST_CONTACT_PERSON_NAME;

	@Column
	public Long CONVERT_FLAG;

	@Column
	public Long STATUS_NO;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Transient
	public String BU_NAME;
	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public String OWN_BANKDTL;
	@Transient
	public String CURRENCY;
	@Transient
	public String SALES_EMP_NAME_ID;

	@Transient
	public String CONTRACT;
	@Transient
	public String CANCELLED;

	@Transient
	public String NAME;
	@Transient
	public String ITEM_NAME;

	@Transient
	public String APPROVAL_PERSON;

	@Transient
	public List<SlPidtl> DTL_LIST;

	@Transient
	public List<SlPiterm> DTL_LIST_TERM;

	@Transient
	public List<SlPidtlIteminfo> DTL_LIST_ITEM_INFO;

	@Transient
	public Double SUM_ALL;

	@Transient
	public String CUSTOMER_ID;
	@Transient
	public String LC_NO;

	@Transient
	public String BANK_NAME;

	@Transient
	public Date DOC_DATE;

	@Transient
	public String PREQ_STAT;

	@Transient
	public Date ST_DATE;

	@Transient
	public Date END_DATE;

	@Transient
	public Date DOC_FLAG;

}
