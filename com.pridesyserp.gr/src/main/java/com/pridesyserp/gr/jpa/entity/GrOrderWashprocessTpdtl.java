package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDER_WASHPROCESS_TPDTL")
public class GrOrderWashprocessTpdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDER_WASHPROCESS_TPDTL_NO;

    @Column
    public Long ORDER_WASHPROCESS_TP_NO;

    @Column
    public Long ORDER_SL;

    @Column
    public Long WASHPROCESS_NO;

    //#IMPORT_SECTION#
}
