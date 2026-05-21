package com.pridesyserp.fa.jpa.entity;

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
@Table(name = "IN_PACKDESC")
public class FaInPackdesc extends Model {

    @Column
    public Long PACK_NO;

    @Column
    public String PACK_DESCR;

    @Column
    public Long PER_PACK_UNIT;

    @Id
    @Column(updatable = false)
    public Long PACKDESC_NO;

    @Column
    public Long UOM_NO;

    //#IMPORT_SECTION#
}
