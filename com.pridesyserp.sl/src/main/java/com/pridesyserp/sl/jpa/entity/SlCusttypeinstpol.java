package com.pridesyserp.sl.jpa.entity;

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
@Table(name = "SL_CUSTTYPEINSTPOL")
public class SlCusttypeinstpol extends Model {

    @Id
    @Column(updatable = false)
    public Long CUSTTYPE_INSTPOL_NO;

    @Column
    public Long CUSTTYPE_NO;

    @Column
    public Double LATE_INTEREST_RATE;

    @Column
    public Long LATE_INTEREST_DURATION_DAY;

    @Column
    public Double SALES_INST_CRG_PCT;

    @Column
    public Double SALES_DOWNPAYMENT_PCT;

    @Column
    public Double SALES_INST_CRG_AMT;

    @Column
    public Long WITHIN_DISC_PCT;

    @Column
    public Double WITHIN_DISC_AMT;

    @Column
    public Long NO_OF_INST;

    @Column
    public String INST_TYPE;
    @Transient
    public String ITEM_NAME;

}
