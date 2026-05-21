package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDERCOLOR")
public class GrOrdercolor extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERCOLOR_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public String COLOR;

    @Column
    public Long COLORGROUP_NO;

    @Column
    public Long ESTIMATED_QTY;

    @Column
    public Long BUYERCOLOR_NO;

    @Column
    public Long YARN_ITEM_NO;

    @Column
    public Long STITCH_LENGTH;

    @Column
    public Long REF_ORDERCOLOR_NO;

    @Column
    public String MAIN_COLOR;

    @Transient
    public List<GrOrderWashprocess> GR_ORDER_WASHPROCESS;

    
    //#IMPORT_SECTION#

}
