package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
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
    public String PI_ID;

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
    public Long PI_GROUP;

    @Column
    public Long BBLC_ID;

    @Column
    public Date ETA_ONBOARD;

    @Column
    public Date GOODS_RECEIVED_ON;

    @Column
    public Long GOODS_RECEIVED_BY;
    
    @Column
    public Long ORDERPI_NO;

    @Column
    public String GOODS_RECEIVED_STATUS;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public String NOTE;

    @Column
    public Long ENTRY_TYPE;

    @Column
    public String LAST_COMMENT;

    @Column
    public Long ATTACHMENT_COUNT;

    @Column
    public Long COMMENT_STATUS;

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
    public Long AUDITED_VALUE;

    @Column
    public String NARRATION;

    @Column
    public Long COST_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Long PRIORITY_LEVEL;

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
    public Long SETTLE_FLAG;

    @Column
    public String UD_REQUIRED;

    @Column
    public String PROCESS_TYPE;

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

}
