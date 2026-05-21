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
@Table(name = "HR_PRESENT_POL")
public class HrPresentPol extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long PRESENT_POL_NO;

    @TableId
    @Column(updatable = false)
    public String PRESENT_POL_ID;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date PRESENT_TIME;

    @Column
    public Double ALLOW_AMT;

    @Column
    public Double PCT;

    @Column
    public String PCTON;

    @Column
    public Long DAYS;

    @Column
    public String DAYS_OF;

    @Column
    public String POLICY_ON;

    @Column
    public Long MONTHLY_COUNT;

    @Column
    public Long WORKING_DAY_FLG;

    @Column
    public Long WEEKEND_FLG;

    @Column
    public Long ALTERNET_DAY_FLG;

    @Column
    public Long HOLIDAY_FLG;

    @Column
    public Long DEFAULT_SHIFT;

    @Column
    public String CALC_ON;

    @Column
    public Long WORK_HOUR;

    @Column
    public Long JOB_TYPE_NO;

    @Column
    public Long JOBLOC_NO;

    @Column
    public Double WORK_HOUR_TO;

    @Column
    public Double WORK_HOUR_FROM;
    
    @Column
    public Long EXCLUDE_SCH_BREAK_TIME;

    @Transient
    public String BU_NAME;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String EMP_NAME_ID;
    @Transient
    public String JOB_TYPE;
    @Transient
    public String JOBTITLE;
    @Transient
    public String JOBLOC_NAME;

}
