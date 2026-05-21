package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_REALIZATION")
public class SlRealization extends Model {

    @Id
    @Column(updatable = false)
    public Long REALIZATION_NO;

    @Column
    public Long NEGOTIATION_NO;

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
    public Long BA_NO;

//    @Transient
//    public List<SlRealpidist> DTL_LIST_REEALIZATION_DIST;
    @Transient
    public Date REALIZATION_DATE;
    @Transient
    public Long SALESCONTRACT_NO;
    @Transient
    public String INVOICE_TYPE;

    @Transient
    public String BANK_REF_NO;

    @Transient
    public Long CUSTOMER_NO;

    @Transient
    public String REALIZATION_DESCR;

    @Transient
    public String REAL_CURRENCY;

    @Transient
    public String TYPE;
    @Transient
    public String PROMPT;

    @Transient
    public Long FUND_DISTRIBUTION_NO;

    @Transient
    public Double DR_E;

    @Transient
    public Double CR_E;

    @Transient
    public String C_NAME;

    @Transient
    public String BA_NAME;

    @Transient
    public String COST_NAME;
    @Transient
    public String ACC_NAME;
    
      @Transient
    public Long ORIG_SQL_STATE;

}
