package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_ITEM_WISE_PROCESS")
public class InItemWiseProcess extends Model {

    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public Long PROCESS_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public String INSTRUCTION_DESC;

    //#IMPORT_SECTION#
}
