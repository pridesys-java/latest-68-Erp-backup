package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_SAMPLEDYING_TESTREPORT")
public class PrSampleDyingTestreport extends Model {

    @Id
    @Column(updatable = false)
    public Long SAMPLEDYING_TESTREPORT_NO;

    @Column
    public Long SAMPLEDYING_NO;

    @Column
    public String PARTICULAR;

    @Column
    public Long PROCESS_ROUTE_NO;

    @Column
    public Long VALUE;
}

