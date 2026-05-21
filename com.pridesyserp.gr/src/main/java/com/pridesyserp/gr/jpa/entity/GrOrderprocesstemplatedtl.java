package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERPROCESSTEMPLATEDTL")
public class GrOrderprocesstemplatedtl extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERPROCESSTEMPLATEDTL_NO;

    @Column
    public Long ORDERPROCESSTEMPLATE_NO;

    @Column
    public Long PROCESS_NO;

    @Column
    public Long ORDER_SL;

    //#IMPORT_SECTION#
}
