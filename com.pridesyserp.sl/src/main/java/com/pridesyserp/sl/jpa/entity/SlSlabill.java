package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_SLABILL")
public class SlSlabill extends Model {

    @Id
    @Column(updatable = false)
    public Long SLABILL_NO;

    @TableId
    @Column(updatable = false)
    public String SLABILL_ID;

    @Column
    public Date SLABILL_DATE;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Long SERVICE_NO;

    @Column
    public String DESCR;

    @Column
    public String INSTALLMENT_MONTH;

    @Column
    public Long SERVICE_TYPE;

    @Column
    public Double CUR_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Double MONTHLY_AMT;

    @Column
    public Double MANAGEMENT_FEE;

    @Column
    public Double WITH_HOLDING_TAX;

    @Transient
    public String CUSTOMER_NAME;



}
