package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_POLEMP_DURATIONPOL")
public class HrPolempDurationpol extends Model {

    @Id
    @Column(updatable = false)
    public Long POLEMPDURATIONPOL_NO;

    @Column
    public Long POLEMPMASTER_NO;

    @Column
    public Long MASTER_POL_NO;

    @Column
    public Date EFFECT_START_DATE;

    @Column
    public Date EFFECT_END_DATE;

    @Column
    public Long ACTIVE;

    @Transient
    public String POL_NAME;
    
    

}
