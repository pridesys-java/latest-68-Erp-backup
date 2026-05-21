package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_GENGATERETURNDTL")
public class InGengatereturndtl extends Model {

    @Id
    @Column(updatable = false)
    public Long GENGATERETURNDTL_NO;

    @Column
    public Long IN_GENGATEPASSDTL_NO;

    @Column
    public Long GENGATERETURN_NO;

    @Column
    public String ITEM_NAME;

    @Column
    public Long UOM_NO;

    @Column
    public Double RTN_QTY;

    @Column
    public String DTL_DESCRIPTION;

    @Column
    public String REMARKS;

    @Transient
    public String UOM_NAME;
    @Transient
    public Double GP_QUANTITY;
        @Transient
    public Double PRE_RETURN_QTY;

}
