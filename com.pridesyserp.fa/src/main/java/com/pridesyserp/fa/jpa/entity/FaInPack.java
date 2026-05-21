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
@Table(name = "IN_PACK")
public class FaInPack extends Model {

    @Id
    @Column(updatable = false)
    public Long PACK_NO;

    @Column
    public String PACK_NAME;

    @Column
    public String ALIAS;

    @Transient
    public List<FaInPackdesc> IN_PACKDESC;

    //#IMPORT_SECTION#
}
