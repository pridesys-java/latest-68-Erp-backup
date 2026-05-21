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
@Table(name = "HR_COMPENSATION_RULE")
public class HrCompensationRule extends Model {

    @Id
    @Column(updatable = false)
    public Long COMPRULE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String PERON;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Date RULE_DATE;

    @Column
    public Double MAX_AMT;

    @Column
    public Double PROBATION_MONTH;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Double PER;

    @Column
    public Double MIN_PIECE_EARNING;

    @Column
    public Long EFFECT_TYPE;

    @Column
    public String COMPARE_WITH;

    @Transient
    public List<HrCompensationCalcElement> DTL_LIST_ADDITION;

    @Transient
    public List<HrCompensationCalcElement> DTL_LIST_DEDADCTION;

    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public String EFFECT_TYPE_NAME;

}
