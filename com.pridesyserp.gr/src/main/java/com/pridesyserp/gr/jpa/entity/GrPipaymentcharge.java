package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_PIPAYMENTCHARGE")
public class GrPipaymentcharge extends Model {

    @Id
    @Column(updatable = false)
    public Long PIPAYMENTCHARGE_NO;

    @Column
    public Long PI_NO;

    @Column
    public Long PAYMENTCHARGE_NO;

    @Column
    public Double AMOUNT;

    @Column
    public String NOTE;

    @Transient
    public String CHANGE_ID;

    @Transient
    public String CHARGE_TERM;

    @Transient
    public String NARRATION;
    
    


}
