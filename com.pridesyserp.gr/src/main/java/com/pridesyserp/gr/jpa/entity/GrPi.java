package com.pridesyserp.gr.jpa.entity;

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
@Table(name = "GR_PI")
public class GrPi extends Model {

	@Id
	@Column(updatable = false)
	public Long PI_NO;

	@Column
	public String PI_ID;

	@Column
	public String ENTRY_NO;

	@Column
	public Date ENTRY_DATE;

	@Column
	public String ITEM;

	@Column
	public Long BOOKING_COMPANY_NO;

	@Column
	public Long DEL_COMPANY_NO;

	@Column
	public String SOURCE_TYPE;

	@Column
	public Date PI_DATE;

	@Column
	public String PI_TYPE;

	@Column
	public Long DELMODE_NO;

	@Column
	public String PI_STATUS;

	@Column
	public String PREVIOUS_PI_ID;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Date DEL_DATE;

	@Column
	public Long TENOR_NO;

	@Column
	public Date BBLC_OPEN_DATE;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long AUDIT_USER_ID;

	@Column
	public String AUDIT_SL_NO;

	@Column
	public String PI_QTY_TYPE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Double LOCAL_VALUE;

	@Column
	public Double PREVIOUS_PI_VALUE;

	@Column
	public String PREVIOUS_PI_NOTE;

	@Column
	public Double PI_GROUP;

	@Column
	public Double BBLC_ID;

	@Column
	public Date ETA_ONBOARD;

	@Column
	public Date GOODS_RECEIVED_ON;

	@Column
	public Double GOODS_RECEIVED_BY;

	@Column
	public String GOODS_RECEIVED_STATUS;

	@Column
	public Double APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String NOTE;

	@Column
	public Double ENTRY_TYPE;

	@Column
	public String LAST_COMMENT;

	@Column
	public Double ATTACHMENT_COUNT;

	@Column
	public Double COMMENT_STATUS;

	@Column
	public Double EXCHANGE_RATE_USD;

	@Column
	public Long PREVIOUS_PI_NO;

	@Column
	public Long V_NO;

	@Column
	public Date GL_POSTDATE;

	@Column
	public Date PAYMENT_DATE;

	@Column
	public Double AUDITED_VALUE;

	@Column
	public String NARRATION;

	@Column
	public Long COST_NO;

	@Column
	public Long STATUS_NO;

	@Column
	public Double PRIORITY_LEVEL;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Column
	public String LC_FILE_NO;

	@Column
	public Double PI_VALUE;

	@Column
	public String AUDIT_REF_NO;

	@Column
	public String ORDER_TYPE;

	@Column
	public String MATURITY_TYPE;

	@Column
	public Long PAYMODE_NO;

	@Column
	public String PROCESS_TYPE;

	@Column
	public String UD_REQUIRED;

	@Transient
	public String TASK;

	@Transient
	public String REMARKS;

	@Transient
	public Date POST_DATE;

	@Transient
	public String PI_SEASON;

	@Transient
	public String UNIT_NAME;
	@Transient
	public String COST_NAME;

	@Transient
	public String GL_POSTING;

	@Transient
	public String VOUCHER;

	@Transient
	public String BUYER;

	@Transient
	public Double FILE_VALUE;

	@Transient
	public Long APP_PROCESSTYPE_NO;

	@Transient
	public Double Bill_VALUE_BASE;

	@Transient
	public String PAY_MODE_NAME;

	@Transient
	public Long ACC_NO;

	@Transient
	public String TENOR_NAME;

	@Transient
	public String TENOR;

	@Transient
	public String SUPPLIER_ORIGIN_BASE;

	@Transient
	public String SUPPLIER_NAME;

	@Transient
	public Long UNIT_DEPT_NO;

	@Transient
	public String SUPPLIER_ORIGIN;

	@Transient
	public String SUPPLIER;

	@Transient
	public String SUPPLIER_ID;

	@Transient
	public String DEL_PLACE;

	@Transient
	public String MERCHANDISER;

	@Transient
	public String BOOK_UNIT;

	@Transient
	public List<GrPidtl> DTL_LIST;

	@Transient
	public List<GrPibooking> DTL_LIST_PIBOOKING;

	@Transient
	public List<GrPisuggbudget> DTL_LIST_PISUGGBUDGET;

	@Transient
	public List<GrPipaymentcharge> DTL_LIST_PIPAYMENTCHARGE;

	@Transient
	public List<GrBilldependency> DTL_LIST_BILLDEPENDENCY;

    @Transient
    public List<GrPidtl> GR_PIDTL;

	@Transient
	public List<GrPibooking> GR_PIBOOKING;

	@Transient
	public List<GrPisuggestedlc> GR_PISUGGESTEDLC;

	@Transient
	public List<GrPisuggbudget> GR_PISUGGBUDGET;

	@Transient
	public List<GrPipaymentcharge> GR_PIPAYMENTCHARGE;

	@Transient
	public List<GrPiHsCode> GR_PI_HS_CODE;

	@Transient
	public List<GrBilldependency> GR_BILLDEPENDENCY;

	@Transient
	public String MERCHAN_USER_NO_D;

}
