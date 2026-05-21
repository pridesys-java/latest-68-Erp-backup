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
@Table(name = "HR_JOBTITLEPAYROLL")
public class HrJobtitlepayroll extends Model {

    @Id
    @Column(updatable = false)
    public Long JTPAYROLL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Double AMT;

    @Column
    public String PERON;

    @Column
    public Double PER;

    @Column
    public Long PROVISION_MONTH;

    @Column
    public Double MAX_AMT;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long SCALE_NO;

    @Column
    public Date EFFECTIVE_DATE;
    
    @Column
    public Long MIN_AMT;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String COMPANY_NAME;

}
