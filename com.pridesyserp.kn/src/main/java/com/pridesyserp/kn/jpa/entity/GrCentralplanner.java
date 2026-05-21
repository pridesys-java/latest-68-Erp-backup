package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "GR_CENTRALPLANNER")
public class GrCentralplanner extends Model {

    @Id
    @Column(updatable = false)
    public Long CENTRALPLANNER_NO;

    @Column
    public Long CENTRALPLANNER_USER_NO;

    //#IMPORT_SECTION#
}
