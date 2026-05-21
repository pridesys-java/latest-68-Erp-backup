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
@Table(name = "HR_WFRULE")
public class HrWfrule extends Model {

    @Column
    public Long ELEMENT_NO;

    @Column
    public String PERON;

    @Column
    public Long JOBTITLE_NO;

    @Id
    @Column(updatable = false)
    public Long WFRULE_NO;

    @Column
    public Date RULE_DATE;

    @Column
    public Double OWN_PER;

    @Column
    public Double AMT;

    @Column
    public Double MAX_AMT;

    @Column
    public Double PROBATION_MONTH;

    @Column
    public String WF_TYPE;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long SCALE_NO;

    @Column
    public Long WF_SERVICE_MONTH;

    @Column
    public Double WF_PERCENT;

    @Transient
    public String COMPANY_NAME;
    @Transient
    public String ELEMENT_NAME;

}
