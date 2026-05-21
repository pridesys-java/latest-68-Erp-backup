package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EMP")
public class HrEmp1208 extends Model {

    @Id
    @Column(updatable = false)
    public Long EMP_NO;

    @Transient
    public String REMARKS;

    @Transient
    public Long PERIOD_NO;

    @Transient
    public Long SP_AWARD_SETUP_NO;

}
