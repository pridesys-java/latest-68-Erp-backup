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
@Table(name = "HR_JOBTITLE_BILLALLOW")
public class HrJobtitleBillallow extends Model {

    @Id
    @Column(updatable = false)
    public Long BAPAYROLL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String DD_STATUS;

    @Column
    public Long PRESENT_REQUIRED;

    @Column
    public Double MIN_WORK_HR;

    @Column
    public Double AMT;

    @Column
    public String PERON;

    @Column
    public Double PER;

    @Column
    public Long PROVISION_MONTH;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long IS_GROUP_ELEMENT;

    @Column
    public Double MAX_WORK_HR;

    @Column
    public Long CALC_AMT_WORK_HR;

    @Column
    public Long PROCESS_WITH_SALARY;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String COMPANY_NAME;

}
