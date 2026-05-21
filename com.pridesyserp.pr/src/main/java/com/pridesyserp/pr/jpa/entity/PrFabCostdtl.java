package com.pridesyserp.pr.jpa.entity;


import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_FAB_COSTDTL")
public class PrFabCostdtl extends Model {

    @Id
    @Column
    public Long FAB_COSTDTL_NO;

    @Column
    public Long FAB_COST_NO;

    @Column
    public Long PCT;

    @Column
    public Double AMOUNT;

    @Column
    public String REMARKS;
    
    @Column
    public Long USED_PLACE;
}
