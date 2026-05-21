package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_COMPENSATION_CALC_ELEMENT")
public class HrCompensationCalcElement extends Model {

    @Id
    @Column(updatable = false)
    public Long COMP_CALC_NO;

    @Column
    public Long COMPRULE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String CALC_TYPE;

    @Column
    public String PERON;

    @Column
    public Double PER;

    @Column
    public Double MAX_AMT;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Date RULE_DATE;
    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;

}
