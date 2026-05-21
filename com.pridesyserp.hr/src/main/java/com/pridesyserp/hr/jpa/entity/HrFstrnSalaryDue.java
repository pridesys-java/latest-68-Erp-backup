package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_FSTRAN_SALARY_DUE")
public class HrFstrnSalaryDue extends Model {

    @Id
    @Column(updatable = false)
    public Long FSTRAN_SALDUE_NO;

    @Column
    public Long SALARY_NO;

    @Column
    public String SAL_MONTH;

    @Column
    public Long SALARY_AMT;

    @Column
    public Long FSTRAN_NO;

}
