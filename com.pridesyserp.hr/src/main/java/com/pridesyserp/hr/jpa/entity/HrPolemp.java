package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_POLEMP")
public class HrPolemp extends Model {

    @Id
    @Column(updatable = false)
    public Long POLEMP_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long JOBLOC_NO;

    @Column
    public Long JOBGROUP_NO;

    @Column
    public Long DURATION_MASTER_POL_NO;

    @Column
    public Long DAY_MASTER_POL_NO;

    @Column
    public Long POLEMPMASTER_NO;

    @Column
    public String DESCR;
    
    @Transient
    public String EFFECT_END_DATE;

}
