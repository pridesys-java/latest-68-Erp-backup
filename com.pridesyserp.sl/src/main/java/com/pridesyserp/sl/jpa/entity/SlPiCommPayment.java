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
@Table(name = "SL_PI_COMM_PAYMENT")
public class SlPiCommPayment extends Model {

    @Id
    @Column(updatable = false)
    public Long PI_COMM_PAYMENT_NO;

    @TableId
    @Column(updatable = false)
    public String PI_COMM_PAYMENT_ID;

    @Column
    public Long PI_NO;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public Double COMM_FOR_DC_QTY;

    @Column
    public Double COMM_EXCH_RATE;

    @Column
    public Double COMM_RATE;

    @Column
    public Long OG_NO;

    @Transient
    public String PI_ID;

    @Transient
    public Date PI_DATE;

    @Transient
    public String DOCUMENT_ID;

    @Transient
    public String CUSTOMER_NAME;

    @Transient
    public String EMP_NAME;

    @Transient
    public Double PI_QTY;

    @Transient
    public Long DO_QTY;

    @Transient
    public Double DC_QTY;

    @Transient
    public Double COMMISSION_VALUE;

    @Transient
    public Long COMM_PAID;

}
