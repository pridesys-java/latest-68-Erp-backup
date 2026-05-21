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
@Table(name = "HR_EMPPFRULE")
public class HrEmppfrule extends Model {

    @Column
    public Long ELEMENT_NO;

    @Column
    public String PERON;

    @Column
    public Long EMP_NO;

    @Id
    @Column(updatable = false)
    public Long PFRULE_NO;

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
    public String PF_TYPE;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String PF_PERCENT;
    @Transient
    public String PF_SERVICE_MONTH;
    @Transient
    public String COMPANY_NAME;
    @Transient
    public String PERON_NAME;
}
