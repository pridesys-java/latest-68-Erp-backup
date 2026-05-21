package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_RETURNDTL")
public class SlReturndtl extends Model {

    @Id
    @Column(updatable = false)
    public Long SR_DTL_NO;

    @Column
    public Long SR_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Double QNTY;

    @Column
    public Double SALES_AMOUNT;

    @Column
    public Long TRND_NO;

    @Column
    public Double ADJ_DISC_AMOUNT;

    @Column
    public Long COST_NO;

    @Column
    public Double ADJ_COM_AMT;

    @Column
    public Double ADJ_VAT_AMT;

    @Column
    public Double ADJ_OTHERS_AMT;

    @Column
    public Double ADJ_AIT_AMT;

    @Column
    public Long PER_PACK_UOC_QNTY;

    @Column
    public Long SO_DTL_NO;

    @Column
    public Long LO_DTL_NO;

    @Transient
    public String LABEL_ONE;
    @Transient
    public String LABEL_TWO;
    @Transient
    public Double ADJ_AMT;

    @Transient
    public String ADJ_COMM;
    @Transient
    public String ADJ_AIT;
    @Transient
    public Double ADJ_RTN_AMT;

}
