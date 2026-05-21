package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SALFACTORFORMULA")
public class HrSalfactorformula extends Model {

    @Id
    @Column(updatable = false)
    public Long SALFACTORFORMULA_NO;

    @Column
    public Long FACTOR;

    @Column
    public String DIV_OR_MULTIPLE;

    @Column
    public Long SALEFFECTTYPESETUP_NO;

    @Column
    public String SALARY_TYPE;

    @Column
    public Long SL_NO;

    @Transient
    public String FACTOR_NAME;

}
