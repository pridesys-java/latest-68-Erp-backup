package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERPROCESS")
public class GrOrderprocess extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERPROCESS_NO;

    @Column
    public Long ORDER_SL;

    @Column
    public Long PROCESS_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public Long REF_ORDERPROCESS_NO;

}
