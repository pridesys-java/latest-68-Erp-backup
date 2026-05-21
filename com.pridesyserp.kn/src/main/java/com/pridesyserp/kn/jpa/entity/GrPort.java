package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_PORT")
public class GrPort extends Model {

    @Id
    @Column(updatable = false)
    public Long PORT_NO;

    @Column
    public String PORT_NAME;

    @Column
    public Long COUNTRY_NO;

    @Column
    public String PORT_ALIAS;

    //#IMPORT_SECTION#
}
