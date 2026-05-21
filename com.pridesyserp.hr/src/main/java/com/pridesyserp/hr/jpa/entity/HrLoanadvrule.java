package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LOANADVRULE")
public class HrLoanadvrule extends Model {

    @Id
    @Column(updatable = false)
    public Long LOANADVRULE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String ELEMENT_TYPE;

    @Column
    public Double MAX_AMT;

    @Column
    public Double MAX_PER;

    @Column
    public String PERON;

    @Column
    public Long MAX_INSTALLMENT;

    @Column
    public Double INTEREST_PER;

    @Column
    public Long PF_LOAN;

    @Column
    public Long PROVISION_MONTH;

    @Column
    public Date RULE_DATE;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public String DESCR;

    @Column
    public Long INSTALLMENT_ELEMENT;

    @Column
    public Long INTEREST_ELEMENT;

    @Column
    public Double INTEREST_AMT;

    @Column
    public Long INTEREST_INSTALLMENT;

    @Column
    public Long ACTIVE;

    @Column
    public String LOAN_METHOD;

    @Column
    public Long PF_OWN_CONT_CHK;

    @Column
    public Long PF_COMP_CONT_CHK;

    @Column
    public Long PF_OWN_INT_CHK;

    @Column
    public Long PF_COMP_INT_CHK;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long SCALE_NO;

    @Column
    public Long LEAN_ENTITLE;

    @Column
    public Long PF_LEAN_ENTITLE;

    @Column
    public Double OWN_CONT_LEAN_PER;

    @Column
    public Double COMP_CONT_LEAN_PER;
    
    @Column
    public Long LOAN_LIMIT_MONTH;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String LOAN_ADV_ELEMENT;
    @Transient
    public String INST_ELEMENT_NAME;
    @Transient
    public String INTEREST_ELEMENT_NAME;

    

    @Transient
    public String COMPANY_NAME;

}
