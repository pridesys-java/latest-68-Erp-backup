package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERINSTRUCTION")
public class GrOrderinstruction extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERINSTRUCTION_NO;

    @Column
    public Long ORDER_SL;

    @Column
    public Long ORDER_NO;

    @Column
    public String INSTRUCTION_DETAIL;

}
