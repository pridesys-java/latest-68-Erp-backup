package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_UOM")
public class InUom extends Model {

    @Id
    @Column(updatable = false)
    public Long UOM_NO;

    @Column
    public String UOM_NAME;

    @Column
    public Long PARENT_UNIT;

    @Column
    public Double BASE_RELATION;

    @Column
    public String UOM_SHORT;

    @Column
    public Long MEASUREMENT_TYPE;

    @Column
    public String NLS_UOM_NAME;  

    @Transient
    public String PARENT_UOM_NAME;
}
