package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_LOAN_DOCSETUP")
public class HrLoanDocsetup extends Model {

    @Id
    @Column(updatable = false)
    public Long LOAN_DOCSETUP_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long DOCTYPE_NO;

    @Column
    public Long MENDATORY_FLAG;

    @Column
    public Long ALTERNATE_FLAG;

    @Column
    public Long REF_DOCTYPE_NO;

    @Column
    public Long MENDATORY_ON_SUBMIT;

    @Column
    public Long LOOKUPDTL_NO;

    @Column
    public String APPLICABLE_SL_NOS;

    @Column
    public Long LOAN_CATDTL_NO;

    //#IMPORT_SECTION#
}
