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
@Table(name = "GR_PISUGGBUDGET")
public class GrPisuggbudget extends Model {

    @Id
    @Column(updatable = false)
    public Long PISUGGBUDGET_NO;

    @Column
    public Long PI_NO;

    @Column
    public Long ORDERBUDGET_NO;

    @Column
    public Long SUGGESTED_VAL;

    @Column
    public String DESCR;

    @Transient
    public String BUDGET_ID;

    @Transient
    public String CONTRACT_NO;

    @Transient
    public String BUDGET_NO;

    @Transient
    public Double TOTAL_AMT_L;

}
