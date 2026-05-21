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
@Table(name = "GR_PIBOOKING")
public class GrPibooking extends Model {

    @Id
    @Column(updatable = false)
    public Long PIBOOKING_NO;

    @Column
    public Long PI_NO;

    @Column
    public Long BOOKING_NO;

    @Transient
    public String BOOKING_ID;

    @Transient
    public String BOOKING_DESC;

    @Transient
    public Date BOOK_DATE;

    @Transient
    public Double BOOK_AMOUNT;

    @Transient
    public String DELMODE_NO;

    @Transient
    public Date AGREED_DEL_DATE;

    @Transient
    public Long AFF_GMT;
    


  

}
