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
@Table(name = "GR_ORDER_WASHPROCESS_TP")
public class GrOrderWashprocessTp extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDER_WASHPROCESS_TP_NO;

    @Column
    public String TEMPLATE_NAME;

    @Column
    public String ORDER_WASHPROCESS_TP_ID;

    @Transient
    public List<GrOrderWashprocessTpdtl> GR_ORDER_WASHPROCESS_TPDTL;

    //#IMPORT_SECTION#
}
