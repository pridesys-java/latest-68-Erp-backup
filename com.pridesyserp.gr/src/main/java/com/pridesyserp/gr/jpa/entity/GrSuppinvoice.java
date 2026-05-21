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
@Table(name = "GR_SUPPINVOICE")
public class GrSuppinvoice extends Model {

    @Id
    @Column(updatable = false)
    public Long SUPPINVOICE_NO;

    @Column
    public Long SUPPDOC_NO;

    @TableId
    @Column(updatable = false)
    public String SUPPINVOICE_ID;

    @Column
    public Date INVOICE_DATE;

    @Column
    public Double INVOICE_VALUE;

    @Column
    public String BILL_OF_EXCHANGE_NO;

    @Column
    public Date DOC_COPY_RCV_DATE;

    @Column
    public Date DOC_ORG_RCV_DATE;

    @Column
    public Date DOC_CNF_SEND_DATE;

    @Column
    public Date DOC_CNF_RCV_DATE;

    @Column
    public String CNF_COMMENTS;

    @Column
    public String BE_NO;

    @Column
    public Date BE_RCV_DATE;

    @Column
    public Date BE_BANK_SUBMIT_DATE;

    @Column
    public String DESCR;

    @Column
    public Long V_NO;

    @Column
    public Date GL_POSTDATE;

    @Column
    public Long ACC_NO;

    @Transient
    public List<GrSuppinvoicedtl> DTL_LIST;

    @Transient
    public Date GLPOSTDATE;

}
