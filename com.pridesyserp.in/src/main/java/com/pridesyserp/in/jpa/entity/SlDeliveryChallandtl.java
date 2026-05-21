package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_DELIVERY_CHALLANDTL")
public class SlDeliveryChallandtl extends Model {

    @Id
    @Column(updatable = false)
    public Long CHALLANDTL_NO;

    @Column
    public Long CHALLAN_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Double SALE_PRICE;

    @Column
    public Long UOM_NO;

    @Column
    public Long PROGRAM_NO;

    @Column
    public Double DISCOUNT_AMOUNT;

    @Column
    public Double DISCOUNT_PCT;

    @Column
    public String DESCR;

    @Column
    public Date EXP_DATE;

    @Column
    public Long CONTRACTDTL_NO;

    @Column
    public String UOM_NAME;

    @Column
    public String COLOR;

    @Column
    public Long CONTRACT_NO;

    @Column
    public Long SO_DTL_NO;

    @Column
    public String ITEM_NAME_DISPLAY;

    @Column
    public Long REF_CHALLANDTL_NO;

    @Column
    public Long RCV_QTY;

    @Column
    public Long CONDTL_NO;

    @Column
    public Double ISU_QTY;

    @Column
    public Double SO_PENDING_QTY;

    @Column
    public Long PROCESSTYPE_NO;

    @Transient
    public Double QTY;

    @Transient
    public String PROCESS_NAME;

    @Transient
    public Double AMOUNT;

    @Transient
    public String REF_CODE;
    @Transient
    public String CONSTRUCTION;

    @Transient
    public String CONTRACT_ID;
    
     @Transient
    public String LOT_NO;

}
