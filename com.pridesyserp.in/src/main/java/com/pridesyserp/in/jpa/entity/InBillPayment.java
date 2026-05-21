package com.pridesyserp.in.jpa.entity;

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
@Table(name = "IN_BILL_PAYMENT")
public class InBillPayment extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_PAYNO;

    @TableId
    @Column(updatable = false)
    public String BILL_PAYID;

    @Column
    public Date PAY_DATE;

    @Column
    public String DESCR;

    @Column
    public Long V_NO;

    @Column
    public Date GL_POSTDATE;

    @Column
    public Long PAY_VTYPE_NO;

    @Column
    public String PAYMENT_FORM;

    @Transient
    public String TYPE_NAME;

    @Transient
    public String SUPPLIER_NAME;

    @Transient
    public List<InBillPaymentdtl> DTL_LIST;

    @Transient
    public List<InBillPaymentdist> DTL_LIST_DIST;

    @Transient
    public Date POST_DATE;

    @Transient
    public Long GL_CHECK;

    @Transient
    public Long VOUCHER_OPTION;

    @Transient
    public String V_ID;

    @Transient
    public Date PRDATE;

    @Transient
    public Long S_GL_CHECK;

}
