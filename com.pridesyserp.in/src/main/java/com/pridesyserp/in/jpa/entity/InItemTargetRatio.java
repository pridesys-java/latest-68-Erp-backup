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
@Table(name = "IN_ITEM_TARGET_RATIO")
public class InItemTargetRatio extends Model {

    @Id
    @Column(updatable = false)
    public Long TARGET_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Double RATIO_VAL;

    @Column
    public Double RATIO_PCT;

    @Column
    public Long CUSTOMER_NO;

    @Transient
    public String CUSTOMER_NAME;

    @Transient
    public String ITEM_NAME;

}
