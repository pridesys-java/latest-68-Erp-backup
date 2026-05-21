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
@Table(name = "SL_REALPIDIST")
public class SlRealpidist extends Model {

    @Id
    @Column(updatable = false)
    public Long REALPIDIST_NO;

    @Column
    public Long REALIZATION_NO;

    @Column
    public Long PI_NO;

    @Column
    public Double AMOUNT;

    @Column
    public Long SI_NO;

    @Column
    public Long FUND_DISTRIBUTION_NO;

    @Transient
    public Date REALIZATION_DATE;

    @Transient
    public Long SALESCONTRACT_NO;

    @Transient
    public Double DR;

    @Transient
    public Double CR;

    @Transient
    public String BANK_REF_NO;

    @Transient
    public Long CUSTOMER_NO;

    @Transient
    public Long COST_NO;

    @Transient
    public String REALIZATION_DESCR;

    @Transient
    public Long ACC_NO;

    @Transient
    public Long CURRENCY_NO;
    
     @Transient
    public Double EXCHANGE_RATE;
     


}
