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
@Table(name = "HR_ELEMENT")
public class HrElement extends Model {

    @Id
    @Column(updatable = false)
    public Long ELEMENT_NO;

    @Column
    public String ELEMENT_NAME;

    @Column
    public Long GROSS;

    @Column
    public String EARNING;

    @Column
    public Long RECURRING;

    @Column
    public Long ACTIVE;

    @Column
    public String DESCR;

    @Column
    public Long SL_NO;

    @Column
    public String EFFECT_ON_SAL;

    @Column
    public Long EFFECT_TYPE;

    // @TableId
    // @Column(updatable = false)
    @Column
    public String ELEMENT_ID;

    @Column
    public Long IS_BASIC;

    @Column
    public Long IS_TAXABLE;

    @Column
    public Long EXTRA_PAGE_IN_SAL_BILL;

    @Column
    public Long OTHER_TYPE;

    @Column
    public Long HIDE_FROM_REP;

    @Column
    public String ELEMENT_NAME_BANGLA;

    @Column
    public Long IS_COMPENSATION;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long GROUP_NO;

    @Column
    public Long SKIP_CALCULATION;

    @Column
    public Long ACC_NO;

    @Column
    public String AMOUNT_TYPE;
    
    @Column
    public Long IS_STAMP;

    @Column
    public Long COLUMN_GROUP;

    @Column
    public Long COLUMN_SL;

    @Column
    public Long COLUMN_GROUP_HEADER_NO;

    @Column
    public String COLUMN_GROUP_HEADER;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public String EFFECT_TYPE_NAME;
}
