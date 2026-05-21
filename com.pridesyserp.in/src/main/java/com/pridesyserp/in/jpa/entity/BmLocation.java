package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "BM_LOCATION")
public class BmLocation extends Model {

    @Id
    @Column(updatable = false)
    public Long LOCATION_NO;

    @Column
    public Long SUBLOCATION_OF;

    @Column
    public String LOCATION_NAME;

    @Column
    public String LOCATION_DESCRIPTION;

    @Column
    public Long BU_NO;

    @Column
    public Long DEFAULT_LOC_FLAG;
    @Transient
    public String BU_NAME;

}
