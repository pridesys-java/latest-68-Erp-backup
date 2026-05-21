package com.pridesyserp.kn.jpa.entity;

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
@Table(name = "GR_UOMRELATION")
public class GrUomrelation extends Model {

    @Id
    @Column(updatable = false)
    public Long UOMRELATION_NO;

    @Column
    public Long UOM_NO;

    @Column
    public Long REL_UOM_NO;

    @Column
    public Long RELATION;

    @Column
    public String DESCR;

    @Column
    public Long BASE_FLAG;

    //#IMPORT_SECTION#
}
