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
@Table(name = "GR_INVOICEDISCOUNTHEAD")
public class GrInvoicediscounthead extends Model {

    @Id
    @Column(updatable = false)
    public Long INVOICEDISCOUNTHEAD_NO;

    @Column
    public String DISCOUNTHEAD_NAME;

    @Column
    public Long ORDER_SL;

    @Column
    public String DISCOUNT_TYPE;

    @Column
    public Long ACC_NO;

    @Transient
    public String ACC_NAME;
}
