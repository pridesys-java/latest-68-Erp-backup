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
@Table(name = "IN_ITEMCOST")
public class InItemcost extends Model {

    @Id
    @Column(updatable = false)
    public Long ITEMCOST_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public String ITEMCOST_DESCR;

    @Column
    public Long PURCONTRACT_NO;

    @Column
    public Long TRN_NO;

    @Column
    public Long WO_NO;

    @Column
    public Long BOM_NO;

    @Column
    public Long MACHINEFG_NO;

    @Column
    public Double RATE;

    @Column
    public Long COSTCATEGORY_NO;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Long EXCHANGE_RATE;

    @Column
    public Long BILL_NO;

    @Transient
    public String COSTCATEGORY_NAME;

    @Transient
    public String C_NAME;

    @Transient
    public String CURRENCY;
    
    @Transient
    public Double RATE_IN_TK;


}
