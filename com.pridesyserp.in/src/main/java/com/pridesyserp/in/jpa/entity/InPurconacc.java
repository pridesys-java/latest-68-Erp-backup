package com.pridesyserp.in.jpa.entity;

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
@Table(name = "IN_PURCONACC")
public class InPurconacc extends Model {

    @Id
    @Column(updatable = false)
    public Long PURCONACC_NO;

    @Column
    public Long PURCONTRACT_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Double DR;

    @Column
    public Double CR;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long COST_NO;

    @Column
    public String DTL_DESCR;

    @Transient
    public String PURDOCUMENT_ID;

    @Transient
    public Long SUPP_ACC_NO;

    @Transient
    public Date OPENING_DATE;

    @Transient
    public Long SUPPLIER_NO;

    @Transient
    public String ACC_NAME;

    @Transient
    public String COST_NAME;

    @Transient
    public String CURRENCY;
    
     @Transient
    public Double DR_E;
     
         @Transient
    public Long ORIG_SQL_STAE;
      

}
