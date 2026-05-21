package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDER_WASHPROCESS")
public class GrOrderWashprocess extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDER_WASHPROCESS_NO;

    @Column
    public Long ORDER_SL;

    @Column
    public Long WASHPROCESS_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public Long ORDERCOLOR_NO;

    
    //#IMPORT_SECTION#

}
