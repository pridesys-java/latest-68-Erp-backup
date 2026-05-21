package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SALARY_ALLOW_DED")
public class HrSalaryAllowDed extends Model {

    @Id
    @Column(updatable = false)
    public Long SALARY_ALLOW_DED_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Date START_DATE;

    @Column
    public Date END_DATE;

    @Column
    public Long EFFECT_ON_SAL;

    @Column
    public Double AMT;

    @Column
    public Double PCT;

    @Column
    public String PCT_ON;

    @Column
    public Long PAYROLL_ELEMENT_NO;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long SERVICE_FLAG_R1;

    @Column
    public Long ELEMENT_NO_R1;

    @Column
    public Date START_DATE_R1;

    @Column
    public Date END_DATE_R1;

    @Column
    public Long EFFECT_ON_SAL_R1;

    @Column
    public Double AMT_R1;

    @Column
    public Double PCT_R1;

    @Column
    public String PCT_ON_R1;
    
    @Column
    public String REMARKS;

    @Column
    public Long PAYROLL_ELEMENT_NO_R1;

    @Transient
    public String EMP_NAME_ID;
    @Transient
    public String JOBTITLE;

    @Transient
    public String BU_NAME;

    @Transient
    public String JOBLOC_NAME;

    @Transient
    public String ELEMENT_NAME;

    @Transient
    public Date JOIN_DATE;

    @Transient
    public String PAYROLL_ELEMENT_NAME;

    @Transient
    public String SCR_ELEMENT_NAME;

}
