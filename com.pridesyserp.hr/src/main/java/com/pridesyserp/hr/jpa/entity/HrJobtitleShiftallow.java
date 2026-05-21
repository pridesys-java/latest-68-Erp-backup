package com.pridesyserp.hr.jpa.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBTITLE_SHIFTALLOW")
public class HrJobtitleShiftallow extends Model {

    @Id
    @Column(updatable = false)
    public Long STPAYROLL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long SHIFT_NO;

    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZ")
    public Date MIN_OUT_TIME;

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
    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String COMPANY_NAME;
    @Transient
    public String SHIFT_NAME;
    @Transient
    public String SHIFT_ID;




}
