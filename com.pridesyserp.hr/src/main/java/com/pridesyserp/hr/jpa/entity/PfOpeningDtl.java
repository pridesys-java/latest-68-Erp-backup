package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "PF_OPENING_DTL")
public class PfOpeningDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long OPENING_DTL_NO;

    @Column
    public Long OPENING_MST_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long OPENING_PRINCIPAL;

    @Column
    public Long OPENING_INTEREST;

    @Column
    public Long SALARY_COLLECTION;

    @Column
    public Long OTHER_COLLECTION;

    @Column
    public Long CLOSING_PRINCIPAL;

    @Column
    public Long CLOSING_INTEREST;

    @Column
    public Long CLOSING_STATUS;

    @Column
    public Date ADJ_DATE;

    @Column
    public Long ADJ_PRINCIPAL_AMT;

    @Column
    public String ADJ_PRINCIPAL_TYPE;

    @Column
    public Long ADJ_INTEREST_AMT;

    @Column
    public String ADJ_INTEREST_TYPE;

    @Column
    public Long CLOSING_STATUS_FINAL;
    
    
    @Column
    public Long ADJ_PROFIT;

    @Column
    public Long OPENING_PRINCIPAL_ADJ;

    @Column
    public Long TOT_PRINCIPAL;

    @Column
    public Long OPENING_INTEREST_ADJ;

    @Column
    public Long PROFIT_DISTRIBUTION;

    @Column
    public Long PF_FUND_AMT;

    @Column
    public Long COLLECTION_AMT;

    @Column
    public Long PAID_PRINCIPAL_ADV;

    @Column
    public Long PAID_INTEREST_ADV;
    
    @Column
    public Long PAID_PRINCIPAL_FINAL;
    
    @Column
    public Long PAID_INTEREST_FINAL;

    @Column
    public Long PAID_PRINCIPAL_SET;

    @Column
    public Long PAID_INTEREST_SET;

    @Column
    public Long LOAN_AMT;

    @Column
    public Long LOAN_COLLECTION;

    @Column
    public Long LOAN_FPRL;

    @Column
    public Long LOAN_RETURN;

    @Column
    public Long LOAN_REFUND;

    @Column
    public Long MON_CNT;
    
    @Column
    public Long MON_CNT_TOT;

    @Column
    public Long WEIGHT_EMP;
    
    @Column
    public Long WEIGHT_TOT;
    
    @Column
    public Long INTEREST;

    @Column
    public Long TOT_INTEREST;

    @Column
    public Long CLOSING_BALANCE;

    @Column
    public Long INTEREST_RATE;

    @Column
    public Long INTEREST_RATE_YEAR;

    @Column
    public Long INTEREST_RATE_DAY;

    @Column
    public Long TOT_DAY;

    @Column
    public Long PAID_PRINCIPAL_NR;

    @Column
    public Long PAID_PRINCIPAL_R;
    
    @Column
    public Long PF_LOAN_AMT;

    @Column
    public String RETURN_TYPE;

    @Column
    public Long BALANCE;

    @Column
    public Long DED_LOAN_BALANCE;

}
