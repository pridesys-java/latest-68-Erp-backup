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
@Table(name = "IN_LC_COSTDIST")
public class InLcCostdist extends Model {

    @Id
    @Column(updatable = false)
    public Long LC_COSTDIST_NO;

    @Column
    public Long PURCONTRACT_NO;

    @Column
    public Double INV_COSTCATEGORY_NO;

    @Column
    public Double AMOUNT;

    @Transient
    public String COSTCATEGORY_NAME;

}
