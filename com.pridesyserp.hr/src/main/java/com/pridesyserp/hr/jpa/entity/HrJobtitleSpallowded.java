package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBTITLE_SPALLOWDED")
public class HrJobtitleSpallowded extends Model {

    @Id
    @Column(updatable = false)
    public Long JTPAYROLL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long SERVICE_FROM;

    @Column
    public Long SERVICE_TO;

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
    public Double MAX_AMT;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long IS_GROUP_ELEMENT;

    @Column
    public Long DED_ELEMENT;

    @Column
    public Double DED_ELEMENT_AMT;

    @Column
    public String DED_PERON;

    @Column
    public Long DED_PER;

    @Column
    public Long DED_ELEMENT_FOR;

    @Column
    public Long BASE_ON;

    @Column
    public Long PROCESS_WITH_SALARY;

    @Column
    public Long DEP_DED_ELEMENT;

    @Column
    public Double DEP_DED_AMOUNT;

    @Column
    public String DEP_DED_PERON;

    @Column
    public Double DEP_DED_PER;

    @Column
    public Double DEP_APPLY_RANGE_ST;

    @Column
    public Double DEP_APPLY_RANGE_END;
   
    @Column
    public Long SERVICE_FROM_2;

    @Column
    public Long SERVICE_TO_2;
    
    @Column
    public Long CNT_BY_DAY;

    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public Long SCALE_NO;

    @Transient
    public String DED_ELEMENT_FOR_NAME;

    @Transient
    public String DEP_DED_ELEMENT_NAME;
    


}
