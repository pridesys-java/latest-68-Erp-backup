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
@Table(name = "HR_JOBTITLE")
public class HrJobtitle extends Model {
    @Id
    @Column(updatable = false)
    public Long JOBTITLE_NO;

    @Column
    public String JOBTITLE_ID;
    
    @Column
    public String JOBTITLE;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long HR_TYPE;

    @Column
    public Long JOB_TYPE;

    @Column
    public String RESPONSIBILITY;

    @Column
    public Long MAX_DURATION_MNTH;

    @Column
    public Long SAL_REPORT_SL_NO;

    @Column
    public Long VISIBLE_IN_REPORT;

    @Column
    public Long EXCLUDE_MOVEMENT_TRACK;

    @Column
    public Long INSURANCE_GROUP_NO;
    
    @Column
    public Long USE_FOR_FIXED_REPORT;
    
    @Column
    public Double COMPANY_AVG_SALARY;
    
    @Column
    public Long REF_COMPANY_NO;
    
    @Column
    public Long JOBTITLE_GROUP_NO;
    
    @Column
    public Long JOBTITLE_CLASS_NO;
    
    @Column
    public String NLS_JOBTITLE;
    
    @Column
    public String NLS_JOBTITLE_UNI;
    
    @Transient
    public List<HrJobtitleGrade> hrJobtitleGrade;

//    @Transient
//    public List<HrPfrule> PF_RULE_LIST;
//    @Transient
//    public Long JTPAYROLL_NO;
//
//    @Transient
//    public String ELEMENT_NAME;
//    @Transient
//    public String COMPANY_NAME;
//
//    @Transient
//    public Date EFFECTIVE_DATE;
}
