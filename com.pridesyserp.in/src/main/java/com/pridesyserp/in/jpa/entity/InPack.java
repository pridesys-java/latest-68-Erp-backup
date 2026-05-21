package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PACK")
public class InPack extends Model {

    @Id
    @Column(updatable = false)
    public Long PACK_NO;

    @Column
    public String PACK_NAME;

    @Column
    public String ALIAS;

    @Transient
    public List<InPackdesc> DTL_LIST;

}
