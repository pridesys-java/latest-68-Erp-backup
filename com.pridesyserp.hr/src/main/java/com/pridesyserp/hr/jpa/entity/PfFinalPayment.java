package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PF_FINAL_PAYMENT")
public class PfFinalPayment extends Model {

    @Id
    @Column(updatable = false)
    public Long FINAL_PAYMENT_NO;

    @Column
    public String FINAL_PAYMENT_ID;

    @Column
    public Long EMP_NO;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long CURR_PRINCIPAL;

    @Column
    public Long CURR_INTEREST;

    @Column
    public Date FINAL_APPLY_DATE;

    @Column
    public Long PAID_PRINCIPAL;

    @Column
    public Long PAID_INTEREST;

    @Column
    public Date FINAL_PAYMENT_DATE;

    @Column
    public String MEMO_NO;

    @Column
    public Date MEMO_DATE;

    @Column
    public Long PAID_FLAG;

    @Column
    public String REMARKS;

    @Column
    public Long OPENING_PRINCIPAL;

    @Column
    public Long ADJ_PRINCIPAL_AMT;

    @Column
    public Long OPENING_PRINCIPAL_ADJ;

    @Column
    public Long PF_FUND_AMT;

    @Column
    public Long COLLECTION_AMT;

    @Column
    public Long TOT_PRINCIPAL;

    @Column
    public Long PAID_PRINCIPAL_ADV;

    @Column
    public Long PAID_PRINCIPAL_NR;

    @Column
    public Long PAID_PRINCIPAL_R;

    @Column
    public Long CLOSING_PRINCIPAL;

    @Column
    public Long OPENING_INTEREST;

    @Column
    public Long ADJ_INTEREST_AMT;

    @Column
    public Long OPENING_INTEREST_ADJ;

    @Column
    public Long PF_LOAN_AMT;

    @Column
    public Long INTEREST;

    @Column
    public Long TOT_INTEREST;

    @Column
    public Long PAID_INTEREST_ADV;

    @Column
    public Long CLOSING_INTEREST;

    @Column
    public Long CLOSING_BALANCE;

    @Column
    public String ADVICE_NO_NLS;

    @Column
    public String NOTICE_NO_NLS;

    @Column
    public Long ADVICE_BU_NO;

    @Column
    public Long EMPPAYROLLDTL_NO;
    
    @Column
    public Date PAYMENT_DATE;

    //#IMPORT_SECTION#
}
