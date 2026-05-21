package com.pridesyserp.gr.jpa.entity;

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
@Table(name = "GR_SUPPDOC")
public class GrSuppdoc extends Model {

    @Id
    @Column(updatable = false)
    public Long SUPPDOC_NO;

    @Column
    public Long BBLC_NO;

    @TableId
    @Column(updatable = false)
    public String SUPPDOC_ID;

    @Column
    public Date DOC_RCV_DATE;

    @Column
    public Date BILL_ACCEPTANCE_DATE;

    @Column
    public Date MATURITY_DATE;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public Long LATEST_STATUS;

    @Column
    public String LATEST_COMMENTS;

    @Column
    public Date BANK_ACCEPT_DATE;

    @Column
    public String BTMEA_NO;

    @Column
    public Date BTMEA_DATE;

    @Column
    public Double ITEM_QTY;

    @Column
    public Long ITEM_UOM;

    @Column
    public String ABP_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Long SEND_BACK_STATUS_NO;

    @Column
    public Date ACCEPTANCE_ISSUE_DATE;

    @Column
    public String AUDIT_REF_NO;

    @Column
    public Long COST_NO;

    @Transient
    public List<GrSuppdocAttach> DTL_LIST_SUPPDOC_ATTACH;

    @Transient
    public List<GrSuppinvoice> DTL_LIST_SUPPINVOICE;
    @Transient
    public Date POST_DATE;

    @Transient
    public Long GL_POSTING;

    @Transient
    public Long V_NO;

    @Transient
    public String ACC_NAME;

    @Transient
    public Long ACC_NO;

    @Transient
    public Long ACCEPTANCE_VALUE;

    @Transient
    public Long TASK_NO;

    @Transient
    public String REMARKS;

    @Transient
    public String TASK_STAT;
    @Transient
    public Double LC_BALANCE;

    @Transient
    public String ITEM_TYPE_NAME;

    @Transient
    public String PREVIOUS_INVOICE_VALUE;
    @Transient
    public String UOM_NAME;
    @Transient
    public String TXT_COMMENTS;
    @Transient
    public String TOLERANCE_PCT;
    @Transient
    public String TENOR;
    @Transient
    public Long SUPPLIER_NO;
    @Transient
    public String SUPPLIER_NAME;
    @Transient
    public Double SUM_INVOICE_VALUE;
    @Transient
    public String ITEM_TYPE;
    @Transient
    public String COST_NAME;
    @Transient
    public Double BBLC_VAL;
    @Transient
    public String BBLC_ID;

    @Transient
    public Date BBLC_DATE;

    @Transient
    public String DOC_LISTS;

    @Transient
    public Long SUPPINVOICE_NO;

}
