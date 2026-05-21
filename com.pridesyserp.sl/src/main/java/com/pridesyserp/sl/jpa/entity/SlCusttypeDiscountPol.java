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
@Table(name = "SL_CUSTTYPE_DISCOUNT_POL")
public class SlCusttypeDiscountPol extends Model {

    @Id
    @Column(updatable = false)
    public Long CUSTTYPE_DISCOUNT_NO;

    @Column
    public String ITEM_TYPE;

    @Column
    public Double PER;

    @Column
    public Double FROM_AMOUNT;

    @Column
    public Double TO_AMOUNT;

    @Column
    public Date ST_DATE;

    @Column
    public Date END_DATE;

    @Column
    public Long CUSTTYPE_NO;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Double AMT;

    @Column
    public String DISCOUNT_TYPE;

    @Column
    public Long SALES_TYPE_NO;
    @Transient
    public String ITEM_NAME;

}
