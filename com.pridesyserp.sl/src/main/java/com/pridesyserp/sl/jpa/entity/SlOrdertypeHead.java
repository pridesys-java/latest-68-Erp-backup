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
@Table(name = "SL_ORDERTYPE_HEAD")
public class SlOrdertypeHead extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERTYPE_NO;

    @Column
    public Long ORDER_TYPE;

    @Column
    public Long ACC_NO;

    @Column
    public String ORDER_FORM;

    @Column
    public Long COST_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long AIT_DR_ACC_NO;

    @Column
    public Long AIT_CR_ACC_NO;

    @Column
    public Long INC_DR_ACC_NO;

    @Column
    public Long INC_CR_ACC_NO;

    @Column
    public Long SC_DR_ACC_NO;

    @Column
    public Long SC_CR_ACC_NO;

    @Transient
    public String ACC_NAME;
    @Transient
    public String COST_NAME;
    @Transient
    public String STORE_NAME;

    @Transient
    public String DTL_NAME;

    @Transient
    public Long LOOKUPDTL_NO;

    @Transient
    public String SC_CR_ACC_NAME;

    @Transient
    public String SC_DR_ACC_NAME;

    @Transient
    public String INC_CR_ACC_NAME;

    @Transient
    public String INC_DR_ACC_NAME;

    @Transient
    public String AIT_CR_ACC_NAME;

    @Transient
    public String AIT_DR_ACC_NAME;

    @Transient
    public String BU_NAME;


}
