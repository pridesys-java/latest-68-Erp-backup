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
@Table(name = "HR_HEALTH_INSURANCE")
public class HrHealthInsurance extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long HEALTH_INSURANCE_NO;

    @TableId
    @Column(updatable = false)
    public String HEALTH_INSURANCE_ID;

    @Column
    public Date INSURANCE_JOIN_DATE;

    @Column
    public Date APPLICATION_DATE;

    @Column
    public Long DIEASES_TYPE_NO;

    @Column
    public Date TREATMENT_START_DATE;

    @Column
    public Date TREATMENT_END_DATE;

    @Column
    public Double APPLICATION_AMT;

    @Column
    public Double GRANT_AMT;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long HOSPITAL_NO;

    @Column
    public Long APPRV_STATUS;

    @Column
    public String REMARKS;

    @NotNull
    @Column
    public Long EMP_NO;

    @Transient
    public String EMP_NAME;

    @Transient
    public String HOSPITAL_NAME;
    @Transient
    public String EMP_NAME_ID;
    @Transient
    public String DIEASES;

}
