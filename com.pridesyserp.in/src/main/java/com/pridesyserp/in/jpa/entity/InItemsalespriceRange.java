package com.pridesyserp.in.jpa.entity;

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
@Table(name = "IN_ITEMSALESPRICE_RANGE")
public class InItemsalespriceRange extends Model {

    @Id
    @Column(updatable = false)
    public Long SP_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Long RANGE_QTY_FROM;

    @Column
    public Long RANGE_QTY_TO;

    @Column
    public Long SALES_PRICE;
    @Transient
    public String ITEM_NAME;
    @Transient
    public Double DISCOUNT_PRICE;

}
