package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_REJECTCAUSE")
public class GrRejectcause extends Model {

    @Id
    @Column(updatable = false)
    public Long REJECTCAUSE_NO;

    @Column
    public Long BU_NO;

    @Column
    public String REJECT_CODE;

    @Column
    public String REJECT_NAME;

    @Column
    public Long PRODUCTION_ACTIVITY_NO;

    @Column
    public Long ORDER_SL;

    @Column
    public Long SEWINGBARCODE_NO;

    @Column
    public Long CUTCAUSEGROUP_NO;

    //#IMPORT_SECTION#
}
