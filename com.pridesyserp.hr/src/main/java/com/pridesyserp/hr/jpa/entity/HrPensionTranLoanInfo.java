package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PENSION_TRAN_LOAN_INFO")
public class HrPensionTranLoanInfo extends Model {

    @Id
    @Column
    public Long PENSION_TRAN_LOAN_INFO;

    @Column
    public Long PENSION_TRAN_NO;

    @Column
    public Long LOANADV_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long PRINCIPAL_AMT;

    @Column
    public Long INTEREST_AMT;

    @Column
    public Long PENSION_LOAN_INFO_NO;

    //#IMPORT_SECTION#
}
