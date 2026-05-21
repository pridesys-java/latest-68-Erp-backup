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
@Table(name = "SL_CUSTOMER_TYPE")
public class SlCustomerType extends Model {

    @Id
    @Column(updatable = false)
    public Long CUST_TYPE_NO;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Long CUSTOMER_TYPE;

    @Transient
    public String CUSTOMER_TYPE_NAME;

}
