package com.pridesyserp.gr.jpa.entity;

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
@Table(name = "GR_BILLDEPENDENCY")
public class GrBilldependency extends Model {

    @Id
    @Column(updatable = false)
    public Long BILLDEPENDENCY_NO;

    @Column
    public Long PI_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public Double PI_USED_VALUE;

    @Column
    public Long CONTRACT_NO;

    @Transient
    public String EXP_LC_ID;

    @Transient
    public String LC_NO;

    @Transient
    public Date LC_DATE;

    @Transient
    public Double LC_VALUE;

}
