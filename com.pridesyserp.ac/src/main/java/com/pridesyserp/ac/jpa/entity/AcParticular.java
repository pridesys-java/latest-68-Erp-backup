package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "AC_PARTICULAR")
public class AcParticular extends Model {

    @Id
    @Column(updatable = false)
    public Long PARTICULAR_NO;

    @Column
    public String PARTICULAR;

    @Column
    public String DESCR;

    @Column
    public String IF_SUPPLIER_REQUIRED;

    @Column
    public String CONDITIONS;

    @Transient
    public Long SQL_STATE;

}
