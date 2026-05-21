package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PAYSCALE")
public class HrPayscale extends Model {

    @Id
    @Column(updatable = false)
    public Long SCALE_NO;

    @Column
    public Double BASIC;

    @Column
    public Double INC_RATE;

    @Column
    public Long INTERVAL_MONTH;

    @Column
    public Long MAX_LIMIT;

    @Column
    public String DESCR;

    @Column
    public Date RULE_DATE;

    @Column
    public String GRADE;

    @Column
    public Double INC_AMT;

    @Column
    public String CAL_BASIC_FROM_GROSS_FORMULA;

    @Column
    public Double GROSS;

    @Column
    public Long GRADE_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Double SCALE_TYPE;

    @Column
    public String REMARKS;

    @Column
    public String SCALE_ID;

//    @Transient
//    public List<HrPaystep> PAY_STEP_LIST;
    @Transient
    public HrJobtitlebasic JOBTITLE_BASIC;

    @Transient
    public List<HrJobtitlepayroll> JOBTITLE_PAY_ROLL_LIST;

    @Transient
    public String JOBTITLE;

//    @Transient
//    public List<HrPfrule> PF_RULE_LIST;
    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;
}
