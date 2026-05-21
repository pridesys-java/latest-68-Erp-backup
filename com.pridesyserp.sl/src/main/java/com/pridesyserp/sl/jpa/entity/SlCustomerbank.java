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
@Table(name = "SL_CUSTOMERBANK")
public class SlCustomerbank extends Model {

    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public Long BANK_NO;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Long BANKDTL_NO;

    @Transient
    public String BANK_NAME;

    @Transient
    public String BRANCH_NAME;

    @Transient
    public String BRANCH_ADDR;

    @Transient
    public String DESCR;

}
