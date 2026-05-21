package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_MONEYREQ")
public class AcMoneyreq extends Model {

    @Id
    @Column(updatable = false)
    public Long MONEYREQ_NO;

    @TableId
    @Column(updatable = false)
    public String MONEYREQ_ID;

    @Column
    public Date REQ_DATE;

    @Column
    public Long REQ_FROM;

    @Column
    public Long REQ_TO;

    @Column
    public Long REQ_BY;

    @Column
    public String STAT;

    @Column
    public String DESCRIPTION;

    @Column
    public Date EXPECTED_DATE;

    @Column
    public Date POSSIBLE_ADJDATE;

    @Column
    public Long COST_NO;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long SETTLEMENT_FLAG;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long PRIORITY_LEVEL;

    @Column
    public Double STATUS_NO;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public String PAYMENT_TYPE;

    @Column
    public Double PAYMENT_DAYS;

    @Column
    public Date EXPIRED_DATE;

    @Column
    public String CONDITIONS;

    @Column
    public Long CUR_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long GRAND_TOTAL;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPSET_NO;

}
