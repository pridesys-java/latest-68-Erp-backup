package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_FAB_RAWITEM")
public class PrFabRawitem extends Model {

    @Id
    @Column(updatable = false)
    public Long FAB_RAWITEM_NO;

    @Column
    public Long FAB_COST_NO;

    @Column
    public Long FAB_PROPOSED_CONSTRUCT_NO;

    @Column
    public String SOURCE;

    @Column
    public Double QTY;

    @Column
    public Long UOM_NO;

    @Column
    public Double RATE;

    @Column
    public Double COST_RATE;



    
}

