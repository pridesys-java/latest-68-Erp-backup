package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PACKDESC")
public class InPackdesc extends Model {

    @Id
    @Column(updatable = false)
    public Long PACKDESC_NO;
    @Column
    public Long PACK_NO;

    @Column
    public String PACK_DESCR;

    @Column
    public Double PER_PACK_UNIT;

    @Column
    public Long UOM_NO;

    @Transient
    public String PACK_INFO;
    @Transient
    public String UOM_NAME;

}
