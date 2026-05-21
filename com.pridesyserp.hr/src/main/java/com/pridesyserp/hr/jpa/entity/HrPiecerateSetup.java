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
@Table(name = "HR_PIECERATE_SETUP")
public class HrPiecerateSetup extends Model {

    @Id
    @Column(updatable = false)
    public Long COMP_ELEMENT_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long EFFECT_TYPE;

    @Column
    public Long ACTIVE;

    @Column
    public Long USE_FOR_NETPAY_CHK;

    @Column
    public String DESCR;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELIGABLE_FOR_COMP;

    @Column
    public Long NOT_ELIGABLE_FOR_COMP;

    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;
    
     
}
