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
@Table(name = "HR_HOLIDAY_SAL_POL")
public class HrHolidaySalPol extends Model {

    @Id
    @Column(updatable = false)
    public Long HOLPOL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Date RULE_DATE;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Double AMT;

    @Column
    public Double PER;

    @Column
    public String PERON;

    @Column
    public Double PROVISION_MONTH;

    @Column
    public Double MAX_AMT;

    @Column
    public Long ACTIVE;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String COMPANY_NAME;

}
