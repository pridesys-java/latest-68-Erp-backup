package com.pridesyserp.pr.jpa.entity;


import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_GRAYSAMPLE_PROD_DTL")
public class PrGraysampleProdDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long GRAYSAMPLE_PROD_DTL_NO;

    @Column
    public Long GRAYSAMPLE_PROD_NO;

    @Column
    public String RECEIPE;
}

