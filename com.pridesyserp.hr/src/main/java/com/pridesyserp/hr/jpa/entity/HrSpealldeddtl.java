package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SPEALLDEDDTL")
public class HrSpealldeddtl extends Model {

    @Column
    public Long EMP_NO;

    @Column(updatable = false)
    public Long SPALLDED_NO;

    @Column
    public Double SPALLDED_AMT;

    @Column
    public Double SPALLDED_PER;

    @Column
    public String PERON;

    @Id
    @Column(updatable = false)
    public Long SPALLDELDTL_NO;

    @Column
    public String DESCR;

    @Column
    public Long APPROVED_BY;

    @Column
    public Double MAX_AMT;

    @Column
    public Long PAID;

    @Column
    public Double PAID_AMT;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Double CASH_AMT;

    @Column
    public Double CHEQUE_AMT;

    @Column
    public Double DED_AMT;

    @Column
    public Long SAL_DED_ELEMENT;

    @Column
    public Double PAYABLE_DAYS;
    @Column
    public Double NO_OF_DAY;

    @Column
    public Double NO_OF_HOUR;
    
    @Column
    public String REMARKS;

    @Column
    public Double BASIC;

    @Column
    public Long GROSS;

    @Column
    public Double BU_NO;
    
    @Column
    public Double JOBTITLE_NO;

    @Column
    public Double DEFAULT_JOBLOC_NO;

    @Transient
    public String EMP_ID;

    @Transient
    public String EMP_NAME_ID;

    @Transient
    public String PROVIDE_EMP_NAME_ID;
    @Transient
    public String APPROVED_BY_NAME;
    @Transient
    public String JOBTITLE;
    @Transient
    public String BU_NAME;
    @Transient
    public Date JOIN_DATE;

}
