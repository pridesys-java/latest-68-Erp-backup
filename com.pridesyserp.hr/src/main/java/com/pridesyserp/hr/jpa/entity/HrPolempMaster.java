package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_POLEMP_MASTER")
public class HrPolempMaster extends Model {

    @Id
    @Column(updatable = false)
    public Long POLEMPMASTER_NO;
    
    @Column
    public String POLEMPMASTER_NAME_NLS;

    @Column
    public String POLEMPMASTER_NAME;

    @Column
    public Long ACTIVE;

    @Column
    public String DSCR;
    
    @Column
    public Long DEFAULT_STAT;

    @Transient
    public String EMPLOYEE_ID;

    @Transient
    public String EMPLOYEE_NAME;
    
    @Transient
    public String JOB_TITLE;

    @Transient
    public String BU_NAME;
    
    @Transient
    public Date JOIN_DATE;

    @Transient
    public List<HrPolempDurationpol> DTL_LIST;
    
    @Transient
    public List<HrPolemp> DTL_LIST_POL_EMP;

    @Transient
    public Long EMP_NO;

    @Transient
    public Date EFFECT_DATE;

    @Transient
    public Date ENTRY_DATE;

    @Transient
    public Long ROSTER_CHK;

    @Transient
    public String OUT_MSG;
}
