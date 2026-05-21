package com.pridesyserp.pr.jpa.entity;


import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_GRAYSAMPLE_YARN_DTL")
public class PrGraysampleYarnDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long GRAYSAMPLE_YARN_DTL_NO;

    @Column
    public Long GRAYSAMPLE_PROD_NO;

    @Column
    public Long FAB_PROPOSED_CONSTRUCT_NO;

    @Column
    public String LOT;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long CSP;

    @Column
    public Long IPI;
}

