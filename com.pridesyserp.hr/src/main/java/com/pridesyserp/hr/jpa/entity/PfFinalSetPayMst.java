package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PF_FINAL_SET_PAY_MST")
public class PfFinalSetPayMst extends Model {

    @Id
    @Column(updatable = false)
    public Long FINAL_SET_PAY_MST_NO;

    @Column
    public String FINAL_SET_PAY_MST_ID;

    @Column
    public Long PAYMENT_TYPE;

    @Column
    public String MEMO_NO;

    @Column
    public Date MEMO_DATE;

    @Column
    public String ADVICE_NO;

    @Column
    public Date ADVICE_DATE;

    @Column
    public Long BANK_NO;

    @Column
    public String BANK_INFO;

    @Column
    public String BANK_ACC_NO;

    @Column
    public String REMARKS;

    @Column
    public Long PAID_FLAG;

    @Transient
    public List<PfFinalSetPayDtl> PfFinalSetPayDtl;

    //#IMPORT_SECTION#
}
