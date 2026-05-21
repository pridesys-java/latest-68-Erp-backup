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
@Table(name = "HR_DEPEND_ELEMENTPOL")
public class HrDependElementpol extends Model {

    @Id
    @Column(updatable = false)
    public Long DEPEND_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String PERON;

    @Column
    public Double PER;

    @Column
    public Long PROCESS_DURATION_MONTH;

    @Column
    public Long PROVISION_MONTH;

    @Column
    public Double FIXED_AMT;

    @Column
    public Double MAX_AMT;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long NO_OF_OCCURANCE;

    @Column
    public Long CONJUCATIVE;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long PROCESS_DEPEND_ON;

    @Column
    public Long DEDUCT_ELEMENT_NO;

    @Column
    public Double AMT_DAY;

    @Column
    public String AMT_DAY_ON;

    @Column
    public Double SAME_AS_ELEMENT_AMT;

    @Column
    public Double MULTIPLY_BY;
    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public String PROCESS_DEPEND_ELEMENT;
    
     @Transient
    public String DEDUCT_ELEMENT;

}
