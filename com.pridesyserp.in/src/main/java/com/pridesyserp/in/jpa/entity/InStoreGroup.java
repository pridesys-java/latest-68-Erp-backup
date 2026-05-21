package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_STORE_GROUP")
public class InStoreGroup extends Model {

    @Id
    @Column(updatable = false)
    public Long GROUP_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long STORE_GROUP_NO;

    @Column
    public Long ISU_STORE;

    @Transient
    public String GROUP_NAME;

    @Transient
    public String GROUP_STORE;
}
