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
@Table(name = "SL_NEGODOCDTL")
public class SlNegodocdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long NEGODOCDTL_NO;

    @Column
    public Long NEGOTIATION_NO;

    @Column
    public Long DOC_NO;

    @Transient
    public String DOC_REF;

    @Transient
    public String DOC_ID;

    @Transient
    public Double TOTAL_VALUE;
    @Transient
    public Double TOTAL_BASE_VALUE;
    @Transient
    public Date MATURITY_DATE;

    @Transient
    public Long DELAYED_DAY;

}
