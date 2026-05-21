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
@Table(name = "GR_SMPSTYLE")
public class KnSmpstyle extends Model {

    @Id
    @Column(updatable = false)
    public Long SMPSTYLE_NO;

    @Column
    public Long SMP_NO;

    @Column
    public Long GMT_ITEM_NO;

    @Column
    public String REMARKS;

    @Column
    public Long BUYERSTYLE_NO;

    @Column
    public Long SMV;

    @Column
    public Long SMPTYPE_NO;

    @Column
    public Long TYPE_ID;

    @Transient
    public List<KnSmpsize> GR_SMPSIZE;

    @Transient
    public List<KnSmptrims> GR_SMPTRIMS;

    //#IMPORT_SECTION#
}
