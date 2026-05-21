package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_MONEYSCHEDULE")
public class AcMoneyschedule extends Model {

    @Id
    @Column(updatable = false)
    public Long MONEYSCHEDULE_NO;

    @TableId
    @Column(updatable = false)
    public String MONEYSCHEDULE_ID;

    @Column
    public Long MONEYREQ_NO;

    @Column
    public Date SCHEDULE_DATE;

    @Column
    public Double PAYABLE_AMOUNT;

    @Column
    public Long MONEYREQDTL_NO;

}
